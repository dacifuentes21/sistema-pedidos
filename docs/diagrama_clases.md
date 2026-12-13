classDiagram

    class Identificable {
        <<interface>>
        +String getId()
    }

    class Cliente {
        -String id
        -String nombre
        -String telefono
        +Cliente(String id, String nombre, String telefono)
    }

    class Producto {
        -String id
        -String descripcion
        -double precio
        +Producto(String id, String descripcion, double precio)
    }

    class LineaPedido {
        -Producto producto
        -int cantidad
        +double getSubtotal()
    }

    class Pedido {
        +String CREADO$
        +String CONFIRMADO$
        +String PROCESADO$
        +String CANCELADO$
        -String id
        -String estado
        +void agregarProducto(Producto producto, int cantidad)
        +void eliminarProducto(String idProducto)
        +void setModalidad(IModalidadEntrega modalidad)
        +double calcularSubtotal()
        +double calcularCostoEntrega()
        +double calcularTotal()
        +void confirmar()
        +void procesar()
        +void cancelar()
    }

    class IModalidadEntrega {
        <<interface>>
        +String getCodigo()
        +String getNombre()
        +double calcularCosto(double subtotal)
    }

    class ModalidadEntrega {
        <<abstract>>
        #String codigo
        #String nombre
        #double costoFijo
        +double calcularCosto(double subtotal)*
    }

    class RetiroEnEstablecimiento {
        +double calcularCosto(double subtotal)
    }

    class EntregaEstandar {
        +double calcularCosto(double subtotal)
    }

    class EntregaExpress {
        -double RECARGO$
        +double calcularCosto(double subtotal)
    }

    class IRepositorio~T~ {
        <<interface>>
        +void guardar(T elemento)
        +T buscar(String id)
        +boolean existe(String id)
        +List~T~ listar()
    }

    class RepositorioMemoria~T~ {
        -Map~String, T~ datos
    }

    class ClienteService {
        +Cliente registrar(String id, String nombre, String telefono)
        +Cliente buscar(String id)
        +List~Cliente~ listar()
    }

    class ProductoService {
        +Producto registrar(String id, String descripcion, double precio)
        +Producto buscar(String id)
        +List~Producto~ listar()
    }

    class CatalogoModalidades {
        -Map~String, IModalidadEntrega~ modalidades
        +void registrar(IModalidadEntrega modalidad)
        +IModalidadEntrega buscar(String codigo)
        +List~IModalidadEntrega~ listar()
    }

    class PedidoService {
        -int contador
        +Pedido crearPedido(String idCliente)
        +void agregarProducto(String idPedido, String idProducto, int cantidad)
        +void eliminarProducto(String idPedido, String idProducto)
        +void seleccionarModalidad(String idPedido, String codigo)
        +void confirmar(String idPedido)
        +void procesar(String idPedido)
        +void cancelar(String idPedido)
        +List~Pedido~ listarPorCliente(String idCliente)
        +List~Pedido~ listarPorEstado(String estado)
    }

    class MenuConsola {
        -Scanner sc
        +void iniciar()
    }

    class Main {
        +main(String[] args)$
    }

    class NegocioException {
        +NegocioException(String mensaje)
    }

    Identificable <|.. Cliente
    Identificable <|.. Producto
    Identificable <|.. Pedido
    IModalidadEntrega <|.. ModalidadEntrega
    ModalidadEntrega <|-- RetiroEnEstablecimiento
    ModalidadEntrega <|-- EntregaEstandar
    ModalidadEntrega <|-- EntregaExpress
    IRepositorio <|.. RepositorioMemoria

    Pedido "*" --> "1" Cliente : cliente
    Pedido "1" *-- "0..*" LineaPedido : lineas
    LineaPedido "*" --> "1" Producto : producto
    Pedido "*" --> "0..1" IModalidadEntrega : modalidad

    ClienteService --> IRepositorio : usa
    ProductoService --> IRepositorio : usa
    PedidoService --> IRepositorio : usa
    PedidoService --> ClienteService
    PedidoService --> ProductoService
    PedidoService --> CatalogoModalidades
    CatalogoModalidades o-- IModalidadEntrega
    MenuConsola --> ClienteService
    MenuConsola --> ProductoService
    MenuConsola --> PedidoService
    Main ..> MenuConsola : crea
    Pedido ..> NegocioException : lanza
