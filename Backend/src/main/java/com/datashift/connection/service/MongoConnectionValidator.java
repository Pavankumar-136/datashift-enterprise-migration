package com.datashift.connection.service;

import java.util.concurrent.TimeUnit;

import org.bson.Document;
import org.springframework.stereotype.Service;

import com.datashift.connection.dto.ConnectionValidationResult;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

@Service
public class MongoConnectionValidator {

    public ConnectionValidationResult validateConnection(String uri) {

        try {

            ConnectionString connectionString =
                    new ConnectionString(uri);

            MongoClientSettings settings =
                    MongoClientSettings.builder()
                            .applyConnectionString(connectionString)
                            .applyToSocketSettings(builder ->
                                    builder.connectTimeout(5, TimeUnit.SECONDS)
                            )
                            .applyToClusterSettings(builder ->
                                    builder.serverSelectionTimeout(
                                            5, TimeUnit.SECONDS
                                    )
                            )
                            .build();

            try (MongoClient mongoClient = MongoClients.create(settings)) {

                Document result = mongoClient
                        .getDatabase("admin")
                        .runCommand(new Document("ping", 1));

                boolean valid = result.get("ok") instanceof Number
                        && ((Number) result.get("ok")).doubleValue() == 1.0;

                if (valid) {
                    return new ConnectionValidationResult(
                            true,
                            "MongoDB connection successful"
                    );
                }

                return new ConnectionValidationResult(
                        false,
                        "MongoDB ping unsuccessful"
                );
            }

        } catch (Exception exception) {

            return new ConnectionValidationResult(
                    false,
                    "Unable to connect to MongoDB. Check the URI, credentials, and network access."
            );
        }
    }
}