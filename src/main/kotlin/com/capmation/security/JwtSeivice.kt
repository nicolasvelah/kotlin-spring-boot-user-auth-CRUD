package com.capmation.security

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service
import java.util.*

@Service
class JwtService(
    @Value("\${app.jwt.secret}") private val secret: String,
    @Value("\${app.jwt.exp-min:60}") private val expMin: Long
) {
    private val key by lazy {
        val bytes = secret.toByteArray()
        Keys.hmacShaKeyFor(if (bytes.size >= 32) bytes else (bytes + ByteArray(32 - bytes.size)))
    }

    fun generateToken(user: UserDetails): String {
        val now = Date()
        val exp = Date(now.time + expMin * 60_000)
        return Jwts.builder()
            .setSubject(user.username)
            .setIssuedAt(now)
            .setExpiration(exp)
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()
    }

    fun extractUsername(token: String): String? =
        try { Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).body.subject }
        catch (e: Exception) { null }

    fun isValid(token: String, user: UserDetails): Boolean {
        val u = extractUsername(token)
        val claims = try { Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).body } catch (_:Exception){ null }
        val notExpired = claims?.expiration?.after(Date()) == true
        return (u == user.username) && notExpired
    }
}
