package com.server.services;

import com.server.interfaces.Service;
import com.server.model.entities.Mortgage;
import com.server.repositories.MortgageDAO;

import java.util.List;

public class MortgageService implements Service<Mortgage, Long> {
    private final MortgageDAO mortgageDAO = new MortgageDAO();

    @Override
    public void create(Mortgage entity) {
        mortgageDAO.save(entity);
    }

    @Override
    public Mortgage read(Long id) {
        return mortgageDAO.findById(id);
    }

    @Override
    public List<Mortgage> readAll() {
        return mortgageDAO.findAll();
    }

    @Override
    public void update(Mortgage entity) {
        mortgageDAO.update(entity);
    }

    @Override
    public void delete(Long id) {
        mortgageDAO.delete(id);
    }
}
