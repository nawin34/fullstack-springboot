package com.example.crud.service;


import com.example.crud.dao.UserRepository;
import com.example.crud.model.User;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public abstract class UserServiceTest {

    private final UserRepository userRepository = mock(UserRepository.class);
    private final UserServiceTest userService;

    public UserServiceTest() {
        userService = new UserServiceTest() {
            @Override
            public List<User> getAllUsers() {
                return List.of();
            }

            @Override
            public Optional<User> getUserById(Long id) {
                return Optional.empty();
            }

            @Override
            public User createUser(User user) {
                return null;
            }

            @Override
            public Optional<User> updateUser(Long id, User user) {
                return Optional.empty();
            }

            @Override
            public boolean deleteUser(Long id) {
                return false;
            }
        };
    }

    @Test
    public void testGetAllUsers() {
        List<User> users = List.of(new User(1L, "Akki", "akki@mail.com"));
        when(userRepository.findAll()).thenReturn(users);

        List<User> result = userService.getAllUsers();

        assertThat(result).hasSize(1).extracting(User::getName).contains("Akki");
        verify(userRepository, times(1)).findAll();
    }

    @Test
    public void testGetUserById() {
        User user = new User(1L, "Akki", "akki@mail.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        Optional<User> result = userService.getUserById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("akki@mail.com");
    }

    public abstract List<User> getAllUsers();

    public abstract Optional<User> getUserById(Long id);

    public abstract User createUser(User user);

    public abstract Optional<User> updateUser(Long id, User user);

    public abstract boolean deleteUser(Long id);
}
