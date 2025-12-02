package controllers;

import models.Exhibition;
import services.ExhibitionService;
import java.util.ArrayList;

public class ExhibitionController implements ControllerInterface<Exhibition> {
    private ExhibitionService exhibitionService;

    public ExhibitionController(ExhibitionService exhibitionService) {
        this.exhibitionService = exhibitionService;
    }

    @Override
    public Exhibition getById(Integer id) {
        return exhibitionService.getById(id);
    }

    @Override
    public ArrayList<Exhibition> getAll() {
        return exhibitionService.getAll();
    }

    @Override
    public void create(Exhibition exhibition) {
        exhibitionService.create(exhibition);
    }

    @Override
    public void update(Exhibition updatedExhibition) {
        exhibitionService.update(updatedExhibition);
    }

    @Override
    public void delete(Integer id) {
        exhibitionService.delete(id);
    }
}