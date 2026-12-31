package com.datashift.connection.dto;

import jakarta.validation.constraints.Size;

public class ConnectionUpdateRequest {

    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;

    @Size(max = 2048, message = "URI must not exceed 2048 characters")
    private String uri;

    @Size(max = 250, message = "Description must not exceed 250 characters")
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}