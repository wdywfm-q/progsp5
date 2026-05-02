package com.server.services;
import com.server.interfaces.Service;
import com.server.model.entities.Role;
import com.server.repositories.RoleDAO;
import java.util.List;

public class RoleService implements Service<Role, Long> {
    private final RoleDAO roleDAO = new RoleDAO();

    @Override
    public void create(Role entity) {
        roleDAO.save(entity);
    }

    @Override
    public Role read(Long id) {
        return roleDAO.findById(id);
    }

    @Override
    public List<Role> readAll() {
        return roleDAO.findAll();
    }

    @Override
    public void update(Role entity) {
        roleDAO.update(entity);
    }

    @Override
    public void delete(Long id) {
        roleDAO.delete(id);
    }
}
