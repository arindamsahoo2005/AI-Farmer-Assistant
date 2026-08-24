package com.arindam.aifarmerassistant;

public class ChatMessage {

    private final String message;
    private final boolean isUser;

    private final long timestamp;

    // New field for typing animation


    public ChatMessage(String message, boolean isUser) {
        this.message = message;
        this.isUser = isUser;
        this.timestamp = System.currentTimeMillis();

    }

    // Message
    public String getMessage() {
        return message;
    }

    // User or AI
    public boolean isUser() {
        return isUser;
    }

    // Timestamp
    public long getTimestamp() {
        return timestamp;
    }

    // Typing Indicator



}