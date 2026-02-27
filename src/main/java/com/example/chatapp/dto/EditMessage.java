package com.example.chatapp.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class EditMessage {
    private UUID messageID;
    private UUID userID;
    private String newMessage;
}
