package com.example.chatapp.controller;

import com.example.chatapp.dto.CreateMessage;
import com.example.chatapp.dto.EditMessage;
import com.example.chatapp.model.MessageModel;
import com.example.chatapp.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/message")
@RequiredArgsConstructor
public class MessageController {
    private final MessageRepository messageRepository;

    @GetMapping
    public List<MessageModel> getMessages(){
        return messageRepository.getMessages();
    }

    @PostMapping("/send")
    public boolean sendMessage(@RequestBody CreateMessage message){
        return messageRepository.sendMessage(message.getUserID(),message.getMessage());
    }
    @DeleteMapping("/{userID}/{messageID}")
    public boolean deleteMessage(@PathVariable UUID userID, @PathVariable UUID messageID){
            return messageRepository.deleteMessage(userID,messageID);
    }
    @GetMapping("/search")
    public List<MessageModel> searchMessages(@RequestParam String filter) {
        return messageRepository.searchMessages(filter);
    }
    @PutMapping("/edit")
    public boolean editMessage(@RequestBody EditMessage req){
        return messageRepository.editMessage(req.getUserID(),req.getMessageID(),req.getNewMessage());
    }
}
