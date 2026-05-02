package org.example.dao;

import org.example.model.Vehiculos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculosDAOImpl implements VehiculosDAO {

    private final Connection connection;

    public VehiculosDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Vehiculos v) {
        String sql = "INSERT INTO Vehiculos (ClienteID, Marca, Modelo, Placa, Color, Tipo) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, v.getClienteID());
            stmt.setString(2, v.getMarca());
            stmt.setString(3, v.getModelo());
            stmt.setString(4, v.getPlaca());
            stmt.setString(5, v.getColor());
            stmt.setString(6, v.getTipo());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Vehiculos leer(int id) {
        String sql = "SELECT * FROM Vehiculos WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Vehiculos(
                        rs.getInt("Id"),
                        rs.getInt("ClienteID"),
                        rs.getString("Marca"),
                        rs.getString("Modelo"),
                        rs.getString("Placa"),
                        rs.getString("Color"),
                        rs.getString("Tipo")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Vehiculos v) {
        String sql = "UPDATE Vehiculos SET ClienteID=?, Marca=?, Modelo=?, Placa=?, Color=?, Tipo=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, v.getClienteID());
            stmt.setString(2, v.getMarca());
            stmt.setString(3, v.getModelo());
            stmt.setString(4, v.getPlaca());
            stmt.setString(5, v.getColor());
            stmt.setString(6, v.getTipo());
            stmt.setInt(7, v.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Vehiculos WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Vehiculos> listar() {
        List<Vehiculos> lista = new ArrayList<>();
        String sql = "SELECT * FROM Vehiculos";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Vehiculos(
                        rs.getInt("Id"),
                        rs.getInt("ClienteID"),
                        rs.getString("Marca"),
                        rs.getString("Modelo"),
                        rs.getString("Placa"),
                        rs.getString("Color"),
                        rs.getString("Tipo")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}