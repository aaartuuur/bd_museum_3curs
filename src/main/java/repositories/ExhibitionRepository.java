package repositories;

import models.Exhibition;
import java.util.ArrayList;
import java.util.Iterator;

public class ExhibitionRepository implements RepositoryInterface<Exhibition> {
    private ArrayList<Exhibition> exhibitions;

    public ExhibitionRepository(ArrayList<Exhibition> exhibitions) {
        this.exhibitions = exhibitions;
    }

    @Override
    public Exhibition getById(Integer id) {
        for (Exhibition exhibition : exhibitions) {
            if (exhibition.getId().equals(id)) {
                return exhibition;
            }
        }
        return null;
    }

    @Override
    public ArrayList<Exhibition> getAll() {
        return new ArrayList<>(exhibitions);
    }

    @Override
    public void create(Exhibition exhibition) {
        exhibitions.add(exhibition);
    }

    @Override
    public void update(Exhibition updatedExhibition) {
        for (int i = 0; i < exhibitions.size(); i++) {
            if (exhibitions.get(i).getId().equals(updatedExhibition.getId())) {
                exhibitions.set(i, updatedExhibition);
                return;
            }
        }
    }

    @Override
    public void delete(Integer id) {
        Iterator<Exhibition> iterator = exhibitions.iterator();
        while (iterator.hasNext()) {
            Exhibition exhibition = iterator.next();
            if (exhibition.getId().equals(id)) {
                iterator.remove();
                return;
            }
        }
    }
}