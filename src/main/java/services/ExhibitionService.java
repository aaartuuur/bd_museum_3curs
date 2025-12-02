package services;

import models.Exhibition;
import repositories.jdbc.ExhibitionRepositoryJDBC;

import java.util.ArrayList;

public class ExhibitionService {
    private ExhibitionRepositoryJDBC repository;

    public ExhibitionService(ExhibitionRepositoryJDBC repository) {
        this.repository = repository;
    }

    public Exhibition getById(Integer id) {
        return repository.getById(id);
    }

    public ArrayList<Exhibition> getAll() {
        return repository.getAll();
    }

    public void create(Exhibition exhibition) {
        repository.create(exhibition);
    }

    public void update(Exhibition exhibition) {
        repository.update(exhibition);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }
}