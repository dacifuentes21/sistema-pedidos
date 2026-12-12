package edu.ucab.app.repository;

import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.model.Identificable;

import java.util.List;

public interface IRepositorio<T extends Identificable> {
    void guardar(T elemento) throws IdDuplicadoException;
    T buscar(String id);
    boolean existe(String id);
    List<T> listar();
}
