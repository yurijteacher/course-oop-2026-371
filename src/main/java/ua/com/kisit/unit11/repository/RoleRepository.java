package ua.com.kisit.unit11.repository;

import ua.com.kisit.unit11.enity.Roles;

import java.util.List;

public class RoleRepository implements GeneralDao<Roles>{
    @Override
    public List<Roles> findAll() {
        return List.of();
    }

    @Override
    public Roles findById(Long id) {
        return null;
    }

    @Override
    public void save(Roles obj) {

    }

    @Override
    public void update(Roles obj) {

    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public void deleteAll() {

    }
}
