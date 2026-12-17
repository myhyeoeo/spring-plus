package org.example.expert.domain.chatmessage.controller;

import org.example.expert.domain.chatmessage.dto.ChatMessageDto;
import org.example.expert.domain.chatmessage.entity.ChatMessage;
import org.example.expert.domain.chatmessage.repository.ChatMessageRepository;
import org.example.expert.domain.chatroom.entity.Chatroom;
import org.example.expert.domain.chatroom.repository.ChatroomRepository;
import org.example.expert.domain.user.entity.User;
import org.example.expert.domain.user.repository.UserRepository;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatController {

	private final ChatMessageRepository chatMessageRepository;
	private final UserRepository userRepository;
	private final SimpMessagingTemplate messagingTemplate;
	private final ChatroomRepository chatroomRepository;

	@MessageMapping("/chat.send")
	public void send(ChatMessageDto dto) {

		User sender = userRepository
			.findById(dto.getSenderId()).orElseThrow(
				() -> new IllegalStateException("사용자를 찾을 수 없습니다")
			);

		Chatroom chatroom = chatroomRepository.findById(dto.getChatroomId()).orElseThrow(
			() -> new IllegalStateException("채팅방을 찾을 수 없습니다.")
		);
		ChatMessage message = new ChatMessage(sender, chatroom, dto.getContent());
		// 받은 메세지를 저장한다
		chatMessageRepository.save(message);
		// /sub/chat 채팅방에 dto를 전달해준다
		messagingTemplate.convertAndSend("/sub/chat", dto);
	}

}
