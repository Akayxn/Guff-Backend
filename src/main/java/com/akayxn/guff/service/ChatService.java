package com.akayxn.guff.service;

import com.akayxn.guff.dto.CreateChatRequestDto;
import com.akayxn.guff.enums.Role;
import com.akayxn.guff.exception.ResourceAlreadyExistsException;
import com.akayxn.guff.exception.ResourceNotFoundException;
import com.akayxn.guff.exception.UnauthorizedException;
import com.akayxn.guff.model.Chat;
import com.akayxn.guff.model.ChatUserList;
import com.akayxn.guff.model.User;
import com.akayxn.guff.repository.ChatRepository;
import com.akayxn.guff.repository.ChatUserListRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ChatService {

    public final ChatRepository chatRepository;
    public final ChatUserListRepository chatUserListRepository;


//    we are using transactional here, as we are handling with two databases here and have to be careful when doing so.
    @Transactional
    public Chat createChat(CreateChatRequestDto request){

        if(chatRepository.existsByName(request.getName())){
            throw new ResourceAlreadyExistsException("Chat with that name already exists!");
        }

//        we are getting the currentUser  from the SecurityContextHolder
        var currentUser =(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Chat chat = new Chat();
        ChatUserList chatUserList = new ChatUserList();
        chat.setName(request.getName());
        chat.setType(request.getType());
        chat.setCreatedBy(currentUser);

        var savedChat = chatRepository.save(chat);

        chatUserList.setChat(savedChat);
        chatUserList.setUser(currentUser);
        chatUserList.setRole(Role.ADMIN);

        chatUserListRepository.save(chatUserList);

        return savedChat;
    }

    public void removeChat(String roomId){
        var searchedChat = chatRepository.findById(roomId)
                .orElseThrow(()->  new ResourceNotFoundException("Room with that id doesn't exists!") );

        var currentUser =(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(!searchedChat.getCreatedBy().equals(currentUser)){
            throw new UnauthorizedException("You aren't Authorized to delete the chat!");
        }

        chatRepository.delete(searchedChat);
    }

    @Transactional
    public Chat joinChat(String roomId){
        var searchedChat = chatRepository.findById(roomId)
                .orElseThrow(()->  new ResourceNotFoundException("Room with that id doesn't exists!") );

        var currentUser =(User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

//        creating a new ChatUserList object to map the items we got to create a proper object.
        ChatUserList chatUserList = new ChatUserList();
        chatUserList.setChat(searchedChat);
        chatUserList.setUser(currentUser);
        chatUserList.setRole(Role.MEMBER);

        chatUserListRepository.save(chatUserList);
        return chatRepository.save(searchedChat);


    }

}
