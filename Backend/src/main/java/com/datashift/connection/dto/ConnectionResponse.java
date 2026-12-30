package com.datashift.connection.dto;

import java.time.Instant;

public class ConnectionResponse {

    private String id;
    private String name;
    private String description;
    private Instant createdAt;

    public ConnectionResponse(
            String id,
            String name,
            String description,
            Instant createdAt) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}