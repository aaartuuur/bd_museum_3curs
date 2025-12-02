package controllers;

import java.util.ArrayList;

public interface ControllerInterface<T> {
    T getById(Integer id);
    ArrayList<T> getAll();
    void create(T object);

    void update(T object);

    void delete(Integer id);
}
