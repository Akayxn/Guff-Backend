package com.akayxn.guff.service;

import com.akayxn.guff.dto.SendMessageRequestDto;
import com.akayxn.guff.enums.MessageStatus;
import com.akayxn.guff.exception.ResourceNotFoundException;
import com.akayxn.guff.model.Message;
import com.akayxn.guff.model.MessageReadStatus;
import com.akayxn.guff.model.User;
import com.akayxn.guff.repository.ChatRepository;
import com.akayxn.guff.repository.ChatUserListRepository;
import com.akayxn.guff.repository.MessageReadStatusRepository;
import com.akayxn.guff.repository.MessageRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final ChatRepository chatRepository;
    private final ChatUserListRepository chatUserListRepository;
    private final MessageReadStatusRepository messageReadStatusRepository;

    @Transactional
    public Message sendMessage(SendMessageRequestDto messageDto){
//       we are getting the current user who is sending the message so we grab the user from the securityContext
        var currentUser = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        var searchedChat = chatRepository.findById(messageDto.getChatId())
                .orElseThrow(()-> new ResourceNotFoundException("Chat with that id not found!"));

//        converting the dto into an actual chat message to save into the repository
        Message message = new Message();
        message.setChat(searchedChat);
        message.setMessageType(messageDto.getType());
        message.setContent(messageDto.getContent());
        message.setSender((User) currentUser);

        var savedMessage =messageRepository.save(message);
        List<MessageReadStatus> readStatus = chatUserListRepository.findByChat(searchedChat)
                .stream()
                .map(member ->{
                    MessageReadStatus status = new MessageReadStatus();
                    status.setUser(member.getUser());
                    status.setMessage(savedMessage);
                    status.setMessageStatus(MessageStatus.SENT);
                    return status;
                })
                .toList();

        messageReadStatusRepository.saveAll(readStatus);

        return savedMessage;

    }
}
