package src;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogProcessor implements Runnable {
    private final String filePath;
    private final ActivityAggregator aggregator;
    private static final Pattern LOG_PATTERN = 
        Pattern.compile("^(\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2})\\s+(\\S+)\\s+(\\S+)$");

    public LogProcessor(String filePath, ActivityAggregator aggregator) {
        this.filePath = filePath;
        this.aggregator = aggregator;
    }

    @Override
    public void run() {
        System.out.println("Processing file: " + filePath + " (Thread: " + Thread.currentThread().getName() + ")");
        
        File file = new File(filePath);
        
        if (!file.exists()) {
            System.err.println("File does not exist: " + filePath);
            return;
        }
        
        if (file.length() == 0) {
            System.out.println("Empty file: " + filePath);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;
            int validEntries = 0;
            int invalidEntries = 0;
            
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                
                if (line.isEmpty()) {
                    continue;
                }
                
                LogEntry entry = parseLine(line);
                if (entry != null) {
                    aggregator.incrementUserActivity(entry.getUserId());
                    aggregator.incrementActionType(entry.getAction());
                    validEntries++;
                } else {
                    invalidEntries++;
                    System.out.println("Invalid line " + lineNumber + " in " + filePath + ": " + line);
                }
            }
            
            System.out.println("Finished processing: " + filePath + 
                " (Valid: " + validEntries + ", Invalid: " + invalidEntries + ")");
                
        } catch (IOException e) {
            System.err.println("Error reading file " + filePath + ": " + e.getMessage());
        }
    }

    private LogEntry parseLine(String line) {
        Matcher matcher = LOG_PATTERN.matcher(line);
        if (matcher.matches()) {
            String timestamp = matcher.group(1);
            String userId = matcher.group(2);
            String action = matcher.group(3);
            return new LogEntry(timestamp, userId, action);
        }
        return null;
    }
}