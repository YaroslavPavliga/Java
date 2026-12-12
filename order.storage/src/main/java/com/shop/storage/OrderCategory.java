package com.shop.storage;

public enum OrderCategory {
    ELECTRONICS("Електроніка", 1),
    CLOTHING("Одяг", 2);

    private final String title;
    private final int priorityLevel;

    OrderCategory(String title, int priorityLevel) {
        this.title = title;
        this.priorityLevel = priorityLevel;
    }

    public String getTitle() {
        return title;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }
}