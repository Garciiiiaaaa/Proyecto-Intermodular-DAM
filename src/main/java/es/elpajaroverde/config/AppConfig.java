package es.elpajaroverde.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import es.elpajaroverde.security.JwtAuthenticationFilter;
import jakarta.servlet.http.Cookie;

@Configuration
@EnableWebSecurity
@EnableScheduling
public class AppConfig {

	private final JwtAuthenticationFilter jwtFilter;

	public AppConfig(JwtAuthenticationFilter jwtFilter) {
		this.jwtFilter = jwtFilter;

	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.requestMatchers("/auth/**").permitAll()
				.requestMatchers("/css/**", "/js/**", "/images/**").permitAll().requestMatchers("/webhook/stripe")
				.permitAll().requestMatchers("/private/**").authenticated().anyRequest().permitAll())
				.exceptionHandling(ex -> ex.authenticationEntryPoint((req, res, e) -> res.sendRedirect("/auth/login")));

		http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		http.logout(logout -> logout.logoutUrl("/auth/logout").addLogoutHandler((request, response, auth) -> {
			Cookie cookie = new Cookie("jwt", null);
			cookie.setHttpOnly(true);
			cookie.setPath("/");
			cookie.setMaxAge(0);
			response.addCookie(cookie);
		}).logoutSuccessUrl("/").invalidateHttpSession(true).clearAuthentication(true));

		return http.build();
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}

}
