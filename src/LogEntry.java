package src;

public class LogEntry {
    private String timestamp;
    private String userId;
    private String action;

    public LogEntry(String timestamp, String userId, String action) {
        this.timestamp = timestamp;
        this.userId = userId;
        this.action = action;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getUserId() {
        return userId;
    }

    public String getAction() {
        return action;
    }

    @Override
    public String toString() {
        return "LogEntry{timestamp='" + timestamp + "', userId='" + userId + "', action='" + action + "'}";
    }
}