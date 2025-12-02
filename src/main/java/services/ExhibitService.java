package services;

import models.Exhibit;
import repositories.jdbc.ExhibitRepositoryJDBC;

import java.util.ArrayList;

public class ExhibitService {
    private ExhibitRepositoryJDBC repository;

    public ExhibitService(ExhibitRepositoryJDBC repository) {
        this.repository = repository;
    }

    public Exhibit getById(Integer id) {
        return repository.getById(id);
    }

    public ArrayList<Exhibit> getAll() {
        return repository.getAll();
    }

    public void create(Exhibit exhibit) {
        repository.create(exhibit);
    }

    public void update(Exhibit exhibit) {
        repository.update(exhibit);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }
}