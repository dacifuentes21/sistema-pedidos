package edu.ucab.app.service;

import edu.ucab.app.exception.DatoInvalidoException;
import edu.ucab.app.exception.ElementoNoEncontradoException;
import edu.ucab.app.exception.IdDuplicadoException;
import edu.ucab.app.exception.OperacionNoPermitidaException;
import edu.ucab.app.exception.PedidoVacioException;
import edu.ucab.app.exception.ProductoRepetidoException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.IModalidadEntrega;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.IRepositorio;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {
    private IRepositorio<Pedido> repositorio;
    private ClienteService clienteService;
    private ProductoService productoService;
    private CatalogoModalidades catalogo;
    private int contador;

    public PedidoService(IRepositorio<Pedido> repositorio, ClienteService clienteService,
                         ProductoService productoService, CatalogoModalidades catalogo) {
        this.repositorio = repositorio;
        this.clienteService = clienteService;
        this.productoService = productoService;
        this.catalogo = catalogo;
        this.contador = 0;
    }

    public Pedido crearPedido(String idCliente) throws ElementoNoEncontradoException, IdDuplicadoException {
        Cliente cliente = clienteService.buscar(idCliente);
        contador++;
        Pedido pedido = new Pedido("P-" + contador, cliente);
        repositorio.guardar(pedido);
        return pedido;
    }

    public Pedido buscar(String idPedido) throws ElementoNoEncontradoException {
        Pedido pedido = repositorio.buscar(idPedido);
        if (pedido == null) {
            throw new ElementoNoEncontradoException("No existe un pedido con identificador " + idPedido);
        }
        return pedido;
    }

    public void agregarProducto(String idPedido, String idProducto, int cantidad)
            throws ElementoNoEncontradoException, OperacionNoPermitidaException,
                   DatoInvalidoException, ProductoRepetidoException {
        Pedido pedido = buscar(idPedido);
        Producto producto = productoService.buscar(idProducto);
        pedido.agregarProducto(producto, cantidad);
    }

    public void eliminarProducto(String idPedido, String idProducto)
            throws ElementoNoEncontradoException, OperacionNoPermitidaException {
        buscar(idPedido).eliminarProducto(idProducto);
    }

    public void seleccionarModalidad(String idPedido, String codigoModalidad)
            throws ElementoNoEncontradoException, OperacionNoPermitidaException {
        Pedido pedido = buscar(idPedido);
        IModalidadEntrega modalidad = catalogo.buscar(codigoModalidad);
        pedido.setModalidad(modalidad);
    }

    public void confirmar(String idPedido)
            throws ElementoNoEncontradoException, OperacionNoPermitidaException, PedidoVacioException {
        buscar(idPedido).confirmar();
    }

    public void procesar(String idPedido) throws ElementoNoEncontradoException, OperacionNoPermitidaException {
        buscar(idPedido).procesar();
    }

    public void cancelar(String idPedido) throws ElementoNoEncontradoException, OperacionNoPermitidaException {
        buscar(idPedido).cancelar();
    }

    public List<Pedido> listar() {
        return repositorio.listar();
    }

    public List<Pedido> listarPorCliente(String idCliente) throws ElementoNoEncontradoException {
        clienteService.buscar(idCliente);
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido pedido : repositorio.listar()) {
            if (pedido.getCliente().getId().equals(idCliente)) {
                resultado.add(pedido);
            }
        }
        return resultado;
    }

    public List<Pedido> listarPorEstado(String estado) throws DatoInvalidoException {
        String buscado = estado.toUpperCase();
        if (!buscado.equals(Pedido.CREADO) && !buscado.equals(Pedido.CONFIRMADO)
                && !buscado.equals(Pedido.PROCESADO) && !buscado.equals(Pedido.CANCELADO)) {
            throw new DatoInvalidoException("Estado no válido: " + estado);
        }
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido pedido : repositorio.listar()) {
            if (pedido.getEstado().equals(buscado)) {
                resultado.add(pedido);
            }
        }
        return resultado;
    }
}
