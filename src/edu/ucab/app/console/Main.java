package edu.ucab.app.console;

import edu.ucab.app.model.Cliente;
import edu.ucab.app.model.Pedido;
import edu.ucab.app.model.Producto;
import edu.ucab.app.repository.RepositorioMemoria;
import edu.ucab.app.service.CatalogoModalidades;
import edu.ucab.app.service.ClienteService;
import edu.ucab.app.service.PedidoService;
import edu.ucab.app.service.ProductoService;

public class Main {
    public static void main(String[] args) {
        ClienteService clienteService = new ClienteService(new RepositorioMemoria<Cliente>());
        ProductoService productoService = new ProductoService(new RepositorioMemoria<Producto>());
        CatalogoModalidades catalogo = new CatalogoModalidades();
        PedidoService pedidoService = new PedidoService(new RepositorioMemoria<Pedido>(),
                clienteService, productoService, catalogo);

        MenuConsola menu = new MenuConsola(clienteService, productoService, pedidoService, catalogo);
        menu.iniciar();
    }
}
