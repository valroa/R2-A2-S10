package org.example;

import org.example.dao.*;
import org.example.model.Clientes;
import org.example.model.RegistroLavado;
import org.example.model.Servicios;
import org.example.model.Vehiculos;
import org.example.util.ConexionBD;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Connection connection = ConexionBD.obtenerConexion()) {
            ClientesDAO clientesDAO = new ClientesDAOImpl(connection);
            ServiciosDAO serviciosDAO = new ServiciosDAOImpl(connection);
            RegistroLavadoDAO registroLavadoDAO = new RegistroLavadoDAOImpl(connection);
            VehiculosDAO vehiculosDAO = new VehiculosDAOImpl(connection);
            Scanner scanner = new Scanner(System.in);
            int opcion;
            int op;

            do {
                System.out.println("\nMenu:");
                System.out.println("1.Menu de clientes ");
                System.out.println("2.Menu de vehiculos ");
                System.out.println("3.Menu de servicios");
                System.out.println("4.Menu de registro");
                System.out.println("5.Salir");
                System.out.print("Elige una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar el buffer

                switch (opcion) {
                    case 1: // Registrar
                        System.out.println("1.Registar Cliente");
                        System.out.println("2.Leer Cliente");
                        System.out.println("3.Actualizar Cliente");
                        System.out.println("4.Eliminar Cliente");
                        System.out.println("5.Mostrar lista de Cliente");
                        System.out.println("6.volver");
                        System.out.print("Elige una opción: ");
                        op = scanner.nextInt();

                        switch (op) {
                            case 1:  //Registrar
                                System.out.print("Id: ");
                                int Id = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Nombre: ");
                                String Nombre = scanner.nextLine();
                                System.out.print("Apellido: ");
                                String Apellido = scanner.nextLine();
                                System.out.print("Telefono: ");
                                String Telefono = scanner.nextLine();
                                System.out.print("Email: ");
                                String Email = scanner.nextLine();
                                System.out.print("Direccion: ");
                                String Direccion = scanner.nextLine();
                                Clientes clientes = new Clientes(Id, Nombre, Apellido, Telefono, Email, Direccion);
                                clientesDAO.crear(clientes);
                                System.out.println("Cliente registrado.");

                                break;

                            case 2: // Leer
                                System.out.print("Ingrese la id del cliente: ");
                                int IdLeer = scanner.nextInt();
                                Clientes clie = clientesDAO.leer(IdLeer);
                                if (clie != null) {
                                    System.out.println(clie);
                                } else {
                                    System.out.println("Cliente no encontrado.");
                                }
                                break;

                            case 3: // Actualizar
                                System.out.print("Id del Cliente a actualizar: ");
                                int IdActu = scanner.nextInt();
                                Clientes actualizar = clientesDAO.leer(IdActu);
                                if (actualizar != null) {
                                    System.out.print("Nuevo nombre: ");
                                    actualizar.setNombre(scanner.nextLine());
                                    System.out.print("Nuevo apellido: ");
                                    actualizar.setApellido(scanner.nextLine());
                                    System.out.print("Nuevo Telefono: ");
                                    actualizar.setTelefono(scanner.nextLine());
                                    System.out.print("Nuevo Email : ");
                                    actualizar.setEmail(scanner.nextLine());
                                    System.out.print("Nueva Direccion : ");
                                    actualizar.setDireccion(scanner.nextLine());

                                    clientesDAO.actualizar(actualizar);
                                    System.out.println("Cliente actualizado.");
                                } else {
                                    System.out.println("Cliente no encontrado.");
                                }
                                break;

                            case 4: // Eliminar
                                System.out.print("Id del cliente a eliminar: ");
                                int IdEli = scanner.nextInt();
                                clientesDAO.eliminar(IdEli);
                                System.out.println("Cliente eliminado.");
                                break;

                            case 5: // Listar
                                List<Clientes> lista = clientesDAO.listar();
                                for (Clientes c : lista) {
                                    System.out.println(c);
                                }
                                break;
                        }
                        break;
                    case 2:
                        System.out.println("1.Registar Vehiculo");
                        System.out.println("2.Leer Vehiculo");
                        System.out.println("3.Actualizar Vehiculo");
                        System.out.println("4.Eliminar Vehiculo");
                        System.out.println("5.Mostrar lista de Vehiculo");
                        System.out.println("6.volver");
                        System.out.print("Elige una opción: ");
                        op = scanner.nextInt();

                        switch (op) {
                            case 1:  //Registrar
                                System.out.print("Id: ");
                                int Id = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Id del cliente: ");
                                int clienteId = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Marca: ");
                                String Marca = scanner.nextLine();
                                System.out.print("Modelo: ");
                                String Modelo = scanner.nextLine();
                                System.out.print("Placa: ");
                                String Placa = scanner.nextLine();
                                System.out.print("Color: ");
                                String color = scanner.nextLine();
                                System.out.print("Tipo: ");
                                String tipo = scanner.nextLine();
                                Vehiculos vehiculos = new Vehiculos(Id, clienteId, Marca, Modelo, Placa, color, tipo);
                                vehiculosDAO.crear(vehiculos);
                                System.out.println("vehiculo registrado.");

                                break;

                            case 2: // Leer
                                System.out.print("Ingrese la id del vehiculo: ");
                                int IdLeer = scanner.nextInt();
                                Vehiculos vehi = vehiculosDAO.leer(IdLeer);
                                if (vehi != null) {
                                    System.out.println(vehi);
                                } else {
                                    System.out.println("vehiculo no encontrado.");
                                }
                                break;

                            case 3: // Actualizar
                                System.out.print("Id del vehiculo a actualizar: ");
                                int IdActu = scanner.nextInt();
                                Vehiculos actualizar = vehiculosDAO.leer(IdActu);
                                if (actualizar != null) {
                                    System.out.print("Nueva Marca: ");
                                    actualizar.setMarca(scanner.nextLine());
                                    System.out.print("Nuevo Modelo: ");
                                    actualizar.setModelo(scanner.nextLine());
                                    System.out.print("Nueva placa: ");
                                    actualizar.setPlaca(scanner.nextLine());
                                    System.out.print("Nuevo Color : ");
                                    actualizar.setColor(scanner.nextLine());
                                    System.out.print("Nuevo Tipo : ");
                                    actualizar.setTipo(scanner.nextLine());

                                    vehiculosDAO.actualizar(actualizar);
                                    System.out.println("vehiculo actualizado.");
                                } else {
                                    System.out.println("vehiculo no encontrado.");
                                }
                                break;

                            case 4: // Eliminar
                                System.out.print("Id del vehiculo a eliminar: ");
                                int IdEli = scanner.nextInt();
                                vehiculosDAO.eliminar(IdEli);
                                System.out.println("Cliente eliminado.");
                                break;

                            case 5: // Listar
                                List<Vehiculos> lista = vehiculosDAO.listar();
                                for (Vehiculos v : lista) {
                                    System.out.println(v);
                                }
                                break;
                        }
                        break;

                    case 3:

                        System.out.println("1.Registar Servicio");
                        System.out.println("2.Leer Servicio");
                        System.out.println("3.Actualizar Servicio");
                        System.out.println("4.Eliminar Servicio");
                        System.out.println("5.Mostrar lista de Servicio");
                        System.out.println("6.Salir");
                        System.out.print("Elige una opción: ");
                        op = scanner.nextInt();

                        switch (op) {

                            case 1:
                                System.out.println("Id:");
                                int Id = scanner.nextInt();
                                scanner.nextLine();
                                System.out.println("Nombre");
                                String Nombre = scanner.nextLine();
                                System.out.println("Precio");
                                double Precio = scanner.nextDouble();
                                Servicios servicios = new Servicios(Id, Nombre, Precio);
                                serviciosDAO.crear(servicios);
                                System.out.println("Servicio registrado.");
                                break;
                            case 2:

                                System.out.print("Ingrese la id del servicio: ");
                                int IdLeer = scanner.nextInt();
                                Servicios ser = serviciosDAO.leer(IdLeer);
                                if (ser != null) {
                                    System.out.println(ser);
                                } else {
                                    System.out.println("Servicio no encontrado.");
                                }
                                break;

                            case 3:
                                System.out.print("Id del Servico a actualizar: ");
                                int IdActu = scanner.nextInt();
                                Servicios actualizar = serviciosDAO.leer(IdActu);
                                if (actualizar != null) {
                                    System.out.print("Nuevo nombre: ");
                                    actualizar.setNombre(scanner.nextLine());
                                    System.out.print("Nuevo precio: ");
                                    actualizar.setPrecio(scanner.nextDouble());

                                    serviciosDAO.actualizar(actualizar);
                                    System.out.println("Servicio actualizado.");
                                } else {
                                    System.out.println("Servicio no encontrado.");
                                }
                                break;

                            case 4:
                                System.out.print("Id del servicio a eliminar: ");
                                int IdEli = scanner.nextInt();
                                serviciosDAO.eliminar(IdEli);
                                System.out.println("servicio eliminado.");
                                break;

                            case 5:
                                List<Servicios> lista = serviciosDAO.listar();
                                for (Servicios s : lista) {
                                    System.out.println(s);
                                }
                                break;
                        }
                        break;

                    case 4:

                        System.out.println("1.Registro lavado");
                        System.out.println("2.Leer info del lavado");
                        System.out.println("3.Actualizar registro del lavado");
                        System.out.println("4.Eliminar registro del lavado");
                        System.out.println("5.Mostrar lista de registro de lavado");
                        System.out.println("6.volver");
                        System.out.print("Elige una opción: ");
                        op = scanner.nextInt();

                        switch (op) {
                            case 1:  //Registrar
                                System.out.print("Id: ");
                                int Id = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Id del vehiculo: ");
                                int VehiculoID = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Id del servicio: ");
                                int ServicioID = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Fecha de lavado: ");
                                String FechaLavado = scanner.nextLine();
                                System.out.print("Hora inicio: ");
                                String HoraInicio = scanner.nextLine();
                                System.out.print("Hora fin: ");
                                String HoraFin = scanner.nextLine();
                                System.out.print("Precio total: ");
                                double PrecioTotal = scanner.nextDouble();
                                RegistroLavado lavado = new RegistroLavado(Id, VehiculoID, ServicioID, FechaLavado, HoraInicio, HoraFin, PrecioTotal);
                                registroLavadoDAO.crear(lavado);
                                System.out.println("Registro de lavado registrado.");

                                break;

                            case 2: // Leer
                                System.out.print("Ingrese la id del registro del lavado: ");
                                int IdLeer = scanner.nextInt();
                                RegistroLavado lava = registroLavadoDAO.leer(IdLeer);
                                if (lava != null) {
                                    System.out.println(lava);
                                } else {
                                    System.out.println("Registro de lavado no encontrado.");
                                }
                                break;

                            case 3: // Actualizar
                                System.out.print("Id del registro de lavado a actualizar: ");
                                int IdActu = scanner.nextInt();
                                RegistroLavado actualizar = registroLavadoDAO.leer(IdActu);
                                if (actualizar != null) {
                                    System.out.print("Fecha lavado: ");
                                    actualizar.setFechaLavado(scanner.nextLine());
                                    System.out.print("Hora inicio: ");
                                    actualizar.setHoraInicio(scanner.nextLine());
                                    System.out.print("Hora final: ");
                                    actualizar.setHoraFin(scanner.nextLine());
                                    System.out.print("Precio total : ");
                                    actualizar.setPrecioTotal(scanner.nextDouble());

                                    registroLavadoDAO.actualizar(actualizar);
                                    System.out.println("Registro lavado actualizado.");
                                } else {
                                    System.out.println("Registro lavado encontrado.");
                                }
                                break;

                            case 4: // Eliminar
                                System.out.print("Id del registro de lavado a eliminar: ");
                                int IdEli = scanner.nextInt();
                                registroLavadoDAO.eliminar(IdEli);
                                System.out.println("registro lavado eliminado.");
                                break;

                            case 5: // Listar
                                List<RegistroLavado> lista = registroLavadoDAO.listar();
                                for (RegistroLavado R : lista) {
                                    System.out.println(R);
                                }
                                break;
                        }
                        break;
                }
            } while (opcion != 5);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
    }
