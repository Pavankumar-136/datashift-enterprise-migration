package com.datashift.connection.domain;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "connections")
public class Connection {

    @Id
    private String id;

    private String name;

    private String encryptedUri;

    private String description;

    private Instant createdAt;

    public Connection() {
    }

    public Connection(String name, String encryptedUri, String description) {
        this.name = name;
        this.encryptedUri = encryptedUri;
        this.description = description;
        this.createdAt = Instant.now();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEncryptedUri() {
        return encryptedUri;
    }

    public String getDescription() {
        return description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEncryptedUri(String encryptedUri) {
        this.encryptedUri = encryptedUri;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
