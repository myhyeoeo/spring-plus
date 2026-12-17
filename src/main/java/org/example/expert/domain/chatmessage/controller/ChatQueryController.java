package org.example.expert.domain.chatmessage.controller;

import java.util.List;

import org.example.expert.domain.chatmessage.dto.ChatMessageResponse;
import org.example.expert.domain.chatmessage.service.ChatQueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/chat)")
public class ChatQueryController {
	private final ChatQueryService chatQueryService;

	@GetMapping("/messages")
	public List<ChatMessageResponse> getMessage(@RequestParam(defaultValue = "50") int size) {
		return chatQueryService.getRecentMessage(size);
	}

	@GetMapping("/messages/before/{id}")
	public List<ChatMessageResponse> getMessagesBefore(
		@PathVariable Long id,
		@RequestParam(defaultValue = "50") int size) {
		return chatQueryService.getMessagesBefore(id, size);
	}

	@GetMapping("/rooms/{roomId}/messages")
	public List<ChatMessageResponse> getMessage(@PathVariable Long roomId,
		@RequestParam(defaultValue = "50") int size) {
		return chatQueryService.getRecentMessage(roomId, size);
	}
}
