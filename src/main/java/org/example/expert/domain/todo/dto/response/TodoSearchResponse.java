package org.example.expert.domain.todo.dto.response;

import lombok.Getter;

/*
- 다음의 내용을 포함해서 검색 결과를 반환해주세요.
    - 일정에 대한 모든 정보가 아닌, 제목만 넣어주세요.
    - 해당 일정의 담당자 수를 넣어주세요.
    - 해당 일정의 총 댓글 개수를 넣어주세요.
 */
@Getter
public class TodoSearchResponse {

	private final String title;
	private final Long managerCount;
	private final Long commentCount;

	public TodoSearchResponse(String title, Long managerCount, Long commentCount) {
		this.title = title;
		this.managerCount = managerCount;
		this.commentCount = commentCount;
	}

}
