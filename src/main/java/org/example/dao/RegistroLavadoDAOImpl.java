package org.example.dao;

import org.example.model.RegistroLavado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroLavadoDAOImpl implements RegistroLavadoDAO {

    private final Connection connection;

    public RegistroLavadoDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void crear(RegistroLavado r) {
        String sql = "INSERT INTO RegistroLavado (VehiculoID, ServicioID, FechaLavado, HoraInicio, HoraFin, PrecioTotal) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, r.getVehiculoID());
            stmt.setInt(2, r.getServicioID());
            stmt.setString(3, r.getFechaLavado());
            stmt.setString(4, r.getHoraInicio());
            stmt.setString(5, r.getHoraFin());
            stmt.setDouble(6, r.getPrecioTotal());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public RegistroLavado leer(int id) {
        String sql = "SELECT * FROM RegistroLavado WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new RegistroLavado(
                        rs.getInt("Id"),
                        rs.getInt("VehiculoID"),
                        rs.getInt("ServicioID"),
                        rs.getString("FechaLavado"),
                        rs.getString("HoraInicio"),
                        rs.getString("HoraFin"),
                        rs.getDouble("PrecioTotal")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(RegistroLavado r) {
        String sql = "UPDATE RegistroLavado SET VehiculoID=?, ServicioID=?, FechaLavado=?, HoraInicio=?, HoraFin=?, PrecioTotal=? WHERE id=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, r.getVehiculoID());
            stmt.setInt(2, r.getServicioID());
            stmt.setString(3, r.getFechaLavado());
            stmt.setString(4, r.getHoraInicio());
            stmt.setString(5, r.getHoraFin());
            stmt.setDouble(6, r.getPrecioTotal());
            stmt.setInt(7, r.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM RegistroLavado WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<RegistroLavado> listar() {
        List<RegistroLavado> lista = new ArrayList<>();
        String sql = "SELECT * FROM RegistroLavado";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new RegistroLavado(
                        rs.getInt("Id"),
                        rs.getInt("VehiculoID"),
                        rs.getInt("ServicioID"),
                        rs.getString("FechaLavado"),
                        rs.getString("HoraInicio"),
                        rs.getString("HoraFin"),
                        rs.getDouble("PrecioTotal")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}