package pl.prodorz.erp_system.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
class Order(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val createdAt: LocalDateTime = LocalDateTime.now(),
    val deadline: LocalDate,
    val priority: Int = 1,
    val comment: String? = null,
    var isApproved: Boolean = false,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], fetch = FetchType.EAGER, orphanRemoval = true)
    var products: MutableList<Product> = mutableListOf()
) {
    fun getProgress(): Double {
        if (products.isEmpty()) return 0.0
        return products.map { it.getProgress() }.average().takeUnless { it.isNaN() } ?: 0.0
    }
}
