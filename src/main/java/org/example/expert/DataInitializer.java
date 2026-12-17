package org.example.expert;

import java.util.List;

import org.example.expert.config.PasswordEncoder;
import org.example.expert.domain.chatroom.entity.Chatroom;
import org.example.expert.domain.chatroom.repository.ChatroomRepository;
import org.example.expert.domain.comment.entity.Comment;
import org.example.expert.domain.comment.repository.CommentRepository;
import org.example.expert.domain.manager.entity.Manager;
import org.example.expert.domain.manager.repository.ManagerRepository;
import org.example.expert.domain.todo.entity.Todo;
import org.example.expert.domain.todo.repository.TodoRepository;
import org.example.expert.domain.user.entity.User;
import org.example.expert.domain.user.enums.UserRole;
import org.example.expert.domain.user.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

	private final UserRepository userRepository;
	private final TodoRepository todoRepository;
	private final CommentRepository commentRepository;
	private final ManagerRepository managerRepository;
	private final ChatroomRepository chatroomRepository;
	private final PasswordEncoder passwordEncoder;

	@Override
	public void run(String... args) {
		if (chatroomRepository.count() == 0) {
			chatroomRepository.save(new Chatroom("전체 채팅방"));
		}

		if (todoRepository.count() > 0) {
			return;
		}

		String encodedPassword = passwordEncoder.encode("pw");

		User admin = userRepository.save(new User("test@example.com", encodedPassword, UserRole.ADMIN, "관리자계정"));
		User user1 = userRepository.save(new User("user1@example.com", encodedPassword, UserRole.USER, "유저1"));
		User user2 = userRepository.save(new User("user2@example.com", encodedPassword, UserRole.USER, "유저2"));
		User user3 = userRepository.save(new User("user3@example.com", encodedPassword, UserRole.USER, "유저3"));

		Todo todo1 = todoRepository.save(new Todo("할일 1", "내용 1", "Sunny", admin));
		Todo todo2 = todoRepository.save(new Todo("할일 2", "내용 2", "Rainy", user1));
		Todo todo3 = todoRepository.save(new Todo("할일 3", "내용 3", "Sunny", user2));
		Todo todo4 = todoRepository.save(new Todo("할일 4", "내용 4", "Cloudy", user3));
		Todo todo5 = todoRepository.save(new Todo("할일 5", "내용 5", "Sunny", admin));
		Todo todo6 = todoRepository.save(new Todo("할일 6", "내용 6", "Rainy", user1));
		Todo todo7 = todoRepository.save(new Todo("할일 7", "내용 7", "Snowy", user2));
		Todo todo8 = todoRepository.save(new Todo("할일 8", "내용 8", "Cloudy", user3));
		Todo todo9 = todoRepository.save(new Todo("할일 9", "내용 9", "Sunny", user1));
		Todo todo10 = todoRepository.save(new Todo("할일 10", "내용 10", "Rainy", user2));

		List<Comment> comments = List.of(
			new Comment("댓글 1 - todo1", admin, todo1),
			new Comment("댓글 2 - todo1", user1, todo1),
			new Comment("댓글 3 - todo1", user2, todo1),
			new Comment("댓글 4 - todo1", user3, todo1),
			new Comment("댓글 5 - todo2", admin, todo2),
			new Comment("댓글 6 - todo2", user2, todo2),
			new Comment("댓글 7 - todo3", user1, todo3),
			new Comment("댓글 8 - todo4", user3, todo4),
			new Comment("댓글 9 - todo5", admin, todo5),
			new Comment("댓글 10 - todo6", user1, todo6)
		);

		List<Manager> managers = List.of(
			new Manager(user1, todo1),
			new Manager(user2, todo1),
			new Manager(user2, todo2),
			new Manager(user3, todo3),
			new Manager(admin, todo4)
		);

		commentRepository.saveAll(comments);
		managerRepository.saveAll(managers);
	}
}