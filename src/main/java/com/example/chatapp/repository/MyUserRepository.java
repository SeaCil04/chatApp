package com.example.chatapp.repository;

import com.example.chatapp.model.UserModel;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MyUserRepository implements UserRepository {
    private final Map<UUID,UserModel> users = new HashMap<>();

    @Override
    public UUID addUser(String user) {
        UserModel userModels = new UserModel(UUID.randomUUID(),user);
        users.put(userModels.getUserID(),userModels);
        return userModels.getUserID();
    }

    @Override
    public UserModel getUserByID(UUID id) {
        return users.get(id);
    }
}
