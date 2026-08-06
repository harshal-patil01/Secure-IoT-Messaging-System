package com.harsh.iot;

import java.util.*;

public class AccessControlManager {

    private static final Set<String> revokedUsers = new HashSet<>();
    private static final Map<String, Set<String>> topicAccess = new HashMap<>();

    static {
        // Example topic access configuration
        topicAccess.put("iot/topic", new HashSet<>(Arrays.asList("subscriber-client")));
    }

    public static boolean isUserRevoked(String userId) {
        return revokedUsers.contains(userId);
    }

    public static boolean isUserAuthorized(String userId, String topic) {
        return topicAccess.containsKey(topic) &&
               topicAccess.get(topic).contains(userId);
    }

    public static void revokeUser(String userId) {
        revokedUsers.add(userId);
    }
}