package com.example.chatapp.repository;

import com.example.chatapp.model.UserModel;

import java.util.UUID;

public interface UserRepository {
    UUID addUser(String user);
    UserModel getUserByID(UUID id);

}
