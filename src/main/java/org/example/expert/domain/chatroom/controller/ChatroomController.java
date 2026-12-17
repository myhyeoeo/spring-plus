package org.example.expert.domain.chatroom.controller;

import org.example.expert.domain.chatroom.entity.Chatroom;
import org.example.expert.domain.chatroom.repository.ChatroomRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chat/rooms")
@RequiredArgsConstructor
public class ChatroomController {

	private final ChatroomRepository chatroomRepository;

	@PostMapping
	public Chatroom create(@RequestParam String name){
		Chatroom room = new Chatroom(name);
		return chatroomRepository.save(room);
	}

}
