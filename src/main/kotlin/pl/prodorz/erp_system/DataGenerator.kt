package pl.prodorz.erp_system

import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import pl.prodorz.erp_system.entity.Component
import pl.prodorz.erp_system.entity.Order
import pl.prodorz.erp_system.entity.Product
import pl.prodorz.erp_system.entity.ProductionStep
import pl.prodorz.erp_system.repository.*
import java.time.LocalDate
import java.util.*

@Configuration
class DataGenerator {

    @Bean
    fun loadData(orderRepo: OrderRepository): CommandLineRunner {
        return CommandLineRunner {
            if (orderRepo.count() > 0L) return@CommandLineRunner

            val random = Random()
            val operations = listOf("Cięcie", "Gięcie", "Spawanie", "Szlifowanie", "Malowanie", "Montaż", "Kontrola")
            val productNames = listOf("Obudowa", "Rama", "Panel", "Wspornik", "Wał", "Kołnierz", "Zaczep")

            val allOrders = mutableListOf<Order>()

            // Tworzymy 10 Zleceń (Orders)
            for (i in 1..10) {
                val order = Order(
                    deadline = LocalDate.now().plusDays(random.nextInt(30).toLong()),
                    priority = random.nextInt(5) + 1,
                    comment = "Zlecenie seryjne nr $i",
                    isApproved = random.nextBoolean()
                )

                // Dla każdego zlecenia 2-4 Produkty (Products)
                val numProducts = random.nextInt(3) + 2
                for (j in 1..numProducts) {
                    val product = Product(
                        name = "${productNames[random.nextInt(productNames.size)]} ${100 + j}",
                        quantity = random.nextInt(20) + 1,
                        priority = order.priority,
                        order = order
                    )

                    // Dla każdego produktu 2-3 Części (Components)
                    val numComponents = random.nextInt(2) + 2
                    for (k in 1..numComponents) {
                        val component = Component(
                            name = "Detal ${'A' + k}",
                            stepOrder = k,
                            product = product
                        )

                        // Dla każdej części 3-5 Kroków (Steps) -> TO TU ROBI SIĘ MASA DANYCH
                        val numSteps = random.nextInt(3) + 3
                        for (s in 1..numSteps) {
                            val step = ProductionStep(
                                operationName = operations[s - 1], // Po kolei z listy operacji
                                stepOrder = s,
                                isDone = random.nextDouble() > 0.6, // 40% szans, że zrobione
                                component = component
                            )
                            component.steps.add(step)
                        }
                        product.components.add(component)
                    }
                    order.products.add(product)
                }
                allOrders.add(order)
            }

            // Zapisujemy wszystko jednym strzałem
            orderRepo.saveAll(allOrders)

            println("--- SYSTEM: Wygenerowano hierarchię: 10 Zleceń, ok. 30 Produktów, ok. 80 Części i ok. 300 Kroków! ---")
        }
    }
}