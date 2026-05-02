package com.server.interfaces;
import java.util.List;
public interface Service<T, K> {
    void create(T entity);
    T read(K id);
    List<T> readAll();
    void update(T entity);
    void delete(K id);
}
