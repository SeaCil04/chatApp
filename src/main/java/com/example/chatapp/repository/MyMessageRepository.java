package com.example.chatapp.repository;

import com.example.chatapp.model.MessageModel;
import com.example.chatapp.model.UserModel;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class MyMessageRepository implements MessageRepository {
    private final List<MessageModel> messages = new ArrayList<>();
    private final UserRepository userRepository;

    @Override
    public List<MessageModel> getMessages() {
        return messages;
    }

    @Override
    public boolean sendMessage(UUID userId, String message) {
        UserModel userModel = userRepository.getUserByID(userId);
        if(userRepository.getUserByID(userId) == null){return false;}
        MessageModel messageModel = new MessageModel(UUID.randomUUID(), userModel, message,false);
        messages.add(messageModel);
        return true;
    }

    @Override
    public boolean deleteMessage(UUID userId, UUID messageID) {
        UserModel userModel = userRepository.getUserByID(userId);
        if(userModel == null){return false;}
        MessageModel messageModel = getMessage(messageID);
        if(messageModel == null){return false;}
        messageModel.setDeleted(true);
        //messages.remove(messageModel);
        return true;
    }

    @Override
    public MessageModel getMessage(UUID messageID) {
        for(MessageModel messageModel : messages){
            if(messageModel.getMessageID().equals(messageID)){
                return messageModel;
            }
        }
        return null;
    }

    @Override
    public List<MessageModel> searchMessages(String filter) {
        List<MessageModel> result = new ArrayList<>();
        for (MessageModel messageModel : messages) {
            if(messageModel.getMessage().contains(filter) && !messageModel.isDeleted()){
                result.add(messageModel);
            }
        }
        return result;
    }

    @Override
    public boolean editMessage(UUID userID,UUID messageID,String newMessage){
        MessageModel messageModel = getMessage(messageID);
        if(messageModel == null){return false;}

        if(!messageModel.getUser().getUserID().equals(userID)){return false;}

        messageModel.setMessage(newMessage);
        return true;
    }
}
