package com.capmation.service.user

import com.capmation.domain.user.User
import com.capmation.repository.user.UserRepo
import com.capmation.web.user.UpdateUserReq
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class UserService(
    private val repo: UserRepo,
    private val enc: PasswordEncoder
) {
    fun create(username: String, rawPass: String, email: String?, roles: Set<String>): User {
        if (repo.existsByUsername(username)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "username already exists")
        }
        return repo.save(
            User(username = username, passwordHash = enc.encode(rawPass), email = email, roles = roles.toMutableSet())
        )
    }

    fun list(): List<User> = repo.findAll()

    fun findByUsernameOrThrow(username: String): User =
        repo.findByUsername(username).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "user not found")
        }

    fun update(username: String, req: UpdateUserReq): User {
        val u = findByUsernameOrThrow(username)
        req.email?.let { u.email = it }
        req.password?.takeIf { it.isNotBlank() }?.let { u.passwordHash = enc.encode(it) }
        req.enabled?.let { u.enabled = it }
        
        req.roles?.let { u.roles = it.toMutableSet() }
        return repo.save(u)
    }

    fun delete(username: String) {
        val u = findByUsernameOrThrow(username)
        repo.delete(u)
    }
}
