classDiagram
    class Exception
    class NegocioException {
        +NegocioException(String mensaje)
    }
    Exception <|-- NegocioException
    NegocioException <|-- ElementoNoEncontradoException
    NegocioException <|-- IdDuplicadoException
    NegocioException <|-- DatoInvalidoException
    NegocioException <|-- ProductoRepetidoException
    NegocioException <|-- PedidoVacioException
    NegocioException <|-- OperacionNoPermitidaException
