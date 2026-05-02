package com.server.validators;
import com.server.interfaces.Validatable;
import com.server.model.entities.Role;

public class RoleValidator implements Validatable<Role> {
    @Override
    public void validate(Role entity) {
        if (entity.getName() == null || entity.getName().isBlank()) {
            throw new IllegalArgumentException("Role name is required");
        }
    }
}
