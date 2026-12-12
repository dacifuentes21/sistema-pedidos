package edu.ucab.app.service;

import edu.ucab.app.exception.ElementoNoEncontradoException;
import edu.ucab.app.model.EntregaEstandar;
import edu.ucab.app.model.EntregaExpress;
import edu.ucab.app.model.IModalidadEntrega;
import edu.ucab.app.model.RetiroEnEstablecimiento;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CatalogoModalidades {
    private Map<String, IModalidadEntrega> modalidades;

    public CatalogoModalidades() {
        modalidades = new LinkedHashMap<>();
        registrar(new RetiroEnEstablecimiento());
        registrar(new EntregaEstandar());
        registrar(new EntregaExpress());
    }

    public void registrar(IModalidadEntrega modalidad) {
        modalidades.put(modalidad.getCodigo(), modalidad);
    }

    public IModalidadEntrega buscar(String codigo) throws ElementoNoEncontradoException {
        IModalidadEntrega modalidad = modalidades.get(codigo.toUpperCase());
        if (modalidad == null) {
            throw new ElementoNoEncontradoException("Modalidad de entrega no reconocida: " + codigo);
        }
        return modalidad;
    }

    public List<IModalidadEntrega> listar() {
        return new ArrayList<>(modalidades.values());
    }
}
