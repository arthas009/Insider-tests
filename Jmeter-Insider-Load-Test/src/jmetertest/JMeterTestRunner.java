package jmetertest;

import org.apache.jmeter.control.LoopController;
import org.apache.jmeter.engine.StandardJMeterEngine;
import org.apache.jmeter.protocol.http.control.Header;
import org.apache.jmeter.protocol.http.control.HeaderManager;
import org.apache.jmeter.protocol.http.sampler.HTTPSamplerProxy;
import org.apache.jmeter.reporters.ResultCollector;
import org.apache.jmeter.reporters.Summariser;
import org.apache.jmeter.save.SaveService;
import org.apache.jmeter.testelement.TestElement;
import org.apache.jmeter.testelement.TestPlan;
import org.apache.jmeter.threads.ThreadGroup;
import org.apache.jmeter.util.JMeterUtils;
import org.apache.jorphan.collections.HashTree;

import java.io.File;
import java.io.FileOutputStream;

/**
 * JMeter Load Test Runner for N11.com Search Module
 * This class creates and runs JMeter tests programmatically using Java
 *
 * @author Load Test Engineer
 * @date October 30, 2025
 */
public class JMeterTestRunner {

    private static final String JMETER_HOME = System.getProperty("user.dir");
    private static final String BASE_URL = "https://www.n11.com";
    private static final int NUM_THREADS = 1; // Number of users (as per requirement)
    private static final int RAMP_UP = 1; // Ramp up time in seconds
    private static final int LOOP_COUNT = 10; // Number of iterations

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("N11.com Search Load Test - JMeter Runner");
        System.out.println("Base URL: " + BASE_URL);
        System.out.println("Users: " + NUM_THREADS);
        System.out.println("=".repeat(60));
        System.out.println();

        try {
            // Initialize JMeter
            initializeJMeter();

            // Create test plan
            HashTree testPlanTree = createTestPlan();

            // Run the test
            runTest(testPlanTree);

            System.out.println("\n" + "=".repeat(60));
            System.out.println("Test execution completed!");
            System.out.println("Check the console output above for results");
            System.out.println("=".repeat(60));

        } catch (Exception e) {
            System.err.println("Error running JMeter test: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Initialize JMeter properties and settings
     */
    private static void initializeJMeter() {
        System.out.println("Initializing JMeter...");

        // Set JMeter home (use current directory if JMETER_HOME not set)
        File jmeterHome = new File(JMETER_HOME);

        // Initialize JMeter properties
        JMeterUtils.setJMeterHome(jmeterHome.getAbsolutePath());
        JMeterUtils.loadJMeterProperties(jmeterHome.getAbsolutePath() + "/bin/jmeter.properties");
        JMeterUtils.initLocale();

        System.out.println("JMeter initialized successfully");
    }

    /**
     * Create the complete test plan programmatically
     */
    private static HashTree createTestPlan() {
        System.out.println("Creating test plan...");

        // Create Test Plan
        TestPlan testPlan = new TestPlan("N11 Search Load Test Plan");
        testPlan.setProperty(TestElement.TEST_CLASS, TestPlan.class.getName());
        testPlan.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.control.gui.TestPlanGui");
        testPlan.setUserDefinedVariables(null);
        testPlan.setFunctionalMode(false);
        testPlan.setSerialized(false);

        // Create Thread Group
        ThreadGroup threadGroup = new ThreadGroup();
        threadGroup.setName("N11 Search Users");
        threadGroup.setNumThreads(NUM_THREADS);
        threadGroup.setRampUp(RAMP_UP);
        threadGroup.setProperty(TestElement.TEST_CLASS, ThreadGroup.class.getName());
        threadGroup.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.threads.gui.ThreadGroupGui");

        // Create Loop Controller
        LoopController loopController = new LoopController();
        loopController.setLoops(LOOP_COUNT);
        loopController.setFirst(true);
        loopController.setProperty(TestElement.TEST_CLASS, LoopController.class.getName());
        loopController.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.control.gui.LoopControlPanel");
        loopController.initialize();
        threadGroup.setSamplerController(loopController);

        // Create HTTP Header Manager
        HeaderManager headerManager = createHeaderManager();

        // Create HTTP Samplers for different scenarios
        HTTPSamplerProxy homepageSampler = createHomepageSampler();
        HTTPSamplerProxy searchSampler = createSearchSampler("laptop");
        HTTPSamplerProxy searchWithSortSampler = createSearchWithSortSampler("telefon", "PRICE_LOW");
        HTTPSamplerProxy paginationSampler = createPaginationSampler("kitap", 2);

        // Build test plan tree
        HashTree testPlanTree = new HashTree();
        HashTree threadGroupTree = testPlanTree.add(testPlan, threadGroup);

        // Add header manager to thread group
        threadGroupTree.add(headerManager);

        // Add samplers to thread group
        threadGroupTree.add(homepageSampler);
        threadGroupTree.add(searchSampler);
        threadGroupTree.add(searchWithSortSampler);
        threadGroupTree.add(paginationSampler);

        // Add result collector (listener)
        Summariser summer = null;
        String summariserName = JMeterUtils.getPropDefault("summariser.name", "summary");
        if (summariserName.length() > 0) {
            summer = new Summariser(summariserName);
        }

        ResultCollector logger = new ResultCollector(summer);
        logger.setFilename("results/jmeter-results.jtl");
        testPlanTree.add(testPlanTree.getArray()[0], logger);

        System.out.println("Test plan created successfully");
        return testPlanTree;
    }

    /**
     * Create HTTP Header Manager with browser headers
     */
    private static HeaderManager createHeaderManager() {
        HeaderManager headerManager = new HeaderManager();
        headerManager.setName("HTTP Header Manager");
        headerManager.setProperty(TestElement.TEST_CLASS, HeaderManager.class.getName());
        headerManager.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.protocol.http.gui.HeaderPanel");

        headerManager.add(new Header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36"));
        headerManager.add(new Header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8"));
        headerManager.add(new Header("Accept-Language", "tr-TR,tr;q=0.9,en-US;q=0.8,en;q=0.7"));
        headerManager.add(new Header("Accept-Encoding", "gzip, deflate, br"));
        headerManager.add(new Header("Connection", "keep-alive"));

        return headerManager;
    }

    /**
     * Create HTTP Sampler for homepage
     */
    private static HTTPSamplerProxy createHomepageSampler() {
        HTTPSamplerProxy sampler = new HTTPSamplerProxy();
        sampler.setName("01 - Visit Homepage");
        sampler.setDomain("www.n11.com");
        sampler.setProtocol("https");
        sampler.setPath("/");
        sampler.setMethod("GET");
        sampler.setFollowRedirects(true);
        sampler.setUseKeepAlive(true);
        sampler.setProperty(TestElement.TEST_CLASS, HTTPSamplerProxy.class.getName());
        sampler.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.protocol.http.control.gui.HttpTestSampleGui");

        return sampler;
    }

    /**
     * Create HTTP Sampler for basic search
     */
    private static HTTPSamplerProxy createSearchSampler(String keyword) {
        HTTPSamplerProxy sampler = new HTTPSamplerProxy();
        sampler.setName("02 - Search: " + keyword);
        sampler.setDomain("www.n11.com");
        sampler.setProtocol("https");
        sampler.setPath("/arama");
        sampler.setMethod("GET");
        sampler.addArgument("q", keyword);
        sampler.setFollowRedirects(true);
        sampler.setUseKeepAlive(true);
        sampler.setProperty(TestElement.TEST_CLASS, HTTPSamplerProxy.class.getName());
        sampler.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.protocol.http.control.gui.HttpTestSampleGui");

        return sampler;
    }

    /**
     * Create HTTP Sampler for search with sorting
     */
    private static HTTPSamplerProxy createSearchWithSortSampler(String keyword, String sort) {
        HTTPSamplerProxy sampler = new HTTPSamplerProxy();
        sampler.setName("03 - Search with Sort: " + keyword);
        sampler.setDomain("www.n11.com");
        sampler.setProtocol("https");
        sampler.setPath("/arama");
        sampler.setMethod("GET");
        sampler.addArgument("q", keyword);
        sampler.addArgument("srt", sort);
        sampler.setFollowRedirects(true);
        sampler.setUseKeepAlive(true);
        sampler.setProperty(TestElement.TEST_CLASS, HTTPSamplerProxy.class.getName());
        sampler.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.protocol.http.control.gui.HttpTestSampleGui");

        return sampler;
    }

    /**
     * Create HTTP Sampler for pagination
     */
    private static HTTPSamplerProxy createPaginationSampler(String keyword, int page) {
        HTTPSamplerProxy sampler = new HTTPSamplerProxy();
        sampler.setName("04 - Pagination Page " + page + ": " + keyword);
        sampler.setDomain("www.n11.com");
        sampler.setProtocol("https");
        sampler.setPath("/arama");
        sampler.setMethod("GET");
        sampler.addArgument("q", keyword);
        sampler.addArgument("pg", String.valueOf(page));
        sampler.setFollowRedirects(true);
        sampler.setUseKeepAlive(true);
        sampler.setProperty(TestElement.TEST_CLASS, HTTPSamplerProxy.class.getName());
        sampler.setProperty(TestElement.GUI_CLASS, "org.apache.jmeter.protocol.http.control.gui.HttpTestSampleGui");

        return sampler;
    }

    /**
     * Run the JMeter test
     */
    private static void runTest(HashTree testPlanTree) {
        System.out.println("\nStarting test execution...\n");

        // Create results directory
        File resultsDir = new File("results");
        if (!resultsDir.exists()) {
            resultsDir.mkdirs();
        }

        // Create JMeter engine
        StandardJMeterEngine jmeter = new StandardJMeterEngine();

        // Configure and run
        jmeter.configure(testPlanTree);
        jmeter.run();

        System.out.println("\nTest execution finished");
    }

    /**
     * Save test plan to .jmx file for future use
     */
    @SuppressWarnings("unused")
    private static void saveTestPlan(HashTree testPlanTree, String filename) {
        try {
            SaveService.saveTree(testPlanTree, new FileOutputStream(filename));
            System.out.println("Test plan saved to: " + filename);
        } catch (Exception e) {
            System.err.println("Error saving test plan: " + e.getMessage());
        }
    }
}

