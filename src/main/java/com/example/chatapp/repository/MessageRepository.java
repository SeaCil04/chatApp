package com.example.chatapp.repository;


import com.example.chatapp.model.MessageModel;

import java.util.List;
import java.util.UUID;

public interface MessageRepository {
    List<MessageModel> getMessages();
    boolean sendMessage(UUID userId, String message);
    boolean deleteMessage(UUID userId,UUID messageID);
    List<MessageModel> searchMessages(String filter);
    MessageModel getMessage(UUID messageId);
    boolean editMessage(UUID userID, UUID messageID, String newMessage);
}
