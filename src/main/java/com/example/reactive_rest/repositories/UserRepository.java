package com.example.reactive_rest.repositories;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

import com.example.reactive_rest.entities.User;

import reactor.core.publisher.Mono;

public interface UserRepository extends R2dbcRepository<User, Long> {
    Mono<User> findByEmail(String email);
}