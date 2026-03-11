package pl.prodorz.erp_system.views

import com.vaadin.flow.component.ComponentEventListener
import com.vaadin.flow.component.Key
import com.vaadin.flow.component.UI
import com.vaadin.flow.component.button.Button
import com.vaadin.flow.component.notification.Notification
import com.vaadin.flow.component.orderedlayout.FlexComponent
import com.vaadin.flow.component.orderedlayout.VerticalLayout
import com.vaadin.flow.component.textfield.TextField
import com.vaadin.flow.router.Route
import com.vaadin.flow.server.auth.AnonymousAllowed
import pl.prodorz.erp_system.security.RfidAuthService

@Route("login")
@AnonymousAllowed
class LoginView(private val rfidAuthService: RfidAuthService) : VerticalLayout() {

    init {
        // 1. Wyśrodkowanie na środku ekranu (Pion i Poziom)
        setSizeFull() // Zajmij 100% wysokości i szerokości okna przeglądarki
        justifyContentMode = FlexComponent.JustifyContentMode.CENTER
        alignItems = FlexComponent.Alignment.CENTER

        // Kontener na formularz (nasza ramka)
        val loginCard = VerticalLayout()
        loginCard.width = "400px"
        loginCard.setPadding(true)
        loginCard.setSpacing(true)
        loginCard.alignItems = FlexComponent.Alignment.CENTER

        // Stylizacja ramki
        loginCard.style.set("background-color", "#ffffff")
        loginCard.style.set("border-radius", "15px")
        loginCard.style.set("box-shadow", "0 10px 25px rgba(0,0,0,0.1)")
        loginCard.style.set("border", "1px solid #e0e0e0")

        val cardInput = TextField("Przyłóż kartę RFID")
        cardInput.isAutofocus = true
        cardInput.maxLength = 10 // Ograniczenie do 10 znaków

        // 2. Obsługa czytnika - poprawiona składnia
        // listener reaguje TYLKO na klawisz ENTER wysłany przez czytnik
        // Poprawiona wersja z jawnym rzutowaniem na listener
        cardInput.addKeyDownListener(Key.ENTER, ComponentEventListener { event ->
            val code = cardInput.value
            if (code.length == 10) {
                val success = rfidAuthService.loginByCard(code)
                if (success) {
                    ui.ifPresent { it.navigate("") }
                } else {
                    Notification.show("Nieznana karta: $code", 3000, Notification.Position.MIDDLE)
                    cardInput.clear()
                }
            } else if (code.isNotEmpty()) {
                Notification.show("Błędny format karty (oczekiwano 10 znaków)", 2000, Notification.Position.MIDDLE)
                cardInput.clear()
            }
        })

        val bypassButton = Button("WEJDŹ BEZ KARTY (DEV)") {
            val success = rfidAuthService.loginByCard("000")
            if (success) {
                // UI.getCurrent() jest pewniejszy wewnątrz listenera
                UI.getCurrent().navigate(OrderView::class.java)
            } else {
                Notification.show("Błąd logowania DEV")
            }
        }
        bypassButton.style.set("margin-top", "20px")

        // Dodajemy elementy do ramki, a ramkę do głównego widoku
        loginCard.add(cardInput, bypassButton)
        add(loginCard)
    }
}