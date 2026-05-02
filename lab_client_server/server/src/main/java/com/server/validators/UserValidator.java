package com.server.validators;
import com.server.interfaces.Validatable;
import com.server.model.entities.User;

public class UserValidator implements Validatable<User> {
    @Override
    public void validate(User entity) {
        if (entity.getLogin() == null || entity.getLogin().isBlank()) {
            throw new IllegalArgumentException("Login is required");
        }
        if (entity.getPassword() == null || entity.getPassword().isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }
    }
}
