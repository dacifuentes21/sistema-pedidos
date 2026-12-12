package edu.ucab.app.model;

public class RetiroEnEstablecimiento extends ModalidadEntrega {
    public RetiroEnEstablecimiento() {
        super("RETIRO", "Retiro en establecimiento", 0.0);
    }

    @Override
    public double calcularCosto(double subtotal) {
        return costoFijo;
    }
}
