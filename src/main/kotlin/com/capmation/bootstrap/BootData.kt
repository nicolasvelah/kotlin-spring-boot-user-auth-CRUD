package com.capmation.bootstrap

import com.capmation.domain.user.User
import com.capmation.repository.user.UserRepo
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.crypto.password.PasswordEncoder

@Configuration
class BootData {
  @Bean
  fun seed(repo: UserRepo, enc: PasswordEncoder) = CommandLineRunner {
    if (!repo.existsByUsername("nico")) {
      repo.save(User(username = "nico", passwordHash = enc.encode("123456"), roles = mutableSetOf("ROLE_USER")))
    }
    if (!repo.existsByUsername("admin")) {
      repo.save(User(username = "admin", passwordHash = enc.encode("admin123"), roles = mutableSetOf("ROLE_ADMIN")))
    }
  }
}
