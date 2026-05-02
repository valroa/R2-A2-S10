package org.example.model;

import java.lang.reflect.Constructor;

public class RegistroLavado {

    private int Id;
    private int VehiculoID;
    private int ServicioID;
    private String FechaLavado;
    private String HoraInicio;
    private String HoraFin;
    private double PrecioTotal;


    //Constructor

    public RegistroLavado() {
    }

    public RegistroLavado(int id, int vehiculoID, int servicioID, String fechaLavado, String horaInicio, String horaFin, double precioTotal) {
        Id = id;
        VehiculoID = vehiculoID;
        ServicioID = servicioID;
        FechaLavado = fechaLavado;
        HoraInicio = horaInicio;
        HoraFin = horaFin;
        PrecioTotal = precioTotal;
    }

    //Getter and setters

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public int getVehiculoID() {
        return VehiculoID;
    }

    public void setVehiculoID(int vehiculoID) {
        VehiculoID = vehiculoID;
    }

    public int getServicioID() {
        return ServicioID;
    }

    public void setServicioID(int servicioID) {
        ServicioID = servicioID;
    }

    public String getFechaLavado() {
        return FechaLavado;
    }

    public void setFechaLavado(String fechaLavado) {
        FechaLavado = fechaLavado;
    }

    public String getHoraInicio() {
        return HoraInicio;
    }

    public void setHoraInicio(String horaInicio) {
        HoraInicio = horaInicio;
    }

    public String getHoraFin() {
        return HoraFin;
    }

    public void setHoraFin(String horaFin) {
        HoraFin = horaFin;
    }

    public double getPrecioTotal() {
        return PrecioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        PrecioTotal = precioTotal;
    }

    @Override
    public String toString() {
        return "RegistroLavado{" +
                "Id=" + Id +
                ", VehiculoID=" + VehiculoID +
                ", ServicioID=" + ServicioID +
                ", FechaLavado='" + FechaLavado + '\'' +
                ", HoraInicio='" + HoraInicio + '\'' +
                ", HoraFin='" + HoraFin + '\'' +
                ", PrecioTotal=" + PrecioTotal +
                '}';
    }
}
