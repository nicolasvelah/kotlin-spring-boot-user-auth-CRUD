package com.capmation.security

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.provisioning.InMemoryUserDetailsManager

@Configuration
class UsersConfig {

    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

    @Bean
    fun userDetailsService(encoder: PasswordEncoder): UserDetailsService {
        val u1 = User.withUsername("nico").password(encoder.encode("123456")).roles("USER").build()
        val u2 = User.withUsername("admin").password(encoder.encode("admin123")).roles("ADMIN").build()
        return InMemoryUserDetailsManager(u1, u2)
    }
}
