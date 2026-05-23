package com.akayxn.guff.dto;

import com.akayxn.guff.enums.MessageType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SendMessageRequestDto {


    private String chatId;

    private String content;

    private MessageType type;

}
