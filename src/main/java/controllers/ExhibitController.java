package controllers;

import models.Exhibit;
import services.ExhibitService;
import java.util.ArrayList;

public class ExhibitController implements ControllerInterface<Exhibit> {
    private ExhibitService exhibitService;

    public ExhibitController(ExhibitService exhibitService) {
        this.exhibitService = exhibitService;
    }

    @Override
    public Exhibit getById(Integer id) {
        return exhibitService.getById(id);
    }

    @Override
    public ArrayList<Exhibit> getAll() {
        return exhibitService.getAll();
    }

    @Override
    public void create(Exhibit exhibit) {
        exhibitService.create(exhibit);
    }

    @Override
    public void update(Exhibit updatedExhibit) {
        exhibitService.update(updatedExhibit);
    }

    @Override
    public void delete(Integer id) {
        exhibitService.delete(id);
    }
}