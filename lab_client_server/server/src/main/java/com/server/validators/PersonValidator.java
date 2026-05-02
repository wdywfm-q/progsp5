package com.server.validators;
import com.server.interfaces.Validatable;
import com.server.model.entities.Person;

public class PersonValidator implements Validatable<Person> {
    @Override
    public void validate(Person entity) {
        if (entity.getName() == null || entity.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
    }
}
