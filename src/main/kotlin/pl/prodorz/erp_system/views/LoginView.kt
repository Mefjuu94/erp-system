package pl.prodorz.erp_system.views

import com.vaadin.flow.component.Key
import com.vaadin.flow.component.button.Button
import com.vaadin.flow.component.notification.Notification
import com.vaadin.flow.component.orderedlayout.FlexComponent
import com.vaadin.flow.component.orderedlayout.VerticalLayout
import com.vaadin.flow.component.textfield.TextField
import com.vaadin.flow.router.Route
import com.vaadin.flow.server.auth.AnonymousAllowed
import pl.prodorz.erp_system.security.RfidAuthService
import javax.swing.text.StyleConstants.Alignment

@Route("login")
@AnonymousAllowed
class LoginView(private val rfidAuthService: RfidAuthService) : VerticalLayout() {

    init {
        val cardInput = TextField("Przyłóż kartę RFID")
        cardInput.isAutofocus = true // Żeby kursor od razu tam był

        // Kiedy czytnik wpisze 10 cyfr i wyśle "Enter":
        cardInput.addKeyDownListener {(Key.ENTER)
            val success = rfidAuthService.loginByCard(cardInput.value)
            if (success) {
                ui.ifPresent { it.navigate("") } // Idź do strony głównej
            } else {
                Notification.show("Nieznana karta: ${cardInput.value}")
                cardInput.clear()
            }
        }

        // TWOJE "BYPASS" - przycisk żeby nie używać karty za każdym razem
        val bypassButton = Button("WEJDŹ BEZ KARTY (DEV)") {
            // Musisz mieć w bazie usera z takim tagiem "000" żeby to zadziałało
            rfidAuthService.loginByCard("000")
            ui.ifPresent { it.navigate("") }
        }

        add(cardInput, bypassButton)
        setAlignItems(FlexComponent.Alignment.CENTER)
    }
}