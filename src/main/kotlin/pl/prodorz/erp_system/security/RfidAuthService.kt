package pl.prodorz.erp_system.security

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service

@Service
class RfidAuthService {

    fun loginByCard(cardUid: String): Boolean {
        // Logika dla DEVa (Bypass)
        if (cardUid == "000") {
            establishSession("Developer", "ROLE_ADMIN")
            return true
        }

        // TUTAJ docelowo będzie szukanie w bazie:
        // val user = userRepository.findByRfidTag(cardUid) ?: return false
        // establishSession(user.username, "ROLE_USER")

        // Na razie, żebyś mógł testować inne karty:
        if (cardUid.length == 10) {
            establishSession("Worker-$cardUid", "ROLE_USER")
            return true
        }

        return false
    }

    private fun establishSession(username: String, role: String) {
        val auth = UsernamePasswordAuthenticationToken(
            username,
            null,
            listOf(SimpleGrantedAuthority(role))
        )
        // To jest "magiczna" linia, która mówi Springowi: "Ten gość jest zalogowany!"
        SecurityContextHolder.getContext().authentication = auth
    }
}