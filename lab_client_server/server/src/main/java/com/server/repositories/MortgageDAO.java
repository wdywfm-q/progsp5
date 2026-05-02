package com.server.repositories;

import com.server.interfaces.DAO;
import com.server.model.entities.Mortgage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MortgageDAO implements DAO<Mortgage, Long> {
    private static final Map<Long, Mortgage> storage = new HashMap<>();
    private static long nextId = 1;

    @Override
    public void save(Mortgage entity) {
        if (entity.getId() == null) {
            entity.setId(nextId++);
        }
        storage.put(entity.getId(), entity);
    }

    @Override
    public Mortgage findById(Long id) {
        return storage.get(id);
    }

    @Override
    public List<Mortgage> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Mortgage entity) {
        storage.put(entity.getId(), entity);
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }
}
