package ua.com.kisit.unit11.repository;

import java.util.List;

public interface GeneralDao<T> {

    List<T> findAll();
    T findById(Long id);
    void save(T obj);
    void update(T obj);
    void deleteById(Long id);
    void deleteAll();

}
