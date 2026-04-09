package userservice.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import userservice.Entities.User;
import userservice.Repositories.UserRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUser(int id){
        return userRepository.findById(id);
    }
}