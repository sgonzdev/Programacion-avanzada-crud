package com.programacionavanzada.demo.ports.in;

import com.programacionavanzada.demo.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserUseCase {
    User createUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
}
