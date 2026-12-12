package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.ElementoNoEncontradoException;
import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.IRepositorio;

import java.util.List;

public class ProductoService {
    private IRepositorio<Producto> repositorio;

    public ProductoService(IRepositorio<Producto> repositorio) {
        this.repositorio = repositorio;
    }

    public Producto registrar(String id, String descripcion, double precio)
            throws DatoInvalidoException, IdDuplicadoException {
        if (id == null || id.isBlank()) {
            throw new DatoInvalidoException("El identificador del producto no puede estar vacío");
        }
        if (descripcion == null || descripcion.isBlank()) {
            throw new DatoInvalidoException("La descripción del producto no puede estar vacía");
        }
        if (Double.isNaN(precio) || Double.isInfinite(precio) || precio <= 0) {
            throw new DatoInvalidoException("El precio debe ser un número mayor que cero");
        }
        Producto producto = new Producto(id.trim(), descripcion.trim(), precio);
        repositorio.guardar(producto);
        return producto;
    }

    public Producto buscar(String id) throws ElementoNoEncontradoException {
        Producto producto = repositorio.buscar(id);
        if (producto == null) {
            throw new ElementoNoEncontradoException("No existe un producto con identificador " + id);
        }
        return producto;
    }

    public List<Producto> listar() {
        return repositorio.listar();
    }
}
