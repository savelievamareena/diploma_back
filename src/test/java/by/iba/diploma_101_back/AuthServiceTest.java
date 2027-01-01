package by.iba.diploma_101_back;

import by.iba.diploma_101_back.model.User;
import by.iba.diploma_101_back.repository.UserRepository;
import by.iba.diploma_101_back.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class AuthServiceTest {
    private UserRepository userRepository;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepository.class);
        authService = new AuthService(userRepository);
    }

    @Test
    void loggedInUserNeedsMatchingAuthKey() {
        User user = new User();
        user.setPassword("HASH");
        when(userRepository.findById(5)).thenReturn(Optional.of(user));

        assertSame(user, authService.findLoggedInUser("5", "HASH"));
        assertNull(authService.findLoggedInUser("5", "WRONG"));
        assertNull(authService.findLoggedInUser("abc", "HASH"));
        assertNull(authService.findLoggedInUser(null, "HASH"));
    }
}
