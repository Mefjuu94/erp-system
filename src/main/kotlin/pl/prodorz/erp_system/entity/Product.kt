package pl.prodorz.erp_system.entity

import jakarta.persistence.*

@Entity
@Table(name = "products")
class Product(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val name: String,
    val quantity: Int = 1,
    val priority: Int = 1,

    @ManyToOne(fetch = FetchType.LAZY)
    val order: Order,

    @OneToMany(mappedBy = "product", cascade = [CascadeType.ALL], fetch = FetchType.EAGER)
    var components: MutableList<Component> = mutableListOf()
) {
    fun getProgress(): Double {
        if (components.isEmpty()) return 0.0
        // Pobieramy średnią z progresu wszystkich części
        return components.map { it.getProgress() }.average()
    }

    // To jest miejsce, gdzie prawdopodobnie był błąd:
    fun isFinished(): Boolean {
        if (components.isEmpty()) return false
        return components.all { it.isFinished() } // MUSI być wywołanie funkcji zwracającej Boolean
    }
}