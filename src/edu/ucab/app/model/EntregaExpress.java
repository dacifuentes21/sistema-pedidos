package edu.ucab.app.model;

public class EntregaExpress extends ModalidadEntrega {
    private static final double RECARGO = 0.05;

    public EntregaExpress() {
        super("EXPRESS", "Entrega express", 10.0);
    }

    @Override
    public double calcularCosto(double subtotal) {
        return costoFijo + subtotal * RECARGO;
    }
}
