package org.example.expert.domain.chatmessage.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ChatMessageDto {
	private Long senderId;
	private Long chatroomId;
	private String content;
}
