package pl.prodorz.erp_system.entity

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long> {
    // Ta metoda sama wygeneruje zapytanie SQL szukające po rfidTag
    fun findByRfidTag(rfidTag: String): User?
}
