package edu.ucab.app.model;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.ElementoNoEncontradoException;
import edu.ucab.app.exception.OperacionNoPermitidaException;
import edu.ucab.app.exception.PedidoVacioException;
import edu.ucab.app.exception.ProductoRepetidoException;

import java.util.ArrayList;
import java.util.List;

public class Pedido implements Identificable {
    public static final String CREADO = "CREADO";
    public static final String CONFIRMADO = "CONFIRMADO";
    public static final String PROCESADO = "PROCESADO";
    public static final String CANCELADO = "CANCELADO";

    private String id;
    private Cliente cliente;
    private List<LineaPedido> lineas;
    private IModalidadEntrega modalidad;
    private String estado;

    public Pedido(String id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.lineas = new ArrayList<>();
        this.modalidad = null;
        this.estado = CREADO;
    }

    @Override
    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getEstado() {
        return estado;
    }

    public IModalidadEntrega getModalidad() {
        return modalidad;
    }

    public List<LineaPedido> getLineas() {
        return new ArrayList<>(lineas);
    }

    public boolean estaVacio() {
        return lineas.isEmpty();
    }

    private void validarModificable() throws OperacionNoPermitidaException {
        if (!estado.equals(CREADO)) {
            throw new OperacionNoPermitidaException(
                    "El pedido " + id + " está " + estado + " y ya no se puede modificar");
        }
    }

    public boolean contieneProducto(String idProducto) {
        return buscarLinea(idProducto) != null;
    }

    private LineaPedido buscarLinea(String idProducto) {
        for (LineaPedido linea : lineas) {
            if (linea.getProducto().getId().equals(idProducto)) {
                return linea;
            }
        }
        return null;
    }

    public void agregarProducto(Producto producto, int cantidad)
            throws OperacionNoPermitidaException, DatoInvalidoException, ProductoRepetidoException {
        validarModificable();
        if (cantidad <= 0) {
            throw new DatoInvalidoException("La cantidad debe ser mayor que cero");
        }
        if (contieneProducto(producto.getId())) {
            throw new ProductoRepetidoException(
                    "El producto " + producto.getId() + " ya está en el pedido " + id);
        }
        lineas.add(new LineaPedido(producto, cantidad));
    }

    public void eliminarProducto(String idProducto)
            throws OperacionNoPermitidaException, ElementoNoEncontradoException {
        validarModificable();
        LineaPedido linea = buscarLinea(idProducto);
        if (linea == null) {
            throw new ElementoNoEncontradoException(
                    "El producto " + idProducto + " no está en el pedido " + id);
        }
        lineas.remove(linea);
    }

    public void setModalidad(IModalidadEntrega modalidad) throws OperacionNoPermitidaException {
        validarModificable();
        this.modalidad = modalidad;
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (LineaPedido linea : lineas) {
            subtotal += linea.getSubtotal();
        }
        return subtotal;
    }

    public double calcularCostoEntrega() {
        if (modalidad == null) {
            return 0;
        }
        return modalidad.calcularCosto(calcularSubtotal());
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularCostoEntrega();
    }

    public void confirmar() throws OperacionNoPermitidaException, PedidoVacioException {
        if (!estado.equals(CREADO)) {
            throw new OperacionNoPermitidaException(
                    "Solo se puede confirmar un pedido CREADO; el pedido " + id + " está " + estado);
        }
        if (estaVacio()) {
            throw new PedidoVacioException("El pedido " + id + " está vacío y no se puede confirmar");
        }
        if (modalidad == null) {
            throw new OperacionNoPermitidaException(
                    "El pedido " + id + " no tiene modalidad de entrega seleccionada");
        }
        estado = CONFIRMADO;
    }

    public void procesar() throws OperacionNoPermitidaException {
        if (!estado.equals(CONFIRMADO)) {
            throw new OperacionNoPermitidaException(
                    "Solo se puede procesar un pedido CONFIRMADO; el pedido " + id + " está " + estado);
        }
        estado = PROCESADO;
    }

    public void cancelar() throws OperacionNoPermitidaException {
        if (!estado.equals(CREADO)) {
            throw new OperacionNoPermitidaException(
                    "Solo se puede cancelar un pedido CREADO; el pedido " + id + " está " + estado);
        }
        estado = CANCELADO;
    }
}
