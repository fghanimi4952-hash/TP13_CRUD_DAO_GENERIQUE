package ma.projet.dao;

import ma.projet.bean.Identifiable;
import java.util.List;

/**
 * Interface CRUD générique sur T, qui doit exposer getId().
 */
public interface Dao<T extends Identifiable> {
    void create(T obj);            // INSERT
    T update(T obj);               // UPDATE
    boolean delete(int id);        // DELETE
    T findById(int id);            // SELECT by ID
    List<T> findAll();             // SELECT all
}
