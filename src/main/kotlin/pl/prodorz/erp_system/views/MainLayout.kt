package pl.prodorz.erp_system.views

import com.vaadin.flow.component.applayout.AppLayout
import com.vaadin.flow.component.applayout.DrawerToggle
import com.vaadin.flow.component.html.H1
import com.vaadin.flow.component.icon.VaadinIcon
import com.vaadin.flow.component.orderedlayout.Scroller
import com.vaadin.flow.component.sidenav.SideNav
import com.vaadin.flow.component.sidenav.SideNavItem
import com.vaadin.flow.theme.lumo.LumoUtility

class MainLayout : AppLayout() {

    init {
        // 1. Pasek górny (Header)
        val title = H1("ERP - Panel Pracownika")
        title.addClassNames(LumoUtility.FontSize.LARGE, LumoUtility.Margin.MEDIUM)

        addToNavbar(DrawerToggle(), title) // DrawerToggle to ten przycisk "hamburger" do menu

        // 2. Menu boczne (Navigation)
        val nav = SideNav()
        nav.addItem(SideNavItem("Zlecenia", OrderView::class.java, VaadinIcon.CLIPBOARD_CHECK.create()))
        //nav.addItem(SideNavItem("Historia", HistoriaView::class.java, VaadinIcon.HISTORY.create()))
        //nav.addItem(SideNavItem("Magazyn", "magazyn", VaadinIcon.PACKAGE.create()))

        addToDrawer(Scroller(nav)) // Wkładamy menu do wysuwanej szuflady
    }
}