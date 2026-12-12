package edu.ucab.app.model;

public interface IModalidadEntrega {
    String getCodigo();
    String getNombre();
    double calcularCosto(double subtotal);
}
