package org.example.expert.domain.todo.repository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.example.expert.domain.todo.dto.response.TodoSearchResponse;
import org.example.expert.domain.todo.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TodoCustomRepository {
	Optional<Todo> findByIdFetchUser(Long todoId);

	/*
	- 검색 키워드로 일정의 제목을 검색할 수 있어요.
    - 제목은 부분적으로 일치해도 검색이 가능해요.
	- 일정의 생성일 범위로 검색할 수 있어요.
    - 일정을 생성일 최신순으로 정렬해주세요.
	- 담당자의 닉네임으로도 검색이 가능해요.
    - 닉네임은 부분적으로 일치해도 검색이 가능해요.
	검색 결과는 페이징 처리되어 반환되도록 합니다.
	 */
	Page<TodoSearchResponse> findBySummary(String title, LocalDateTime startDate, LocalDateTime endDate, String nickname,
		Pageable pageable);
}
