package com.server.interfaces;
import java.util.List;
public interface DAO<T, K> {
    void save(T entity);
    T findById(K id);
    List<T> findAll();
    void update(T entity);
    void delete(K id);
}
