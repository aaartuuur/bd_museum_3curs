package controllers;

import models.Hall;
import services.HallService;

import java.util.ArrayList;

public class HallController implements ControllerInterface<Hall> {
    private HallService hallService;

    public HallController(HallService hallService){
        this.hallService = hallService;
    }

    @Override
    public Hall getById(Integer id){
        return hallService.getById(id);
    }

    @Override
    public ArrayList<Hall> getAll(){
        return hallService.getAll();
    }

    @Override
    public void create(Hall hall){
        hallService.create(hall);
    }

    @Override
    public void update(Hall updatedHall){
        hallService.update(updatedHall);
    }

    @Override
    public void delete(Integer id){
        hallService.delete(id);
    }
}