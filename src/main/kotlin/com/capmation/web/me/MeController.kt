package com.capmation.web.me

import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class MeRes(val username: String, val roles: List<String>)

@RestController
@RequestMapping("/me")
class MeController {
    @GetMapping
    fun me(@AuthenticationPrincipal user: UserDetails) =
        MeRes(username = user.username, roles = user.authorities.map { it.authority })
}
