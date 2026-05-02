package com.server.repositories;
import com.server.interfaces.DAO;
import com.server.model.entities.Person;
import java.util.*;

public class PersonDAO implements DAO<Person, Long> {
    private static final Map<Long, Person> storage = new HashMap<>();
    private static long nextId = 1;

    @Override
    public void save(Person entity) {
        if (entity.getId() == null) entity.setId(nextId++);
        storage.put(entity.getId(), entity);
    }

    @Override
    public Person findById(Long id) {
        return storage.get(id);
    }

    @Override
    public List<Person> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Person entity) {
        storage.put(entity.getId(), entity);
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }
}
