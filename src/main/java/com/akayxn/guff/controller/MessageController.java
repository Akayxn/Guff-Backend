package com.akayxn.guff.controller;

import com.akayxn.guff.dto.EditMessageRequestDto;
import com.akayxn.guff.dto.SendMessageRequestDto;
import com.akayxn.guff.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class MessageController {


    private final MessageService messageService;
    private final SimpMessagingTemplate simpMessagingTemplate;

     @MessageMapping("/chat/{chatId}")
     public void sendMessage(@Payload SendMessageRequestDto requestDto){
         var message = messageService.sendMessage(requestDto);
         simpMessagingTemplate.convertAndSend("/topic/chat/"+requestDto.getChatId(),message);
     }

     @MessageMapping("/chat/{chatId}/message/edit/{messageId}")
    public void editMessage(@Payload EditMessageRequestDto requestDto,
                            @DestinationVariable String chatId,
                            @DestinationVariable String messageId){
         var editedMessage = messageService.editMessage(messageId,requestDto);
         simpMessagingTemplate.convertAndSend("/topic/chat/"+chatId,editedMessage);
     }

    @MessageMapping("/chat/{chatId}/message/delete/{messageId}")
    public void deleteMessage(@DestinationVariable String chatId,
                              @DestinationVariable String messageId){
         messageService.deleteMessage(messageId);
        simpMessagingTemplate.convertAndSend("/topic/chat/"+chatId,messageId);
    }

}
