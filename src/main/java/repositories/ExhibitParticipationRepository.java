package repositories;

import models.ExhibitParticipation;
import java.util.ArrayList;
import java.util.Iterator;

public class ExhibitParticipationRepository implements RepositoryInterface<ExhibitParticipation> {
    private ArrayList<ExhibitParticipation> participations;

    public ExhibitParticipationRepository(ArrayList<ExhibitParticipation> participations) {
        this.participations = participations;
    }

    @Override
    public ExhibitParticipation getById(Integer id) {
        for (ExhibitParticipation participation : participations) {
            if (participation.getId().equals(id)) {
                return participation;
            }
        }
        return null;
    }

    @Override
    public ArrayList<ExhibitParticipation> getAll() {
        return new ArrayList<>(participations);
    }

    @Override
    public void create(ExhibitParticipation participation) {
        participations.add(participation);
    }

    @Override
    public void update(ExhibitParticipation updatedParticipation) {
        for (int i = 0; i < participations.size(); i++) {
            if (participations.get(i).getId().equals(updatedParticipation.getId())) {
                participations.set(i, updatedParticipation);
                return;
            }
        }
    }

    @Override
    public void delete(Integer id) {
        Iterator<ExhibitParticipation> iterator = participations.iterator();
        while (iterator.hasNext()) {
            ExhibitParticipation participation = iterator.next();
            if (participation.getId().equals(id)) {
                iterator.remove();
                return;
            }
        }
    }
}