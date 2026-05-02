package org.example.model;

public class Servicios {

    private int Id;
    private String Nombre;
    private double Precio;

    //CONSTRUCTOR


    public Servicios() {
    }

    public Servicios(int id, String nombre, double precio) {
        Id = id;
        Nombre = nombre;
        Precio = precio;
    }

    // Getters y Setters


    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double precio) {
        Precio = precio;
    }

    @Override
    public String toString() {
        return "Servicios{" +
                "Id=" + Id +
                ", Nombre='" + Nombre + '\'' +
                ", Precio=" + Precio +
                '}';
    }
}
