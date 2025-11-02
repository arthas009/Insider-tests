import java.util.Scanner;

/**
 * Main entry point for N11.com Load Testing Project
 * This class provides a menu to run different test scenarios
 *
 * @author Load Test Engineer
 * @date October 30, 2025
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("   N11.com Search Module - Load Testing Suite");
        System.out.println("=".repeat(70));
        System.out.println();
        System.out.println("Available Test Options:");
        System.out.println();
        System.out.println("1. Run Sequential Load Test (N11SearchLoadTest.java)");
        System.out.println("2. Run Concurrent Load Test (Multi-threaded)");
        System.out.println("3. View Test Scenarios Documentation");
        System.out.println("4. View JMeter Instructions");
        System.out.println("5. Exit");
        System.out.println();
        System.out.println("=".repeat(70));

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter your choice (1-5): ");

            try {
                int choice = scanner.nextInt();
                System.out.println();

                switch (choice) {
                    case 1:
                        runSequentialTest();
                        break;
                    case 2:
                        runConcurrentTest();
                        break;
                    case 3:
                        showDocumentation();
                        break;
                    case 4:
                        showJMeterInstructions();
                        break;
                    case 5:
                        System.out.println("Exiting... Thank you!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter 1-5.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number (1-5).");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    /**
     * Run sequential HTTP load test
     */
    private static void runSequentialTest() {
        System.out.println("Starting Sequential Load Test...");
        System.out.println("-".repeat(70));
        System.out.println("This test will execute various search scenarios sequentially.");
        System.out.println();
        try {
            loadtest.N11SearchLoadTest.main(new String[]{});
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Show JMeter test instructions
     */
    private static void showJMeterInstructions() {
        System.out.println("JMeter Load Test Instructions");
        System.out.println("-".repeat(70));
        System.out.println();
        System.out.println("JMeter is a separate tool that provides more advanced load testing.");
        System.out.println("The test plan 'N11SearchLoadTest.jmx' is available in the project root.");
        System.out.println();
        System.out.println("To run JMeter tests:");
        System.out.println();
        System.out.println("Method 1 - JMeter GUI (Recommended for beginners):");
        System.out.println("  1. Download JMeter from: https://jmeter.apache.org/download_jmeter.cgi");
        System.out.println("  2. Extract and run: bin\\jmeter.bat (Windows)");
        System.out.println("  3. File -> Open -> N11SearchLoadTest.jmx");
        System.out.println("  4. Click the green 'Start' button");
        System.out.println();
        System.out.println("Method 2 - JMeter Non-GUI (For production load tests):");
        System.out.println("  jmeter -n -t N11SearchLoadTest.jmx -l results\\results.jtl -e -o results\\report");
        System.out.println();
        System.out.println("Note about 403 errors:");
        System.out.println("  - n11.com has bot protection that may block automated requests");
        System.out.println("  - The test includes realistic headers and delays to minimize this");
        System.out.println("  - If you still get 403s, try increasing the think time delays");
        System.out.println();
    }

    /**
     * Run concurrent load test
     */
    private static void runConcurrentTest() {
        System.out.println("Starting Concurrent Load Test...");
        System.out.println("-".repeat(70));
        System.out.println("This test simulates multiple users accessing the site simultaneously.");
        System.out.println();
        try {
            loadtest.ConcurrentLoadTest.main(new String[]{});
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Show test scenarios documentation
     */
    private static void showDocumentation() {
        System.out.println("Test Scenarios Documentation");
        System.out.println("-".repeat(70));
        System.out.println();
        System.out.println("For detailed test scenarios, please see:");
        System.out.println("  - TEST_SCENARIOS.md (Test scenarios and acceptance criteria)");
        System.out.println("  - README.md (Setup and execution guide)");
        System.out.println();
        System.out.println("Test Scenarios Summary:");
        System.out.println("  1. Homepage Load Test");
        System.out.println("  2. Basic Product Search");
        System.out.println("  3. Search with Filters and Sorting");
        System.out.println("  4. Search Result Pagination");
        System.out.println("  5. Edge Cases (empty search, special characters)");
        System.out.println("  6. Concurrent User Load");
        System.out.println();
        System.out.println("Target: https://www.n11.com/");
        System.out.println("Test Data: Turkish product keywords (laptop, telefon, etc.)");
        System.out.println();
        System.out.println("Performance Targets:");
        System.out.println("  - Response Time: < 2s (avg), < 3s (95th percentile)");
        System.out.println("  - Success Rate: > 99%");
        System.out.println("  - Throughput: > 10 requests/second");
        System.out.println();
    }
}