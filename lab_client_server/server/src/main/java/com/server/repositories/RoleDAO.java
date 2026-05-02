package com.server.repositories;
import com.server.interfaces.DAO;
import com.server.model.entities.Role;
import java.util.*;

public class RoleDAO implements DAO<Role, Long> {
    private static final Map<Long, Role> storage = new HashMap<>();
    private static long nextId = 1;

    static {
        Role userRole = new Role(nextId++, "User");
        Role loanOfficerRole = new Role(nextId++, "LoanOfficer");
        storage.put(userRole.getId(), userRole);
        storage.put(loanOfficerRole.getId(), loanOfficerRole);
    }

    @Override
    public void save(Role entity) {
        if (entity.getId() == null) entity.setId(nextId++);
        storage.put(entity.getId(), entity);
    }

    @Override
    public Role findById(Long id) {
        return storage.get(id);
    }

    @Override
    public List<Role> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void update(Role entity) {
        storage.put(entity.getId(), entity);
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }
}
