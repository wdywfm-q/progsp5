package com.server.services;
import com.server.interfaces.Service;
import com.server.model.entities.User;
import com.server.repositories.UserDAO;
import java.util.List;

public class UserService implements Service<User, Long> {
    private final UserDAO userDAO = new UserDAO();

    @Override
    public void create(User entity) {
        userDAO.save(entity);
    }

    @Override
    public User read(Long id) {
        return userDAO.findById(id);
    }

    @Override
    public List<User> readAll() {
        return userDAO.findAll();
    }

    @Override
    public void update(User entity) {
        userDAO.update(entity);
    }

    @Override
    public void delete(Long id) {
        userDAO.delete(id);
    }

    public User findByLogin(String login) {
        return userDAO.findByLogin(login);
    }
}
