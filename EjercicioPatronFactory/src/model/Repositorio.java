package model;

import java.util.List;

public interface Repositorio<T> {

    void agregar(T elemento);

    List<T> obtenerTodos();
}