package com.demo;

import com.demo.model.UserEntity;
import com.demo.model.UserRoles;
import com.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import static com.demo.model.UserRoles.*;

@SpringBootApplication
@RequiredArgsConstructor
public class SpringSecuritySessionDemoApplication implements CommandLineRunner {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(SpringSecuritySessionDemoApplication.class, args);
	}


	@Override
	public void run(String... args) {
		UserEntity admin = UserEntity.builder()
				.username("admin")
				.password(passwordEncoder.encode("admin"))
				.userRole(ADMIN)
				.build();
		userRepository.save(admin);

	}
}
