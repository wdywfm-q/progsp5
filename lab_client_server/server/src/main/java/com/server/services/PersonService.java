package com.server.services;
import com.server.interfaces.Service;
import com.server.model.entities.Person;
import com.server.repositories.PersonDAO;
import java.util.List;

public class PersonService implements Service<Person, Long> {
    private final PersonDAO personDAO = new PersonDAO();

    @Override
    public void create(Person entity) {
        personDAO.save(entity);
    }

    @Override
    public Person read(Long id) {
        return personDAO.findById(id);
    }

    @Override
    public List<Person> readAll() {
        return personDAO.findAll();
    }

    @Override
    public void update(Person entity) {
        personDAO.update(entity);
    }

    @Override
    public void delete(Long id) {
        personDAO.delete(id);
    }
}
