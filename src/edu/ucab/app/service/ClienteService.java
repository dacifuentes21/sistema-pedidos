package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.ElementoNoEncontradoException;
import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.repository.IRepositorio;

import java.util.List;

public class ClienteService {
    private IRepositorio<Cliente> repositorio;

    public ClienteService(IRepositorio<Cliente> repositorio) {
        this.repositorio = repositorio;
    }

    public Cliente registrar(String id, String nombre, String telefono)
            throws DatoInvalidoException, IdDuplicadoException {
        if (id == null || id.isBlank()) {
            throw new DatoInvalidoException("El identificador del cliente no puede estar vacío");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new DatoInvalidoException("El nombre del cliente no puede estar vacío");
        }
        Cliente cliente = new Cliente(id.trim(), nombre.trim(), telefono);
        repositorio.guardar(cliente);
        return cliente;
    }

    public Cliente buscar(String id) throws ElementoNoEncontradoException {
        Cliente cliente = repositorio.buscar(id);
        if (cliente == null) {
            throw new ElementoNoEncontradoException("No existe un cliente con identificador " + id);
        }
        return cliente;
    }

    public List<Cliente> listar() {
        return repositorio.listar();
    }
}
