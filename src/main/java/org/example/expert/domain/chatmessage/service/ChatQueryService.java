package org.example.expert.domain.chatmessage.service;

import java.util.List;

import org.example.expert.domain.chatmessage.dto.ChatMessageResponse;
import org.example.expert.domain.chatmessage.repository.ChatMessageRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatQueryService {
	private final ChatMessageRepository repository;

	// 과거 데이터를 다 가져오지 않기 위해서 size를 인자로 받음
	public List<ChatMessageResponse> getRecentMessage(int size) {
		Pageable pageable = PageRequest.of(0, size);

		return repository.findRecentMessages(pageable)
			.stream()
			.map(ChatMessageResponse::new)
			.toList();
	}

	public List<ChatMessageResponse> getMessagesBefore(Long lastMessageId, int size) {
		Pageable pageable = PageRequest.of(0, size);

		return repository.findMessagesBefore(lastMessageId, pageable)
			.stream()
			.map(ChatMessageResponse::new)
			.toList();
	}

	public List<ChatMessageResponse> getRecentMessage(Long roomId, int size) {
		Pageable pageable = PageRequest.of(0, size);
		return repository.findRecentByRoom(roomId, pageable)
			.stream()
			.map(ChatMessageResponse::new)
			.toList();
	}
}
