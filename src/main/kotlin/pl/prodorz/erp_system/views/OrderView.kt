package pl.prodorz.erp_system.views

import com.vaadin.flow.component.grid.GridVariant
import com.vaadin.flow.component.html.H2
import com.vaadin.flow.component.html.Span
import com.vaadin.flow.component.icon.VaadinIcon
import com.vaadin.flow.component.orderedlayout.FlexComponent
import com.vaadin.flow.component.orderedlayout.HorizontalLayout
import com.vaadin.flow.component.orderedlayout.VerticalLayout
import com.vaadin.flow.component.progressbar.ProgressBar
import com.vaadin.flow.component.treegrid.TreeGrid
import com.vaadin.flow.router.PageTitle
import com.vaadin.flow.router.Route
import jakarta.annotation.security.PermitAll
import pl.prodorz.erp_system.entity.*
import pl.prodorz.erp_system.repository.OrderRepository

@PageTitle("Production Orders")
@Route(value = "", layout = MainLayout::class)
@PermitAll
class OrderView(private val orderRepository: OrderRepository) : VerticalLayout() {

    init {
        setSizeFull()
        add(H2("Manufacturing Hierarchy"))

        val treeGrid = TreeGrid<Any>()

        // 1. Główna kolumna z hierarchią
        treeGrid.addHierarchyColumn { item ->
            when (item) {
                is Order -> "ORDER #${item.id} - Deadline: ${item.deadline}"
                is Product -> "📦 ${item.name}"
                is Component -> "🔧 ${item.name}" // Nazwa części
                else -> ""
            }
        }.setHeader("Structure").setFlexGrow(2)

// 2. NOWOŚĆ: Kolumna "Timeline / Routing"
        treeGrid.addComponentColumn { item ->
            when (item) {
                is Component -> createStepTimeline(item) // Timeline dla konkretnej części
                is Product -> {
                    val p = ProgressBar()
                    p.value = item.getProgress() / 100.0
                    p
                }

                else -> Span("")
            }
        }.setHeader("Operations Path").setFlexGrow(3)

// 3. Kolumna z priorytetem
        treeGrid.addColumn { item ->
            when (item) {
                is Order -> "⭐ ${item.priority}"
                is Product -> "prio: ${item.priority}"
                else -> ""
            }
        }.setHeader("Prio").setWidth("100px")

// 4. Kolumna z paskiem postępu
        // 3. Kolumna z paskiem postępu (ProgressBar)
        treeGrid.addComponentColumn { item ->
            val progress = ProgressBar()
            when (item) {
                is Order -> progress.value = item.getProgress() / 100.0
                is Product -> progress.value = item.getProgress() / 100.0
                is Component -> {
                    // Tutaj bierzemy postęp konkretnej części na podstawie jej kroków
                    progress.value = item.getProgress() / 100.0
                }
                else -> progress.value = 0.0
            }
            progress
        }.setHeader("Progress")

// 5. Pobieranie i rzutowanie danych
        // 4. Pobieranie i rzutowanie danych
        val orders = orderRepository.findAllWithProducts()

        treeGrid.setItems(orders) { item ->
            when (item) {
                is Order -> item.products as MutableCollection<Any>
                is Product -> {
                    // Sortujemy CZĘŚCI produktu (jeśli Component ma pole stepOrder)
                    item.components.sortedBy { it.stepOrder ?: 0 } as MutableCollection<Any>
                }
                is Component -> {
                    // Jeśli wprowadziłeś nową encję ProductionStep:
                    item.steps.sortedBy { it.stepOrder ?: 0 } as MutableCollection<Any>
                }
                else -> emptyList<Any>()
            }
        }

        treeGrid.addThemeVariants(GridVariant.LUMO_ROW_STRIPES, GridVariant.LUMO_NO_BORDER)

        add(treeGrid)
    }

    private fun createStepTimeline(component: Component): HorizontalLayout {
        val layout = HorizontalLayout()
        layout.isSpacing = false

        // Pobieramy kroki tej konkretnej części
        val steps = component.steps.sortedBy { it.stepOrder }

        steps.forEachIndexed { index, step ->
            val bubble = Span(step.operationName.take(3).uppercase())

            bubble.style.apply {
                set("padding", "4px 8px")
                set("border-radius", "4px")
                set("font-size", "0.7em")
                set("margin", "0 2px")

                if (step.isDone) {
                    set("background-color", "#2e7d32")
                    set("color", "white")
                } else {
                    set("background-color", "#e0e0e0")
                    set("color", "#757575")
                }
            }
            layout.add(bubble)

            if (index < steps.size - 1) {
                layout.add(Span("→"))
            }
        }
        return layout
    }
}