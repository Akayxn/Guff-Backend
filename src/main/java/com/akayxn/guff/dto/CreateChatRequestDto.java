package com.akayxn.guff.dto;

import com.akayxn.guff.enums.ChatType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateChatRequestDto {

    private String name;

    private ChatType type;

}
