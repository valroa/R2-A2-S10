package org.example.model;

public class Vehiculos {

    private int Id;
    private int clienteID;
    private String Marca;
    private String Modelo;
    private String Placa;
    private String color;
    private String tipo;

    //constructor


    public Vehiculos() {
    }

    public Vehiculos(int id, int clienteID, String marca, String modelo, String placa, String color, String tipo) {
        Id = id;
        this.clienteID = clienteID;
        Marca = marca;
        Modelo = modelo;
        Placa = placa;
        this.color = color;
        this.tipo = tipo;
    }

    // Getters y Setters


    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public int getClienteID() {
        return clienteID;
    }

    public void setClienteID(int clienteID) {
        this.clienteID = clienteID;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String marca) {
        Marca = marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String modelo) {
        Modelo = modelo;
    }

    public String getPlaca() {
        return Placa;
    }

    public void setPlaca(String placa) {
        Placa = placa;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Vehiculos{" +
                "Id=" + Id +
                ", clienteID=" + clienteID +
                ", Marca='" + Marca + '\'' +
                ", Modelo='" + Modelo + '\'' +
                ", Placa='" + Placa + '\'' +
                ", color='" + color + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
