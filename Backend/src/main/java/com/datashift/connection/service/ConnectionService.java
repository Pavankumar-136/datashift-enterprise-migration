package com.datashift.connection.service;

import org.springframework.stereotype.Service;

import com.datashift.connection.domain.Connection;
import com.datashift.connection.dto.ConnectionValidationResult;
import com.datashift.connection.repository.ConnectionRepository;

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
        ConnectionValidationResult validationResult =
                mongoConnectionValidator.validateConnection(uri);

        if (!validationResult.isValid()) {
            throw new IllegalArgumentException(
                    validationResult.getMessage()
            );
        }

        // Step 2: Encrypt the URI
        String encryptedUri = encryptionService.encrypt(uri);

        // Step 3: Create connection entity
        Connection connection = new Connection(
                name,
                encryptedUri,
                description
        );

        // Step 4: Save connection
        return connectionRepository.save(connection);
    }
}