package model;

import java.util.ArrayList;
import java.util.List;

public class RepositorioImpl<T> implements Repositorio<T> {

    private List<T> lista = new ArrayList<>();

    @Override
    public void agregar(T elemento) {
        lista.add(elemento);
    }

    @Override
    public List<T> obtenerTodos() {
        return lista;
    }
}