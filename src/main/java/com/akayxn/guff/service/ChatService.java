package com.akayxn.guff.service;

import com.akayxn.guff.exception.ResourceAlreadyExistsException;
import com.akayxn.guff.exception.ResourceNotFoundException;
import com.akayxn.guff.model.Chat;
import com.akayxn.guff.repository.ChatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatRepository chatRepository;


    private Chat createChat(Chat chat){

        if(chatRepository.exists(chat.getName())){
            throw new ResourceAlreadyExistsException("Chat with that name already exists!");
        }

    }

}
