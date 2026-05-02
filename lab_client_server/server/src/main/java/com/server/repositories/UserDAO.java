package com.server.repositories;
import com.server.interfaces.DAO;
import com.server.model.entities.User;
import java.util.*;

public class UserDAO implements DAO<User, Long> {
    private static final Map<Long, User> storage = new HashMap<>();
    private static long nextId = 1;

    @Override
    public void save(User entity) {
        if (entity.getId() == null) entity.setId(nextId++);
        storage.put(entity.getId(), entity);
    }

    @Override
    public User findById(Long id) {
        return storage.get(id);
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(User entity) {
        storage.put(entity.getId(), entity);
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }

    public User findByLogin(String login) {
        return storage.values().stream()
                .filter(u -> u.getLogin() != null && u.getLogin().equalsIgnoreCase(login))
                .findFirst()
                .orElse(null);
    }
}
