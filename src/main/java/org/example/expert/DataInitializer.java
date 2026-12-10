package org.example.expert;

import org.example.expert.config.PasswordEncoder;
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
	private final PasswordEncoder passwordEncoder;

	@Override
	public void run(String... args) {
		if (todoRepository.count() > 0) {
			return;
		}
		String encodedPassword = passwordEncoder.encode("pw");
		User user = userRepository.save(new User("test@example.com", encodedPassword, UserRole.ADMIN,"테스트계정"));

		todoRepository.save(new Todo("할일 1", "내용 1", "Sunny", user));
		todoRepository.save(new Todo("할일 2", "내용 2", "Rainy", user));
		todoRepository.save(new Todo("할일 3", "내용 3", "Sunny", user));
	}
}