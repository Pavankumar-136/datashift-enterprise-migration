package com.datashift.connection.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.datashift.connection.dto.ConnectionRequest;
import com.datashift.connection.dto.ConnectionResponse;
import com.datashift.connection.domain.Connection;
import com.datashift.connection.service.ConnectionService;

@RestController
@RequestMapping("/api/connections")
public class ConnectionController {

    private final ConnectionService connectionService;

    public ConnectionController(ConnectionService connectionService) {
        this.connectionService = connectionService;
    }

    @PostMapping
    public ResponseEntity<ConnectionResponse> createConnection(
            @Valid @RequestBody ConnectionRequest request){

        Connection savedConnection = connectionService.saveConnection(
                request.getName(),
                request.getUri(),
                request.getDescription()
        );

        ConnectionResponse response = new ConnectionResponse(
                savedConnection.getId(),
                savedConnection.getName(),
                savedConnection.getDescription(),
                savedConnection.getCreatedAt()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}