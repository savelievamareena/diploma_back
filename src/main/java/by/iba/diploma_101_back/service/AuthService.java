package by.iba.diploma_101_back.service;

import by.iba.diploma_101_back.model.User;
import by.iba.diploma_101_back.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;

    public User findLoggedInUser(String userId, String authKey) {
        if (userId == null || authKey == null) {
            return null;
        }
        int id;
        try {
            id = Integer.parseInt(userId);
        } catch (NumberFormatException e) {
            return null;
        }
        User user = userRepository.findById(id).orElse(null);
        if (user == null || !Objects.equals(user.getPassword(), authKey)) {
            return null;
        }
        return user;
    }
}
