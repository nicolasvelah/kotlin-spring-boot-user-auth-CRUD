package com.capmation.domain.user

import jakarta.persistence.*
import jakarta.validation.constraints.Email

@Entity
@Table(
    name = "users",
    uniqueConstraints = [UniqueConstraint(columnNames = ["username"])]
)
class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, length = 100)
    val username: String,

    @Column(nullable = false, length = 200)
    var passwordHash: String,

    @Email
    var email: String? = null,

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "user_roles",
        joinColumns = [JoinColumn(name = "user_id")]
    )
    @Column(name = "role", nullable = false)
    var roles: MutableSet<String> = mutableSetOf("ROLE_USER"),

    var enabled: Boolean = true
)
