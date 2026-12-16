package org.example.expert.domain.todo.repository;

import static org.example.expert.domain.comment.entity.QComment.*;
import static org.example.expert.domain.manager.entity.QManager.*;
import static org.example.expert.domain.todo.entity.QTodo.*;
import static org.example.expert.domain.user.entity.QUser.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.example.expert.domain.todo.dto.response.TodoSearchResponse;
import org.example.expert.domain.todo.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class TodoCustomRepositoryImpl implements TodoCustomRepository {

	private final JPAQueryFactory queryFactory;

	@Override
	public Optional<Todo> findByIdFetchUser(Long todoId) {
		Todo result = queryFactory
			.selectFrom(todo)
			.leftJoin(todo.user, user).fetchJoin()
			.where(todoIdEq(todoId))
			.fetchOne();
		return Optional.ofNullable(result);
	}

	/*
	- 제목은 부분적으로 일치해도 검색이 가능해요.
	- 일정의 생성일 범위로 검색할 수 있어요.
    - 일정을 생성일 최신순으로 정렬해주세요.
	- 담당자의 닉네임으로도 검색이 가능해요.
    - 닉네임은 부분적으로 일치해도 검색이 가능해요.
	 */
	@Override
	public Page<TodoSearchResponse> findBySummary(String title, LocalDateTime startDate, LocalDateTime endDate,
		String nickname, Pageable pageable) {
		List<TodoSearchResponse> content = queryFactory
			.select(Projections.constructor(
				TodoSearchResponse.class,
				todo.title,
				JPAExpressions.select(manager.count())
					.from(manager)
					.where(manager.todo.eq(todo)),
				JPAExpressions.select(comment.count())
					.from(comment)
					.where(comment.todo.eq(todo))
			))
			.from(todo)
			.where(
				titleContains(title),
				createdAtBetween(startDate, endDate),
				managerNicknameContains(nickname)
			)
			.orderBy(todo.createdAt.desc())
			.offset(pageable.getOffset())
			.limit(pageable.getPageSize())
			.fetch();

		Long total = queryFactory
			.select(todo.count())
			.from(todo)
			.where(
				titleContains(title),
				createdAtBetween(startDate, endDate),
				managerNicknameContains(nickname)
			)
			.fetchOne();

		return new PageImpl<>(content, pageable, total != null ? total : 0L);
	}

	private BooleanExpression todoIdEq(Long todoId) {
		return todoId != null ? todo.id.eq(todoId) : null;
	}

	// 제목 부분적 일치
	private BooleanExpression titleContains(String title) {
		return (title != null && !title.isBlank()) ? todo.title.contains(title) : null;
	}

	// 생성일 범위
	private BooleanExpression createdAtBetween(LocalDateTime startDate, LocalDateTime endDate) {
		if (startDate != null && endDate != null) {
			return todo.createdAt.between(startDate, endDate);
		}
		if (startDate != null) {
			return todo.createdAt.goe(startDate);
		}
		if (endDate != null) {
			return todo.createdAt.loe(endDate);
		}
		return null;
	}

	// 닉네임 부분적 일치
	private BooleanExpression managerNicknameContains(String nickname) {
		if (nickname == null || nickname.isBlank()) {
			return null;
		}
		return JPAExpressions.selectOne()
			.from(manager)
			.join(manager.user, user)
			.where(
				manager.todo.eq(todo),
				user.nickname.contains(nickname)
			)
			.exists();
	}
}
