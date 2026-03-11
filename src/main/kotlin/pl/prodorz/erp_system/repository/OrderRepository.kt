package pl.prodorz.erp_system.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import pl.prodorz.erp_system.entity.Order
import pl.prodorz.erp_system.entity.Product
import pl.prodorz.erp_system.entity.Component

interface OrderRepository : JpaRepository<Order, Long> {
    // Pobieramy wszystko naraz, żeby uniknąć błędu N+1 (wydajność)
    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.products")
    fun findAllWithProducts(): List<Order>
}

interface ProductRepository : JpaRepository<Product, Long>
interface ComponentRepository : JpaRepository<Component, Long>