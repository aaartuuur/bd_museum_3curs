package repositories;

import models.Hall;

import java.util.ArrayList;

public class HallRepository implements RepositoryInterface<Hall>{
    private ArrayList<Hall> halls;

    public HallRepository(ArrayList<Hall> halls) {
        this.halls = halls;
    }

    public Hall getById(Integer id) {
        for (Hall hall : halls) {
            if (hall.getId().equals(id)) {
                return hall;
            }
        }
        return null;
    }

    public ArrayList<Hall> getAll() {
        return new ArrayList<>(halls);
    }

    public void create(Hall hall) {
        halls.add(hall);
    }

    public void update(Hall updatedHall) {
        for (int i = 0; i < halls.size(); i++) {
            if (halls.get(i).getId().equals(updatedHall.getId())) {
                halls.set(i, updatedHall);
            }
        }
    }

    public void delete(Integer id) {
        for (Hall hall : halls) {
            if (hall.getId().equals(id)){
                halls.remove(hall);
                break;
            }
        }
    }

}
