package com.datashift.connection.service;
import org.springframework.stereotype.Service;

@Service
public class ConnectionService {
    
    public String createConnection(String name){
        return "Connection created successfully!" + name;
    }
}
