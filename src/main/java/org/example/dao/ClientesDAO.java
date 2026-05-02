package org.example.dao;
import java.util.List;
import org.example.model.Clientes;

public interface ClientesDAO {
    void crear(Clientes clientes);
    Clientes leer(int Id);
    void actualizar(Clientes clientes);
    void eliminar(int Id);
    List<Clientes> listar();
}