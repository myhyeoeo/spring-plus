package org.example.expert.domain.log.entity;

import org.example.expert.domain.common.entity.Timestamped;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "log")
public class Log extends Timestamped {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long requesterId; // 매니저 등록을 요청한 유저의 Id
	private Long managerUserId; // 승격 시키고 싶은 유저의 Id
	private String status;

	public Log(Long requesterId, Long managerUserId, String status) {
		this.requesterId = requesterId;
		this.managerUserId = managerUserId;
		this.status = status;
	}
}
