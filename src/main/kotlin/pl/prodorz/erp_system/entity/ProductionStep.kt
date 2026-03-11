package pl.prodorz.erp_system.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.ManyToOne

@Entity
class ProductionStep(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val operationName: String, // np. "Cięcie"
    val stepOrder: Int = 0,    // 1, 2, 3...
    var isDone: Boolean = false,

    @ManyToOne val component: Component
)