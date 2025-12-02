package repositories;

import models.Exhibit;
import java.util.ArrayList;
import java.util.Iterator;

public class ExhibitRepository implements RepositoryInterface<Exhibit> {
    private ArrayList<Exhibit> exhibits;

    public ExhibitRepository(ArrayList<Exhibit> exhibits) {
        this.exhibits = exhibits;
    }

    @Override
    public Exhibit getById(Integer id) {
        for (Exhibit exhibit : exhibits) {
            if (exhibit.getId().equals(id)) {
                return exhibit;
            }
        }
        return null;
    }

    @Override
    public ArrayList<Exhibit> getAll() {
        return new ArrayList<>(exhibits);
    }

    @Override
    public void create(Exhibit exhibit) {
        exhibits.add(exhibit);
    }

    @Override
    public void update(Exhibit updatedExhibit) {
        for (int i = 0; i < exhibits.size(); i++) {
            if (exhibits.get(i).getId().equals(updatedExhibit.getId())) {
                exhibits.set(i, updatedExhibit);
                return;
            }
        }
    }

    @Override
    public void delete(Integer id) {
        Iterator<Exhibit> iterator = exhibits.iterator();
        while (iterator.hasNext()) {
            Exhibit exhibit = iterator.next();
            if (exhibit.getId().equals(id)) {
                iterator.remove();
                return;
            }
        }
    }
}