package edu.ucab.app.console;

import edu.ucab.app.exception.NegocioException;
import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.IModalidadEntrega;
import edu.ucab.app.model.LineaPedido;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.service.CatalogoModalidades;
import edu.ucab.app.service.ClienteService;
import edu.ucab.app.service.PedidoService;
import edu.ucab.app.service.ProductoService;

import java.util.List;
import java.util.Scanner;

public class MenuConsola {
    private ClienteService clienteService;
    private ProductoService productoService;
    private PedidoService pedidoService;
    private CatalogoModalidades catalogo;
    private Scanner sc;

    public MenuConsola(ClienteService clienteService, ProductoService productoService,
                       PedidoService pedidoService, CatalogoModalidades catalogo) {
        this.clienteService = clienteService;
        this.productoService = productoService;
        this.pedidoService = pedidoService;
        this.catalogo = catalogo;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("=== SISTEMA DE GESTIÓN DE PEDIDOS Y ENTREGAS ===");
        boolean salir = false;
        while (!salir) {
            System.out.println("\n1. Clientes");
            System.out.println("2. Productos");
            System.out.println("3. Pedidos");
            System.out.println("4. Consultas");
            System.out.println("5. Salir");
            String opcion = leer("Opción: ");
            try {
                switch (opcion) {
                    case "1": menuClientes(); break;
                    case "2": menuProductos(); break;
                    case "3": menuPedidos(); break;
                    case "4": menuConsultas(); break;
                    case "5": salir = true; break;
                    default: System.out.println("Opción no válida");
                }
            } catch (NegocioException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: debe escribir un número válido");
            }
        }
        System.out.println("Hasta luego.");
    }

    private void menuClientes() throws NegocioException {
        System.out.println("\n-- Clientes --");
        System.out.println("1. Registrar cliente");
        System.out.println("2. Listar clientes");
        String opcion = leer("Opción: ");
        if (opcion.equals("1")) {
            String id = leer("Cédula o identificador: ");
            String nombre = leer("Nombre: ");
            String telefono = leer("Teléfono: ");
            Cliente c = clienteService.registrar(id, nombre, telefono);
            System.out.println("Cliente registrado.");
            mostrarCliente(c);
        } else if (opcion.equals("2")) {
            mostrarClientes(clienteService.listar());
        } else {
            System.out.println("Opción no válida");
        }
    }

    private void menuProductos() throws NegocioException {
        System.out.println("\n-- Productos --");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        String opcion = leer("Opción: ");
        if (opcion.equals("1")) {
            String id = leer("Código: ");
            String descripcion = leer("Descripción: ");
            double precio = Double.parseDouble(leer("Precio: ").replace(",", "."));
            Producto p = productoService.registrar(id, descripcion, precio);
            System.out.println("Producto registrado.");
            mostrarProducto(p);
        } else if (opcion.equals("2")) {
            mostrarProductos(productoService.listar());
        } else {
            System.out.println("Opción no válida");
        }
    }

    private void menuPedidos() throws NegocioException {
        System.out.println("\n-- Pedidos --");
        System.out.println("1. Crear pedido");
        System.out.println("2. Agregar producto");
        System.out.println("3. Eliminar producto");
        System.out.println("4. Seleccionar modalidad de entrega");
        System.out.println("5. Confirmar pedido");
        System.out.println("6. Procesar pedido");
        System.out.println("7. Cancelar pedido");
        String opcion = leer("Opción: ");
        switch (opcion) {
            case "1": {
                Pedido p = pedidoService.crearPedido(leer("Identificador del cliente: "));
                System.out.println("Pedido creado: " + p.getId() + " (estado " + p.getEstado() + ")");
                break;
            }
            case "2": {
                String idPedido = leer("Pedido: ");
                String idProducto = leer("Producto: ");
                int cantidad = Integer.parseInt(leer("Cantidad: "));
                pedidoService.agregarProducto(idPedido, idProducto, cantidad);
                mostrarPedido(pedidoService.buscar(idPedido));
                break;
            }
            case "3": {
                String idPedido = leer("Pedido: ");
                pedidoService.eliminarProducto(idPedido, leer("Producto a retirar: "));
                mostrarPedido(pedidoService.buscar(idPedido));
                break;
            }
            case "4": {
                String idPedido = leer("Pedido: ");
                for (IModalidadEntrega m : catalogo.listar()) {
                    System.out.println("   " + m.getCodigo() + " - " + m.getNombre());
                }
                pedidoService.seleccionarModalidad(idPedido, leer("Código de la modalidad: "));
                mostrarPedido(pedidoService.buscar(idPedido));
                break;
            }
            case "5": {
                String idPedido = leer("Pedido: ");
                pedidoService.confirmar(idPedido);
                System.out.println("Pedido " + idPedido + " confirmado");
                break;
            }
            case "6": {
                String idPedido = leer("Pedido: ");
                pedidoService.procesar(idPedido);
                System.out.println("Pedido " + idPedido + " procesado");
                break;
            }
            case "7": {
                String idPedido = leer("Pedido: ");
                pedidoService.cancelar(idPedido);
                System.out.println("Pedido " + idPedido + " cancelado");
                break;
            }
            default:
                System.out.println("Opción no válida");
        }
    }

    private void menuConsultas() throws NegocioException {
        System.out.println("\n-- Consultas --");
        System.out.println("1. Pedido por identificador");
        System.out.println("2. Todos los pedidos");
        System.out.println("3. Pedidos de un cliente");
        System.out.println("4. Pedidos por estado");
        String opcion = leer("Opción: ");
        switch (opcion) {
            case "1": mostrarPedido(pedidoService.buscar(leer("Pedido: "))); break;
            case "2": mostrarPedidos(pedidoService.listar()); break;
            case "3": mostrarPedidos(pedidoService.listarPorCliente(leer("Identificador del cliente: "))); break;
            case "4": mostrarPedidos(pedidoService.listarPorEstado(
                    leer("Estado (CREADO, CONFIRMADO, PROCESADO, CANCELADO): "))); break;
            default: System.out.println("Opción no válida");
        }
    }

    private void mostrarCliente(Cliente c) {
        System.out.println("Cliente " + c.getId() + ": " + c.getNombre() + " - Tel: " + c.getTelefono());
    }

    private void mostrarProducto(Producto p) {
        System.out.printf("Producto %s: %s - Precio: %.2f%n", p.getId(), p.getDescripcion(), p.getPrecio());
    }

    private void mostrarPedido(Pedido p) {
        System.out.println("Pedido " + p.getId() + " | Cliente: " + p.getCliente().getNombre() + " | Estado: " + p.getEstado());
        if (p.estaVacio()) {
            System.out.println("   (sin productos)");
        }
        for (LineaPedido linea : p.getLineas()) {
            System.out.printf("   - %s x %d = %.2f%n", linea.getProducto().getDescripcion(),
                    linea.getCantidad(), linea.getSubtotal());
        }
        if (p.getModalidad() == null) {
            System.out.println("   Entrega: sin seleccionar");
        } else {
            System.out.println("   Entrega: " + p.getModalidad().getNombre());
        }
        System.out.printf("   Subtotal: %.2f | Entrega: %.2f | Total: %.2f%n",
                p.calcularSubtotal(), p.calcularCostoEntrega(), p.calcularTotal());
    }

    private void mostrarClientes(List<Cliente> clientes) {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        }
        for (Cliente c : clientes) {
            mostrarCliente(c);
        }
    }

    private void mostrarProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        }
        for (Producto p : productos) {
            mostrarProducto(p);
        }
    }

    private void mostrarPedidos(List<Pedido> pedidos) {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos.");
        }
        for (Pedido p : pedidos) {
            mostrarPedido(p);
        }
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        if (!sc.hasNextLine()) {
            return "5";
        }
        return sc.nextLine().trim();
    }
}
