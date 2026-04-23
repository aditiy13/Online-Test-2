package src;

import java.io.File;

public class LogProcessingSystem {
    private static final String LOG_DIR = "C:\\Users\\asus\\Desktop\\Java Test 2\\logs";
    private static final String OUTPUT_FILE = "C:\\Users\\asus\\Desktop\\Java Test 2\\report.txt";

    public static void main(String[] args) {
        System.out.println("=== Concurrent Log Processing System ===");
        System.out.println();

        ActivityAggregator aggregator = new ActivityAggregator();

        File logDir = new File(LOG_DIR);
        
        if (!logDir.exists()) {
            System.err.println("Error: Log directory does not exist: " + LOG_DIR);
            return;
        }
        
        if (!logDir.isDirectory()) {
            System.err.println("Error: Path is not a directory: " + LOG_DIR);
            return;
        }

        File[] logFiles = logDir.listFiles((dir, name) -> name.endsWith(".txt"));
        
        if (logFiles == null || logFiles.length == 0) {
            System.err.println("No log files found in directory: " + LOG_DIR);
            return;
        }

        System.out.println("Found " + logFiles.length + " log file(s) to process");
        System.out.println();

        Thread[] threads = new Thread[logFiles.length];
        
        for (int i = 0; i < logFiles.length; i++) {
            String filePath = logFiles[i].getAbsolutePath();
            LogProcessor processor = new LogProcessor(filePath, aggregator);
            threads[i] = new Thread(processor, "Thread-" + (i + 1));
        }

        System.out.println("Starting " + threads.length + " threads...");
        long startTime = System.currentTimeMillis();
        
        for (Thread thread : threads) {
            thread.start();
        }

        try {
            for (Thread thread : threads) {
                thread.join();
            }
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        long endTime = System.currentTimeMillis();
        System.out.println();
        System.out.println("All threads completed in " + (endTime - startTime) + " ms");
        System.out.println();

        ReportGenerator reportGenerator = new ReportGenerator(aggregator, OUTPUT_FILE);
        reportGenerator.generateSimpleReport();

        System.out.println();
        System.out.println("=== Processing Complete ===");
    }
}