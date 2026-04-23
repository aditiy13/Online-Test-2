package src;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportGenerator {
    private final ActivityAggregator aggregator;
    private final String outputFilePath;

    public ReportGenerator(ActivityAggregator aggregator, String outputFilePath) {
        this.aggregator = aggregator;
        this.outputFilePath = outputFilePath;
    }

    public void generateReport() {
        Map<String, Integer> userActivities = aggregator.getAllUserActivities();
        Map<String, Integer> actionTypes = aggregator.getAllActionTypes();

        List<Map.Entry<String, Integer>> sortedUsers = userActivities.entrySet()
            .stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .collect(Collectors.toList());

        List<Map.Entry<String, Integer>> sortedActions = actionTypes.entrySet()
            .stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .collect(Collectors.toList());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {
            writer.write("===== USER ACTIVITY REPORT =====");
            writer.newLine();
            writer.newLine();

            writer.write("--- User Activity Count ---");
            writer.newLine();
            for (Map.Entry<String, Integer> entry : sortedUsers) {
                writer.write(entry.getKey() + ": " + entry.getValue() + " actions");
                writer.newLine();
            }
            writer.newLine();

            writer.write("--- Action Type Breakdown ---");
            writer.newLine();
            for (Map.Entry<String, Integer> entry : sortedActions) {
                writer.write(entry.getKey() + ": " + entry.getValue());
                writer.newLine();
            }
            writer.newLine();

            writer.write("--- Summary ---");
            writer.newLine();
            writer.write("Total unique users: " + aggregator.getUniqueUserCount());
            writer.newLine();
            
            String mostActive = aggregator.getMostActiveUser();
            if (mostActive != null) {
                writer.write("Most active user: " + mostActive + 
                    " (" + userActivities.get(mostActive) + " actions)");
                writer.newLine();
            }

            System.out.println("Report generated: " + outputFilePath);

        } catch (IOException e) {
            System.err.println("Error writing report: " + e.getMessage());
        }
    }

    public void generateSimpleReport() {
        Map<String, Integer> userActivities = aggregator.getAllUserActivities();

        List<Map.Entry<String, Integer>> sortedUsers = userActivities.entrySet()
            .stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .collect(Collectors.toList());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {
            writer.write("===== USER ACTIVITY REPORT =====");
            writer.newLine();
            
            for (Map.Entry<String, Integer> entry : sortedUsers) {
                writer.write(entry.getKey() + ": " + entry.getValue() + " actions");
                writer.newLine();
            }

            System.out.println("Simple report generated: " + outputFilePath);

        } catch (IOException e) {
            System.err.println("Error writing report: " + e.getMessage());
        }
    }
}