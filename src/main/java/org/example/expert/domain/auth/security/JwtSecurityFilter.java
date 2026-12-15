package org.example.expert.domain.auth.security; // 실제 필터 패키지 위치에 맞게 조정

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.example.expert.config.JwtUtil;
import org.example.expert.domain.common.dto.AuthUser;
import org.example.expert.domain.user.enums.UserRole;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class JwtSecurityFilter extends OncePerRequestFilter {

	private static final String AUTHORIZATION_HEADER = "Authorization";
	private final JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(
		HttpServletRequest request,
		HttpServletResponse response,
		FilterChain filterChain
	) throws ServletException, IOException {
		String bearerToken = request.getHeader(AUTHORIZATION_HEADER);

		if (!StringUtils.hasText(bearerToken)) {
			filterChain.doFilter(request, response);
			return;
		}

		try {
			String token = jwtUtil.substringToken(bearerToken);
			Claims claims = jwtUtil.extractClaims(token);

			Long userId = Long.parseLong(claims.getSubject());
			String email = claims.get("email", String.class);
			String nickname = claims.get("nickname", String.class);
			UserRole userRole = UserRole.of(claims.get("userRole", String.class));

			AuthUser authUser = new AuthUser(userId, email, userRole, nickname);

			List<SimpleGrantedAuthority> authorities =
				List.of(new SimpleGrantedAuthority("ROLE_" + userRole.name()));

			UsernamePasswordAuthenticationToken authenticationToken =
				new UsernamePasswordAuthenticationToken(authUser, null, authorities);

			SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			filterChain.doFilter(request, response);

		} catch (ExpiredJwtException e) {
			log.warn("만료된 JWT 토큰입니다.", e);
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "만료된 JWT 토큰입니다.");
		} catch (SecurityException | MalformedJwtException | SignatureException e) {
			log.warn("잘못된 JWT 서명입니다.", e);
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "잘못된 JWT 서명입니다.");
		} catch (UnsupportedJwtException e) {
			log.warn("지원되지 않는 JWT 토큰입니다.", e);
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "지원되지 않는 JWT 토큰입니다.");
		} catch (Exception e) {
			log.error("JWT 인증 처리 중 오류가 발생했습니다.", e);
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "인증 처리 중 오류가 발생했습니다.");
		}
	}
}