package services;

import models.Hall;
import repositories.jdbc.HallRepositoryJDBC;

import java.util.ArrayList;

public class HallService {
    private HallRepositoryJDBC repository;

    public HallService(HallRepositoryJDBC repository) {
        this.repository = repository;;
    }

    public Hall getById(Integer id) {
        return repository.getById(id);
    }

    public ArrayList<Hall> getAll() {
        return repository.getAll();
    }

    public void create(Hall hall) {
        repository.create(hall);
    }

    public void update(Hall hall) {
         repository.update(hall);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }
}
