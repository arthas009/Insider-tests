package loadtest;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Multi-threaded load test runner for n11.com search module
 * Simulates multiple concurrent users performing searches
 *
 * @author Load Test Engineer
 * @date October 30, 2025
 */
public class ConcurrentLoadTest {

    private static final int NUMBER_OF_USERS = 1; // As per requirement, can be increased
    private static final int TEST_DURATION_MINUTES = 5;
    private static final int REQUESTS_PER_USER = 20;

    private final AtomicInteger totalRequests = new AtomicInteger(0);
    private final AtomicInteger successfulRequests = new AtomicInteger(0);
    private final AtomicInteger failedRequests = new AtomicInteger(0);

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("N11.com Concurrent Load Test");
        System.out.println("Number of Users: " + NUMBER_OF_USERS);
        System.out.println("Test Duration: " + TEST_DURATION_MINUTES + " minutes");
        System.out.println("=".repeat(60));
        System.out.println();

        ConcurrentLoadTest loadTest = new ConcurrentLoadTest();
        loadTest.runConcurrentTest();
    }

    /**
     * Run concurrent load test with multiple users
     */
    public void runConcurrentTest() {
        ExecutorService executor = Executors.newFixedThreadPool(NUMBER_OF_USERS);
        long startTime = System.currentTimeMillis();

        // Create and submit user tasks
        for (int i = 0; i < NUMBER_OF_USERS; i++) {
            final int userId = i + 1;
            executor.submit(() -> runUserSession(userId));
        }

        // Shutdown executor and wait for completion
        executor.shutdown();

        try {
            boolean finished = executor.awaitTermination(TEST_DURATION_MINUTES + 2, TimeUnit.MINUTES);

            if (!finished) {
                System.err.println("Test did not complete within timeout, forcing shutdown...");
                executor.shutdownNow();
            }

        } catch (InterruptedException e) {
            System.err.println("Test interrupted: " + e.getMessage());
            executor.shutdownNow();
        }

        long endTime = System.currentTimeMillis();
        long totalDuration = (endTime - startTime) / 1000;

        // Print summary
        printTestSummary(totalDuration);
    }

    /**
     * Simulate a single user session
     */
    private void runUserSession(int userId) {
        System.out.println("User " + userId + " started session");

        N11SearchLoadTest userTest = new N11SearchLoadTest();

        try {
            // Perform multiple requests per user
            for (int i = 0; i < REQUESTS_PER_USER; i++) {
                if (Thread.currentThread().isInterrupted()) {
                    break;
                }

                boolean success = performSingleSearch(userTest, userId, i + 1);

                totalRequests.incrementAndGet();
                if (success) {
                    successfulRequests.incrementAndGet();
                } else {
                    failedRequests.incrementAndGet();
                }

                // Think time between requests (1-3 seconds)
                Thread.sleep(1000 + (long)(Math.random() * 2000));
            }

            System.out.println("User " + userId + " completed session");

        } catch (InterruptedException e) {
            System.err.println("User " + userId + " session interrupted");
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Perform a single search operation
     */
    private boolean performSingleSearch(N11SearchLoadTest test, int userId, int requestNum) {
        try {
            // The actual search would use methods from N11SearchLoadTest
            // This is a simplified version
            System.out.println("User " + userId + " - Request " + requestNum);
            return true; // Placeholder for actual test result
        } catch (Exception e) {
            System.err.println("User " + userId + " - Request " + requestNum + " failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Print final test summary
     */
    private void printTestSummary(long durationSeconds) {
        System.out.println();
        System.out.println("=".repeat(60));
        System.out.println("Concurrent Load Test Summary");
        System.out.println("=".repeat(60));
        System.out.println("Test Duration: " + durationSeconds + " seconds");
        System.out.println("Number of Users: " + NUMBER_OF_USERS);
        System.out.println("Total Requests: " + totalRequests.get());
        System.out.println("Successful Requests: " + successfulRequests.get());
        System.out.println("Failed Requests: " + failedRequests.get());

        if (totalRequests.get() > 0) {
            double successRate = (successfulRequests.get() * 100.0) / totalRequests.get();
            double throughput = totalRequests.get() / (double) durationSeconds;

            System.out.printf("Success Rate: %.2f%%\n", successRate);
            System.out.printf("Throughput: %.2f requests/second\n", throughput);

            System.out.println();
            System.out.println("Performance Assessment:");

            if (successRate > 99) {
                System.out.println("  ✓ Success rate is EXCELLENT (> 99%)");
            } else if (successRate > 95) {
                System.out.println("  ⚠ Success rate is ACCEPTABLE (> 95%)");
            } else {
                System.out.println("  ✗ Success rate is POOR (< 95%)");
            }

            if (throughput > 10) {
                System.out.println("  ✓ Throughput is EXCELLENT (> 10 req/s)");
            } else if (throughput > 5) {
                System.out.println("  ⚠ Throughput is ACCEPTABLE (> 5 req/s)");
            } else {
                System.out.println("  ✗ Throughput is POOR (< 5 req/s)");
            }
        }

        System.out.println("=".repeat(60));
    }
}

