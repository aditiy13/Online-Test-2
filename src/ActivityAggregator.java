package src;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ActivityAggregator {
    private final Map<String, AtomicInteger> userActivityMap;
    private final Map<String, AtomicInteger> actionTypeMap;

    public ActivityAggregator() {
        this.userActivityMap = new ConcurrentHashMap<>();
        this.actionTypeMap = new ConcurrentHashMap<>();
    }

    public void incrementUserActivity(String userId) {
        userActivityMap.computeIfAbsent(userId, k -> new AtomicInteger(0)).incrementAndGet();
    }

    public void incrementActionType(String action) {
        actionTypeMap.computeIfAbsent(action, k -> new AtomicInteger(0)).incrementAndGet();
    }

    public int getUserActivityCount(String userId) {
        AtomicInteger count = userActivityMap.get(userId);
        return count != null ? count.get() : 0;
    }

    public int getActionTypeCount(String action) {
        AtomicInteger count = actionTypeMap.get(action);
        return count != null ? count.get() : 0;
    }

    public Map<String, Integer> getAllUserActivities() {
        Map<String, Integer> result = new ConcurrentHashMap<>();
        for (Map.Entry<String, AtomicInteger> entry : userActivityMap.entrySet()) {
            result.put(entry.getKey(), entry.getValue().get());
        }
        return result;
    }

    public Map<String, Integer> getAllActionTypes() {
        Map<String, Integer> result = new ConcurrentHashMap<>();
        for (Map.Entry<String, AtomicInteger> entry : actionTypeMap.entrySet()) {
            result.put(entry.getKey(), entry.getValue().get());
        }
        return result;
    }

    public int getUniqueUserCount() {
        return userActivityMap.size();
    }

    public String getMostActiveUser() {
        String mostActive = null;
        int maxCount = 0;
        for (Map.Entry<String, AtomicInteger> entry : userActivityMap.entrySet()) {
            int count = entry.getValue().get();
            if (count > maxCount) {
                maxCount = count;
                mostActive = entry.getKey();
            }
        }
        return mostActive;
    }

    public void clear() {
        userActivityMap.clear();
        actionTypeMap.clear();
    }
}