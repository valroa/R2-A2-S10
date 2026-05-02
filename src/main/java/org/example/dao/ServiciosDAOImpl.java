package org.example.dao;

import org.example.model.Servicios;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiciosDAOImpl implements ServiciosDAO {

    private final Connection connection;

    public ServiciosDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(Servicios s) {
        String sql = "INSERT INTO Servicios (Nombre, Precio) VALUES (?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, s.getNombre());
            stmt.setDouble(2, s.getPrecio());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Servicios leer(int id) {
        String sql = "SELECT * FROM Servicios WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Servicios(
                        rs.getInt("Id"),
                        rs.getString("Nombre"),
                        rs.getDouble("Precio")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Servicios s) {
        String sql = "UPDATE Servicios SET Nombre=?, Precio=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, s.getNombre());
            stmt.setDouble(2, s.getPrecio());
            stmt.setInt(3, s.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Servicios WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Servicios> listar() {
        List<Servicios> lista = new ArrayList<>();
        String sql = "SELECT * FROM Servicios";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Servicios(
                        rs.getInt("Id"),
                        rs.getString("Nombre"),
                        rs.getDouble("Precio")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}