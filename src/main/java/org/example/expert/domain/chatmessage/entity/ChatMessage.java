package org.example.expert.domain.chatmessage.entity;

import org.example.expert.domain.chatroom.entity.Chatroom;
import org.example.expert.domain.common.entity.Timestamped;
import org.example.expert.domain.user.entity.User;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "chat_message")
public class ChatMessage extends Timestamped {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	private User sender;

	@ManyToOne(fetch = FetchType.LAZY)
	private Chatroom chatroom;

	private String content;

	public ChatMessage(User sender, Chatroom chatroom, String content) {
		this.sender = sender;
		this.chatroom = chatroom;
		this.content = content;
	}
}
