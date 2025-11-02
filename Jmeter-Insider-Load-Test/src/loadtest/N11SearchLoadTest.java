package loadtest;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * N11.com Search Module Load Test
 * This class performs load testing on the n11.com search functionality
 *
 * IMPORTANT: n11.com has bot protection that may cause 403 Forbidden errors.
 * See TROUBLESHOOTING_403.md for solutions and explanation.
 *
 * @author Yusuf ALTIPARMAK
 * @date November 1, 2025
 */
public class N11SearchLoadTest {

    // Base URL for n11.com
    private static final String BASE_URL = "https://www.n11.com";

    // Search keywords in Turkish (n11.com is a Turkish e-commerce site)
    private static final String[] SEARCH_KEYWORDS = {
        "laptop",
        "telefon",
        "ayakkabı",
        "kitap",
        "televizyon",
        "çanta",
        "saat",
        "kulaklık",
        "kamera",
        "tablet",
        "oyun konsolu",
        "spor ayakkabı",
        "cep telefonu",
        "bilgisayar",
        "elektronik"
    };

    // Sort options for search
    private static final String[] SORT_OPTIONS = {
        "PRICE_LOW",
        "PRICE_HIGH",
        "POPULAR",
        "NEWEST"
    };

    // HTTP Client for making requests
    private final HttpClient httpClient;

    // Random generator for selecting test data
    private final Random random;

    // Statistics tracking
    private final TestStatistics stats;

    /**
     * Constructor initializes the HTTP client and test components
     */
    public N11SearchLoadTest() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        this.random = new Random();
        this.stats = new TestStatistics();
    }

    /**
     * Main method to run the load test
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("N11.com Search Module Load Test");
        System.out.println("Target: " + BASE_URL);
        System.out.println("=".repeat(60));
        System.out.println();
        System.out.println("⚠️  NOTE: n11.com has bot protection.");
        System.out.println("   You may see 403 errors - this is expected.");
        System.out.println("   See TROUBLESHOOTING_403.md for details.");
        System.out.println();

        N11SearchLoadTest loadTest = new N11SearchLoadTest();

        // Run test scenarios
        try {
            loadTest.runAllScenarios();
        } catch (Exception e) {
            System.err.println("Error running tests: " + e.getMessage());
            e.printStackTrace();
        }

        // Print final statistics
        System.out.println();
        System.out.println("=".repeat(60));
        System.out.println("Test Completed - Final Statistics");
        System.out.println("=".repeat(60));
        loadTest.stats.printStatistics();
    }

    /**
     * Run all test scenarios
     */
    public void runAllScenarios() throws InterruptedException {
        System.out.println("Starting test scenarios...\n");

        // Scenario 1: Visit Homepage
        System.out.println("Scenario 1: Homepage Load Test");
        testHomepage();
        Thread.sleep(1000);

        // Scenario 2: Basic Search
        System.out.println("\nScenario 2: Basic Search Test");
        for (int i = 0; i < 5; i++) {
            testBasicSearch();
            Thread.sleep(random.nextInt(2000) + 1000); // 1-3 seconds think time
        }

        // Scenario 3: Search with Filters
        System.out.println("\nScenario 3: Search with Filters Test");
        for (int i = 0; i < 3; i++) {
            testSearchWithFilters();
            Thread.sleep(random.nextInt(2000) + 1000);
        }

        // Scenario 4: Pagination
        System.out.println("\nScenario 4: Pagination Test");
        for (int i = 0; i < 3; i++) {
            testPagination();
            Thread.sleep(random.nextInt(2000) + 1000);
        }

        // Scenario 5: Edge Cases
        System.out.println("\nScenario 5: Edge Cases Test");
        testEdgeCases();

        // Scenario 6: Complete User Journey
        System.out.println("\nScenario 6: Complete User Journey");
        testCompleteUserJourney();
    }

    /**
     * Test Scenario 1: Visit Homepage
     */
    private void testHomepage() {
        String testName = "Homepage";
        System.out.println("  - Loading homepage...");

        try {
            HttpRequest request = buildRequest(BASE_URL);
            long startTime = System.currentTimeMillis();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            long responseTime = System.currentTimeMillis() - startTime;

            boolean success = response.statusCode() == 200;
            stats.recordRequest(testName, responseTime, success, response.statusCode());

            if (success) {
                System.out.println("  ✓ Homepage loaded successfully (" + responseTime + "ms)");
            } else {
                System.out.println("  ✗ Homepage failed with status: " + response.statusCode());
                if (response.statusCode() == 403) {
                    System.out.println("     Note: 403 indicates bot detection. Website has anti-automation protection.");
                }
            }

        } catch (Exception e) {
            stats.recordRequest(testName, 0, false, 0);
            System.err.println("  ✗ Homepage error: " + e.getMessage());
        }
    }

    /**
     * Test Scenario 2: Basic Search
     */
    private void testBasicSearch() {
        String keyword = SEARCH_KEYWORDS[random.nextInt(SEARCH_KEYWORDS.length)];
        String testName = "Basic Search";
        System.out.println("  - Searching for: " + keyword);

        try {
            String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
            String url = BASE_URL + "/arama?q=" + encodedKeyword;

            HttpRequest request = buildRequest(url);
            long startTime = System.currentTimeMillis();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            long responseTime = System.currentTimeMillis() - startTime;

            boolean success = validateSearchResponse(response, keyword);
            stats.recordRequest(testName, responseTime, success, response.statusCode());

            if (success) {
                System.out.println("  ✓ Search successful (" + responseTime + "ms) - Status: " + response.statusCode());
            } else {
                System.out.println("  ✗ Search failed - Status: " + response.statusCode());
                if (response.statusCode() == 403) {
                    System.out.println("     Note: Bot detection triggered. Try increasing delays between requests.");
                }
            }

        } catch (Exception e) {
            stats.recordRequest(testName, 0, false, 0);
            System.err.println("  ✗ Search error for '" + keyword + "': " + e.getMessage());
        }
    }

    /**
     * Test Scenario 3: Search with Filters and Sorting
     */
    private void testSearchWithFilters() {
        String keyword = SEARCH_KEYWORDS[random.nextInt(SEARCH_KEYWORDS.length)];
        String sort = SORT_OPTIONS[random.nextInt(SORT_OPTIONS.length)];
        String testName = "Search with Filters";
        System.out.println("  - Searching for: " + keyword + " with sort: " + sort);

        try {
            String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
            String url = BASE_URL + "/arama?q=" + encodedKeyword + "&srt=" + sort;

            HttpRequest request = buildRequest(url);
            long startTime = System.currentTimeMillis();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            long responseTime = System.currentTimeMillis() - startTime;

            boolean success = response.statusCode() == 200;
            stats.recordRequest(testName, responseTime, success, response.statusCode());

            if (success) {
                System.out.println("  ✓ Filtered search successful (" + responseTime + "ms)");
            } else {
                System.out.println("  ✗ Filtered search failed - Status: " + response.statusCode());
            }

        } catch (Exception e) {
            stats.recordRequest(testName, 0, false, 0);
            System.err.println("  ✗ Filtered search error: " + e.getMessage());
        }
    }

    /**
     * Test Scenario 4: Search Result Pagination
     */
    private void testPagination() {
        String keyword = SEARCH_KEYWORDS[random.nextInt(SEARCH_KEYWORDS.length)];
        int page = random.nextInt(4) + 2; // Pages 2-5
        String testName = "Pagination";
        System.out.println("  - Loading page " + page + " for: " + keyword);

        try {
            String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
            String url = BASE_URL + "/arama?q=" + encodedKeyword + "&pg=" + page;

            HttpRequest request = buildRequest(url);
            long startTime = System.currentTimeMillis();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            long responseTime = System.currentTimeMillis() - startTime;

            boolean success = response.statusCode() == 200;
            stats.recordRequest(testName, responseTime, success, response.statusCode());

            if (success) {
                System.out.println("  ✓ Page " + page + " loaded successfully (" + responseTime + "ms)");
            } else {
                System.out.println("  ✗ Pagination failed - Status: " + response.statusCode());
            }

        } catch (Exception e) {
            stats.recordRequest(testName, 0, false, 0);
            System.err.println("  ✗ Pagination error: " + e.getMessage());
        }
    }

    /**
     * Test Scenario 5: Edge Cases
     */
    private void testEdgeCases() {
        String[] edgeCases = {
            "",  // Empty search
            "a",  // Single character
            "xyz123abc456def",  // Non-existent product
            "laptop çanta telefon saat",  // Multiple words
            "iPhone 15 Pro Max 256GB"  // Very specific search
        };

        String testName = "Edge Cases";

        for (String keyword : edgeCases) {
            System.out.println("  - Testing edge case: '" + keyword + "'");

            try {
                String encodedKeyword = URLEncoder.encode(keyword, StandardCharsets.UTF_8);
                String url = BASE_URL + "/arama?q=" + encodedKeyword;

                HttpRequest request = buildRequest(url);
                long startTime = System.currentTimeMillis();

                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
                long responseTime = System.currentTimeMillis() - startTime;

                // For edge cases, accept 200 or 404
                boolean success = response.statusCode() == 200 || response.statusCode() == 404;
                stats.recordRequest(testName, responseTime, success, response.statusCode());

                if (success) {
                    System.out.println("  ✓ Edge case handled (" + responseTime + "ms) - Status: " + response.statusCode());
                } else {
                    System.out.println("  ✗ Edge case failed - Status: " + response.statusCode());
                }

                Thread.sleep(500); // Small delay between edge cases

            } catch (Exception e) {
                stats.recordRequest(testName, 0, false, 0);
                System.err.println("  ✗ Edge case error: " + e.getMessage());
            }
        }
    }

    /**
     * Test Scenario 6: Complete User Journey
     */
    private void testCompleteUserJourney() {
        System.out.println("  - Starting complete user journey...");

        try {
            // Step 1: Visit homepage
            System.out.println("  - Step 1: Loading homepage");
            HttpRequest homeRequest = buildRequest(BASE_URL);
            HttpResponse<String> homeResponse = httpClient.send(homeRequest, HttpResponse.BodyHandlers.ofString());
            Thread.sleep(1000);

            // Step 2: First search
            String keyword1 = SEARCH_KEYWORDS[random.nextInt(SEARCH_KEYWORDS.length)];
            System.out.println("  - Step 2: Searching for '" + keyword1 + "'");
            String url1 = BASE_URL + "/arama?q=" + URLEncoder.encode(keyword1, StandardCharsets.UTF_8);
            HttpRequest searchRequest1 = buildRequest(url1);
            HttpResponse<String> searchResponse1 = httpClient.send(searchRequest1, HttpResponse.BodyHandlers.ofString());
            Thread.sleep(2000);

            // Step 3: Navigate to page 2
            System.out.println("  - Step 3: Loading page 2");
            String url2 = BASE_URL + "/arama?q=" + URLEncoder.encode(keyword1, StandardCharsets.UTF_8) + "&pg=2";
            HttpRequest pageRequest = buildRequest(url2);
            HttpResponse<String> pageResponse = httpClient.send(pageRequest, HttpResponse.BodyHandlers.ofString());
            Thread.sleep(1000);

            // Step 4: New search
            String keyword2 = SEARCH_KEYWORDS[random.nextInt(SEARCH_KEYWORDS.length)];
            System.out.println("  - Step 4: New search for '" + keyword2 + "'");
            String url3 = BASE_URL + "/arama?q=" + URLEncoder.encode(keyword2, StandardCharsets.UTF_8);
            HttpRequest searchRequest2 = buildRequest(url3);
            HttpResponse<String> searchResponse2 = httpClient.send(searchRequest2, HttpResponse.BodyHandlers.ofString());

            boolean allSuccess = homeResponse.statusCode() == 200 &&
                                searchResponse1.statusCode() == 200 &&
                                pageResponse.statusCode() == 200 &&
                                searchResponse2.statusCode() == 200;

            if (allSuccess) {
                System.out.println("  ✓ User journey completed successfully");
            } else {
                System.out.println("  ✗ User journey had failures");
            }

        } catch (Exception e) {
            System.err.println("  ✗ User journey error: " + e.getMessage());
        }
    }

    /**
     * Build an HTTP request with appropriate headers to mimic real browser behavior
     */
    private HttpRequest buildRequest(String url) {
        return HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(15))
                .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7")
                .header("Accept-Language", "tr-TR,tr;q=0.9,en-US;q=0.8,en;q=0.7")
                .header("Accept-Encoding", "gzip, deflate, br")
                .header("Upgrade-Insecure-Requests", "1")
                .header("Sec-Fetch-Dest", "document")
                .header("Sec-Fetch-Mode", "navigate")
                .header("Sec-Fetch-Site", "none")
                .header("Sec-Fetch-User", "?1")
                .header("Cache-Control", "max-age=0")
                // Note: "Connection", "Content-Length", and "Host" headers are restricted in Java HttpClient
                // They are automatically managed by the HTTP client
                .GET()
                .build();
    }

    /**
     * Validate search response contains expected content
     */
    private boolean validateSearchResponse(HttpResponse<String> response, String keyword) {
        if (response.statusCode() != 200) {
            return false;
        }

        try {
            String content = response.body().toLowerCase();

            // Check for common indicators of successful search results
            int indicators = 0;
            if (content.contains("product") || content.contains("ürün")) indicators++;
            if (content.contains("result") || content.contains("sonuç")) indicators++;
            if (content.length() > 5000) indicators++;
            if (content.contains("price") || content.contains("fiyat")) indicators++;

            // At least 2 indicators should be present
            return indicators >= 2;

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Inner class for tracking test statistics
     */
    private static class TestStatistics {
        private int totalRequests = 0;
        private int successfulRequests = 0;
        private int failedRequests = 0;
        private long totalResponseTime = 0;
        private long minResponseTime = Long.MAX_VALUE;
        private long maxResponseTime = 0;
        private final List<Long> responseTimes = new ArrayList<>();

        public synchronized void recordRequest(String testName, long responseTime, boolean success, int statusCode) {
            totalRequests++;

            if (success) {
                successfulRequests++;
            } else {
                failedRequests++;
            }

            if (responseTime > 0) {
                totalResponseTime += responseTime;
                responseTimes.add(responseTime);
                minResponseTime = Math.min(minResponseTime, responseTime);
                maxResponseTime = Math.max(maxResponseTime, responseTime);
            }
        }

        public void printStatistics() {
            System.out.println("Total Requests: " + totalRequests);
            System.out.println("Successful Requests: " + successfulRequests);
            System.out.println("Failed Requests: " + failedRequests);

            if (totalRequests > 0) {
                double successRate = (successfulRequests * 100.0) / totalRequests;
                System.out.printf("Success Rate: %.2f%%\n", successRate);
            }

            if (!responseTimes.isEmpty()) {
                long avgResponseTime = totalResponseTime / responseTimes.size();
                System.out.println("\nResponse Time Statistics:");
                System.out.println("  Min: " + minResponseTime + "ms");
                System.out.println("  Max: " + maxResponseTime + "ms");
                System.out.println("  Avg: " + avgResponseTime + "ms");
                System.out.println("  95th Percentile: " + calculatePercentile(95) + "ms");

                // Performance evaluation
                System.out.println("\nPerformance Evaluation:");
                if (avgResponseTime < 2000) {
                    System.out.println("  ✓ Average response time is EXCELLENT (< 2s)");
                } else if (avgResponseTime < 5000) {
                    System.out.println("  ⚠ Average response time is ACCEPTABLE (< 5s)");
                } else {
                    System.out.println("  ✗ Average response time is POOR (> 5s)");
                }

                double successRate = (successfulRequests * 100.0) / totalRequests;
                if (successRate > 99) {
                    System.out.println("  ✓ Success rate is EXCELLENT (> 99%)");
                } else if (successRate > 95) {
                    System.out.println("  ⚠ Success rate is ACCEPTABLE (> 95%)");
                } else {
                    System.out.println("  ✗ Success rate is POOR (< 95%)");
                }
            }
        }

        private long calculatePercentile(int percentile) {
            if (responseTimes.isEmpty()) return 0;

            List<Long> sorted = new ArrayList<>(responseTimes);
            sorted.sort(Long::compareTo);

            int index = (int) Math.ceil((percentile / 100.0) * sorted.size()) - 1;
            return sorted.get(Math.max(0, index));
        }
    }
}

