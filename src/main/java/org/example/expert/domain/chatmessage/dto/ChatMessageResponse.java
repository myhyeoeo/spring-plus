package org.example.expert.domain.chatmessage.dto;

import org.example.expert.domain.chatmessage.entity.ChatMessage;
import org.example.expert.domain.common.entity.Timestamped;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatMessageResponse extends Timestamped {
	private Long messageId;
	private String content;
	private Long senderId;
	private String senderName;

	public ChatMessageResponse(ChatMessage message) {
		this.messageId = message.getId();
		this.content = message.getContent();
		this.senderId = message.getSender().getId();
		this.senderName = message.getSender().getNickname();
	}
}
