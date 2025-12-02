package repositories;

import java.util.ArrayList;

public interface RepositoryInterface<T> {
    T getById(Integer id);
    ArrayList<T> getAll();
    void create(T object);

    void update(T object);

    void delete(Integer id);
}
