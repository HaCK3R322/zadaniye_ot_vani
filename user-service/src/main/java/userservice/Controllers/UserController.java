package userservice.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import userservice.Entities.User;
import userservice.Services.UserService;

import java.util.List;

@RestController

// TODO: обычно так не делают, тк потом тяжело искать эндпоинт целиком.
// Лучше зашей полные пути /users, /users/{id} для каждой ручки
@RequestMapping("/users")

@AllArgsConstructor
public class UserController {
   private final UserService userService;

    // Если что, это и называют ручкой
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    // Это тоже ручка
    @GetMapping("/{id}")
    public User getUser(@PathVariable("id") int id){
        return userService.getUser(id);
    }

    // Кроме прочего, зачастую ты не хочешь работать с сущностями базы через открытые эндпоинты
    // TODO: завести себе UserDto, и работать с ним на контроллере. Надо будет написать маппер User <=> UserDto
    // Да и в целом хорошей практикой будет работать с UserGetRequst {} UserGetResponse как дто
}