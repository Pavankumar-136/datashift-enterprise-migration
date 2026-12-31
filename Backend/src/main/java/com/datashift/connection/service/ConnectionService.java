package com.datashift.connection.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.datashift.connection.domain.Connection;
import com.datashift.connection.dto.ConnectionUpdateRequest;
import com.datashift.connection.dto.ConnectionValidationResult;
import com.datashift.connection.repository.ConnectionRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ConnectionService {

    private final ConnectionRepository connectionRepository;
    private final EncryptionService encryptionService;
    private final MongoConnectionValidator mongoConnectionValidator;

    public ConnectionService(
            ConnectionRepository connectionRepository,
            EncryptionService encryptionService,
            MongoConnectionValidator mongoConnectionValidator) {

        this.connectionRepository = connectionRepository;
        this.encryptionService = encryptionService;
        this.mongoConnectionValidator = mongoConnectionValidator;
    }

    public Connection saveConnection(
            String name,
            String uri,
            String description) {

        // Step 1: Validate MongoDB connection
        ConnectionValidationResult validationResult = mongoConnectionValidator.validateConnection(uri);

        if (!validationResult.isValid()) {
            throw new IllegalArgumentException(
                    validationResult.getMessage());
        }

        // Step 2: Encrypt the URI
        String encryptedUri = encryptionService.encrypt(uri);

        // Step 3: Create connection entity
        Connection connection = new Connection(
                name,
                encryptedUri,
                description);

        // Step 4: Save connection
        return connectionRepository.save(connection);
    }

    @GetMapping
    public List<Connection> getAllConnections() {
        return connectionRepository.findAll();
    }

    public Optional<Connection> getConnectionById(String id) {
        return connectionRepository.findById(id);
    }

    public boolean deleteConnection(String id) {
        if (!connectionRepository.existsById(id)) {
            return false;
        }
        connectionRepository.deleteById(id);
        return true;
    }

    public Optional<Connection> updateConnection(
            String id, ConnectionUpdateRequest request) {

        if (request.getName() == null
                && request.getUri() == null
                && request.getDescription() == null) {
            throw new IllegalArgumentException(
                    "At least one field must be provided for update");
        }

        Optional<Connection> optionalConnection = connectionRepository.findById(id);

        if (optionalConnection.isEmpty()) {
            return Optional.empty();
        }

        Connection connection = optionalConnection.get();

        // Update name only when supplied
        if (request.getName() != null) {
            if (request.getName().isBlank()) {
                throw new IllegalArgumentException("Name cannot be blank");
            }

            connection.setName(request.getName());
        }

        // Update URI only when supplied
        if (request.getUri() != null) {
            if (request.getUri().isBlank()) {
                throw new IllegalArgumentException("URI cannot be blank");
            }

            ConnectionValidationResult validationResult = mongoConnectionValidator.validateConnection(request.getUri());

            if (!validationResult.isValid()) {
                throw new IllegalArgumentException(validationResult.getMessage());
            }

            String encryptedUri = encryptionService.encrypt(request.getUri());
            connection.setEncryptedUri(encryptedUri);
        }

        // Update description only when supplied
        if (request.getDescription() != null) {
            connection.setDescription(request.getDescription());
        }

        return Optional.of(connectionRepository.save(connection));
    }
}