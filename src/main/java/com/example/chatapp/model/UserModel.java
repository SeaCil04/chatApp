package com.example.chatapp.model;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;



@AllArgsConstructor
@Getter
@Setter

public class UserModel {
    UUID userID;
    String username;
}
