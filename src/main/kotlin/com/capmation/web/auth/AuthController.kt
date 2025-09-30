package com.capmation.web.auth

import com.capmation.security.JwtService
import jakarta.validation.constraints.NotBlank
import org.springframework.http.HttpStatus
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.AuthenticationException
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.web.bind.annotation.*

data class LoginReq(@field:NotBlank val username: String, @field:NotBlank val password: String)
data class LoginRes(val accessToken: String, val tokenType: String = "Bearer")

@RestController
@RequestMapping("/auth")
class AuthController(
    private val authManager: AuthenticationManager,
    private val uds: UserDetailsService,
    private val jwt: JwtService
) {
    @PostMapping("/login")
    fun login(@RequestBody req: LoginReq): LoginRes {
        try {
            authManager.authenticate(UsernamePasswordAuthenticationToken(req.username, req.password))
            val user = uds.loadUserByUsername(req.username)
            val token = jwt.generateToken(user)
            return LoginRes(accessToken = token)
        } catch (ex: AuthenticationException) {
            throw org.springframework.web.server.ResponseStatusException(HttpStatus.UNAUTHORIZED, "Bad credentials")
        }
    }
}
