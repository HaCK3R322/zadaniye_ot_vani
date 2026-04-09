package userservice.Configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


/**
 * Вот тут несоответствие требованиям.
 * По моей задумке, у тебя все 3 сервиса лежат (условно) в одном закрытом контуре,
 * так что тебе не нужна внутренняя межсервисная авторизация. Сервисы могут
 * общаться между собой как хотят.
 * Пускай наружу торчит только transaction-manager-service. Он принимаетзЗапросы на проведение
 * транзакций и дальше все это дело аркестирует.
 */
@Configuration
public class SecurityConfig{

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        // TODO: открыть доступ к сервисам
        http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated()).httpBasic(Customizer.withDefaults());
        return http.build();
    }

    // Если не ошибаюсь, менеджер тебе не понадбится, если пустить все запросы,
    // но в целом, если прям хочется, можно пойти обратным путем.
    // Можешь вынести username и password в проперти, и делать под каждый сервис отдельного
    // юзера. Что-то подобное иногда делают в коммерции, но не часто. Пока лучше просто открыть.
    @Bean
    public InMemoryUserDetailsManager userDetailsService() {
        UserDetails user = User.withUsername("user_service")
                .password("{noop}password123")
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(user);
    }
}