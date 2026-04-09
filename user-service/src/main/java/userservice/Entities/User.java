package userservice.Entities;

import lombok.*;

/**
 * Есть такие крутые штуки, как @Data и @Builder
 *
 * @Data объединяет Getter, Setter и тд
 *
 * А @Builder - завозит паттерн билдер, можно строить User типа так:
 *
 * User user = User.builder()
 *                 .name("Тема")
 *                 .role("Философ")
 *                 .build();
 *
 *  Также, советую помечать поля, которые не должны быть null (например - id, name)
 *  аннотацией @NotNull или подобной
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private int id;
    private String name;
    private String role; // скорее всего, ты хочешь завести энам на такие вещи
    private String status; // и такие
    private String permissions; // пермишнс думаю не надо в такой модели
}

// например:
enum UserStatus {
    ACTIVE,
    INACTIVE
}

enum UserRole {
    SERVICE_BOT,
    ADMIN
}