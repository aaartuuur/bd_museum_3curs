package services;

import models.ExhibitParticipation;
import repositories.jdbc.ExhibitParticipationRepositoryJDBC;

import java.util.ArrayList;

public class ExhibitParticipationService {
    private ExhibitParticipationRepositoryJDBC repository;

    public ExhibitParticipationService(ExhibitParticipationRepositoryJDBC repository) {
        this.repository = repository;
    }

    public ExhibitParticipation getById(Integer id) {
        return repository.getById(id);
    }

    public ArrayList<ExhibitParticipation> getAll() {
        return repository.getAll();
    }

    public void create(ExhibitParticipation participation) {
        repository.create(participation);
    }

    public void update(ExhibitParticipation participation) {
        repository.update(participation);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }
}