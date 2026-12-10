package org.example.expert.domain.common.dto;

import lombok.Getter;

import org.example.expert.domain.user.enums.UserRole;

@Getter
public class AuthUser {
    // nickname 필드 추가 생성자 파라미터 추가
	private final Long id;
	private final String email;
	private final UserRole userRole;
	private final String nickname;

	public AuthUser(Long id, String email, UserRole userRole, String nickname) {
		this.id = id;
		this.email = email;
		this.userRole = userRole;
		this.nickname = nickname;
	}
}
