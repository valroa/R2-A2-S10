package org.example.dao;

import org.example.model.Servicios;
import java.util.List;

public interface ServiciosDAO {
    void crear(Servicios servicio);
    Servicios leer(int id);
    void actualizar(Servicios servicio);
    void eliminar(int id);
    List<Servicios> listar();
}