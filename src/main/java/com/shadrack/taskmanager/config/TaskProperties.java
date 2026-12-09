package com.shadrack.taskmanager.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.task")
public class TaskProperties {
    private int defaultPageSize;
    private int maximumPageSize;
    private boolean allowTaskDeletion;

    public int getDefaultPageSize() {
        return defaultPageSize;
    }

    public void setDefaultPageSize(int defaultPageSize) {
        this.defaultPageSize = defaultPageSize;
    }

    public int getMaximumPageSize() {
        return maximumPageSize;
    }

    public void setMaximumPageSize(int maximumPageSize) {
        this.maximumPageSize = maximumPageSize;
    }

    public boolean isAllowTaskDeletion() {
        return allowTaskDeletion;
    }

    public void setAllowTaskDeletion(boolean allowTaskDeletion) {
        this.allowTaskDeletion = allowTaskDeletion;
    }
}
