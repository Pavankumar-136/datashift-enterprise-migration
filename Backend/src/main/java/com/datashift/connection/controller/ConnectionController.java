package com.datashift.connection.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.datashift.connection.dto.ConnectionRequest;
import com.datashift.connection.dto.ConnectionResponse;
import com.datashift.connection.dto.ConnectionUpdateRequest;
import com.datashift.connection.domain.Connection;
import com.datashift.connection.service.ConnectionService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/connections")
public class ConnectionController {

        private final ConnectionService connectionService;

        public ConnectionController(ConnectionService connectionService) {
                this.connectionService = connectionService;
        }

        // Creates a new connection
        @PostMapping
        public ResponseEntity<ConnectionResponse> createConnection(
                        @Valid @RequestBody ConnectionRequest request) {

                Connection savedConnection = connectionService.saveConnection(
                                request.getName(),
                                request.getUri(),
                                request.getDescription());

                ConnectionResponse response = new ConnectionResponse(
                                savedConnection.getId(),
                                savedConnection.getName(),
                                savedConnection.getDescription(),
                                savedConnection.getCreatedAt());

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(response);
        }

        // Retrieves all saved connections
        @GetMapping
        public ResponseEntity<List<ConnectionResponse>> getAllConnections() {
                List<Connection> connections = connectionService.getAllConnections();

                List<ConnectionResponse> responses = connections.stream()
                                .map(connection -> new ConnectionResponse(
                                                connection.getId(),
                                                connection.getName(),
                                                connection.getDescription(),
                                                connection.getCreatedAt()))
                                .collect(Collectors.toList());

                return ResponseEntity.ok(responses);
        }

        // Retrieves a connection by its ID
    @GetMapping("/{id}")
    public ResponseEntity<ConnectionResponse> getConnectionById(
        @PathVariable String id){

                return connectionService.getConnectionById(id)
                .map(connection -> {
                        ConnectionResponse response = new ConnectionResponse(
                                connection.getId(),
                                connection.getName(),
                                connection.getDescription(),
                                connection.getCreatedAt()
                        );
                        return ResponseEntity.ok(response);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Deletes a connection by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConnection(
        @PathVariable String id
    ){
        boolean deleted = connectionService.deleteConnection(id);

        if(!deleted) {
                return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // Updates a connection by its ID
    @PatchMapping("/{id}")
    public ResponseEntity<ConnectionResponse> updateConnection(
        @PathVariable String id,
        @Valid @RequestBody ConnectionUpdateRequest request) {
                return connectionService.updateConnection(id, request)
                .map(connection -> {
                        ConnectionResponse response = new ConnectionResponse(
                                connection.getId(),
                                connection.getName(),
                                connection.getDescription(),
                                connection.getCreatedAt()
                        );
                        return ResponseEntity.ok(response);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}