package com.datashift.connection.repository;


import com.datashift.connection.domain.Connection;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConnectionRepository extends MongoRepository<Connection, String> {
}
