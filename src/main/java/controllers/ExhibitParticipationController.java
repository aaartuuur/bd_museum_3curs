package controllers;

import models.ExhibitParticipation;
import services.ExhibitParticipationService;
import java.util.ArrayList;

public class ExhibitParticipationController implements ControllerInterface<ExhibitParticipation> {
    private ExhibitParticipationService participationService;

    public ExhibitParticipationController(ExhibitParticipationService participationService) {
        this.participationService = participationService;
    }

    @Override
    public ExhibitParticipation getById(Integer id) {
        return participationService.getById(id);
    }

    @Override
    public ArrayList<ExhibitParticipation> getAll() {
        return participationService.getAll();
    }

    @Override
    public void create(ExhibitParticipation participation) {
        participationService.create(participation);
    }

    @Override
    public void update(ExhibitParticipation updatedParticipation) {
        participationService.update(updatedParticipation);
    }

    @Override
    public void delete(Integer id) {
        participationService.delete(id);
    }
}