package com.datashift.connection.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.Valid;
import com.datashift.connection.dto.ConnectionRequest;
import com.datashift.connection.service.ConnectionService;

@RestController
@RequestMapping("/api/connections")
public class ConnectionController {

    private final ConnectionService connectionService;

    public ConnectionController(ConnectionService connectionService) {
        this.connectionService = connectionService;
    }

    @PostMapping
    public ResponseEntity<String> createConnection(@Valid @RequestBody ConnectionRequest request) {
        String message = connectionService.createConnection(request.getName());

        return ResponseEntity.status(201).body(message);
    }
}
