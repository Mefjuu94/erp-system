package pl.prodorz.erp_system.security

import com.vaadin.flow.spring.security.VaadinWebSecurity
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import pl.prodorz.erp_system.views.LoginView

@Configuration
@EnableWebSecurity
class SecurityConfig : VaadinWebSecurity() {

    override fun configure(http: HttpSecurity) {
        // Poprawiony zapis ścieżek dla nowszych wersji Springa
        http.authorizeHttpRequests { auth ->
            auth.requestMatchers("/images/**").permitAll()
            auth.requestMatchers("/line-awesome/**").permitAll()
            auth.requestMatchers("/webjars/**").permitAll()
        }

        // To musi zostać, aby Vaadin wiedział, gdzie jest Twoja strona logowania
        setLoginView(http, LoginView::class.java)

        super.configure(http)
    }

    // Dodajemy to na wszelki wypadek, żeby Spring nie narzekał na brak kodowania haseł
    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }
}