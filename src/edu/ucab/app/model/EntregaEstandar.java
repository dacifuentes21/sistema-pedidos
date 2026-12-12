package edu.ucab.app.model;

public class EntregaEstandar extends ModalidadEntrega {
    public EntregaEstandar() {
        super("ESTANDAR", "Entrega estándar", 5.0);
    }

    @Override
    public double calcularCosto(double subtotal) {
        return costoFijo;
    }
}
