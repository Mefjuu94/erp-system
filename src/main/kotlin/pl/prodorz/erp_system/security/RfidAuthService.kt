package pl.prodorz.erp_system.security

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import pl.prodorz.erp_system.entity.UserRepository

@Service
class RfidAuthService(private val userRepository: UserRepository) {

    fun loginByCard(cardId: String): Boolean {
        // Szukamy usera w bazie po numerze z czytnika
        val user = userRepository.findByRfidTag(cardId) ?: return false

        // Tworzymy "bilet wstępu"
        val auth = UsernamePasswordAuthenticationToken(
            user.username,
            null,
            user.roles.split(",").map { SimpleGrantedAuthority(it) }
        )

        // Wkładamy bilet do sesji - od teraz jesteś zalogowany!
        SecurityContextHolder.getContext().authentication = auth
        return true
    }
}