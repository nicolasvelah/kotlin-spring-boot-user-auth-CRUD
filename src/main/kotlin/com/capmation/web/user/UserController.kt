package com.capmation.web.user

import com.capmation.domain.user.User
import com.capmation.service.user.UserService
import jakarta.validation.constraints.NotBlank
import org.springframework.http.HttpStatus
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.*

data class CreateUserReq(
    @field:NotBlank val username: String,
    @field:NotBlank val password: String,
    val email: String? = null,
    val roles: Set<String> = setOf("ROLE_USER")
)

data class UpdateUserReq(
    val email: String? = null,
    val password: String? = null,           // si viene, se re-encodea
    val roles: Set<String>? = null,         // requiere ROLE_ADMIN para cambiar roles
    val enabled: Boolean? = null
)

data class UserRes(
    val id: Long?,
    val username: String,
    val email: String?,
    val roles: Set<String>,
    val enabled: Boolean
)

private fun User.toRes() = UserRes(
    id = id,
    username = username,
    email = email,
    roles = roles.toSet(),
    enabled = enabled
)

@RestController
@RequestMapping("/users")
class UserController(
    private val users: UserService
) {
    /** Crear usuario (solo ADMIN) */
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@RequestBody req: CreateUserReq): UserRes =
        users.create(username = req.username, rawPass = req.password, email = req.email, roles = req.roles).toRes()

    /** Listar usuarios (solo ADMIN) */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    fun list(): List<UserRes> = users.list().map { it.toRes() }

    /** Obtener por username (ADMIN o el propio usuario) */
    @PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
    @GetMapping("/{username}")
    fun byUsername(@PathVariable username: String): UserRes =
        users.findByUsernameOrThrow(username).toRes()

    /** Actualizar parcialmente (ADMIN o el propio usuario, pero roles solo ADMIN) */
    @PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
    @PatchMapping("/{username}")
    fun update(
        @PathVariable username: String,
        @RequestBody req: UpdateUserReq
    ): UserRes = users.update(username, req).toRes()

    /** Borrar (solo ADMIN) */
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable username: String) {
        users.delete(username)
    }
}
