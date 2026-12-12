package edu.ucab.app.repository;

import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.model.Identificable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RepositorioMemoria<T extends Identificable> implements IRepositorio<T> {
    private Map<String, T> datos;

    public RepositorioMemoria() {
        this.datos = new LinkedHashMap<>();
    }

    @Override
    public void guardar(T elemento) throws IdDuplicadoException {
        if (existe(elemento.getId())) {
            throw new IdDuplicadoException("Ya existe un registro con el identificador " + elemento.getId());
        }
        datos.put(elemento.getId(), elemento);
    }

    @Override
    public T buscar(String id) {
        return datos.get(id);
    }

    @Override
    public boolean existe(String id) {
        return datos.containsKey(id);
    }

    @Override
    public List<T> listar() {
        return new ArrayList<>(datos.values());
    }
}
