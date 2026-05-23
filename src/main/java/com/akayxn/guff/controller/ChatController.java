package com.akayxn.guff.controller;

import com.akayxn.guff.dto.ApiResponse;
import com.akayxn.guff.dto.CreateChatRequestDto;
import com.akayxn.guff.model.Chat;
import com.akayxn.guff.model.Message;
import com.akayxn.guff.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/chat")
public class ChatController {

    private final ChatService chatService;


    @PostMapping
    public ResponseEntity<Chat> createChat(@RequestBody  CreateChatRequestDto request){
        return new ResponseEntity<>(chatService.createChat(request), HttpStatus.CREATED);
    }


   @DeleteMapping("/{chatId}")
   public ResponseEntity<ApiResponse> removeChat(@PathVariable String chatId){
        chatService.removeChat(chatId);
       return new ResponseEntity<>(new ApiResponse("Chat with the Id "+ chatId + " deleted successfull!",true),HttpStatus.OK);
   }

   @PostMapping("/join/{chatId}")
    public ResponseEntity<Chat>  joinChat(@PathVariable String chatId){
        return ResponseEntity.ok(chatService.joinChat(chatId));
   }

   @GetMapping
   public ResponseEntity<List<Chat>> getAllChats(){
        return ResponseEntity.ok(chatService.getChats());
   }

   @GetMapping("/{chatId}/messages")
    public ResponseEntity<Page<Message>> getMessagesByChatId(@PathVariable String chatId, Pageable pageable){
        return ResponseEntity.ok(chatService.loadMessageByChatId(chatId,pageable));
   }


}
