package edu.ucab.app.model;

public abstract class ModalidadEntrega implements IModalidadEntrega {
    protected String codigo;
    protected String nombre;
    protected double costoFijo;

    public ModalidadEntrega(String codigo, String nombre, double costoFijo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.costoFijo = costoFijo;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public abstract double calcularCosto(double subtotal);
}
