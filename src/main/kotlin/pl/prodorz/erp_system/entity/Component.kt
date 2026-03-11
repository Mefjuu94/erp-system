package pl.prodorz.erp_system.entity

import jakarta.persistence.*
import kotlin.text.toDouble
import kotlin.times

@Entity
class Component(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val name: String,
    val stepOrder: Int = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    val product: Product,

    @OneToMany(mappedBy = "component", cascade = [CascadeType.ALL], fetch = FetchType.EAGER)
    var steps: MutableList<ProductionStep> = mutableListOf()
) {
    fun getProgress(): Double {
        if (steps.isEmpty()) return 0.0
        val doneCount = steps.count { it.isDone }
        return (doneCount.toDouble() / steps.size) * 100.0
    }

    fun isFinished(): Boolean {
        if (steps.isEmpty()) return false
        return steps.all { it.isDone } // Sprawdza czy wszystkie kroki mają isDone == true
    }
}

