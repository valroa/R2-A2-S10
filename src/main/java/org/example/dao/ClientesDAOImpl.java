package org.example.dao;
import org.example.model.Clientes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientesDAOImpl implements org.example.dao.ClientesDAO {
    private final Connection connection;

    // Constructor que recibe la conexión como parámetro
    public ClientesDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override

    public void crear(Clientes clientes) {
        String sql = "INSERT INTO Clientes (Nombre, Apellido, Telefono, Email, Direccion) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, clientes.getNombre());
            statement.setString(2, clientes.getApellido());
            statement.setString(3, clientes.getTelefono());
            statement.setString(4, clientes.getEmail());
            statement.setString(5, clientes.getDireccion());
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public Clientes leer(int Id) {
        String sql = "SELECT * FROM Clientes WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, Id);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return new Clientes(
                        resultSet.getInt("Id"),
                        resultSet.getString("Nombre"),
                        resultSet.getString("Apellido"),
                        resultSet.getString("Telefono"),
                        resultSet.getString("Email"),
                        resultSet.getString("Direccion")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Clientes clientes) {
        String sql = "UPDATE Clientes SET Nombre=?, Apellido=?, Telefono=?, Email=?, Direccion=? WHERE id=?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, clientes.getNombre());
            statement.setString(2, clientes.getApellido());
            statement.setString(3, clientes.getTelefono());
            statement.setString(4, clientes.getEmail());
            statement.setString(5, clientes.getDireccion());
            statement.setInt(6, clientes.getId());


            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int Id) {
        String sql = "DELETE FROM Clientes WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, Id);
            statement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Clientes> listar() {
        List<Clientes>lista = new ArrayList<>();
        String sql = "SELECT * FROM Clientes";
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                lista.add(new Clientes(
                        resultSet.getInt("Id"),
                        resultSet.getString("Nombre"),
                        resultSet.getString("Apellido"),
                        resultSet.getString("Telefono"),
                        resultSet.getString("Email"),
                        resultSet.getString("Direccion")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
