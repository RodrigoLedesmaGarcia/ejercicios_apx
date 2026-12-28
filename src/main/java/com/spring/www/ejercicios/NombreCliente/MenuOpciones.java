package com.spring.www.ejercicios.NombreCliente;

import com.spring.www.ejercicios.database.CustomerRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MenuOpciones {

    public static void main(String[] args) {

        CustomerRepository repository = new CustomerRepository();
        GetFullName getFullName = new GetFullName();

        int opcion = 0;

        try (Scanner sc = new Scanner(System.in)) {

            do {

                System.out.println("""
                        ****************************************
                        *           MENU DE OPCIONES           *
                        ****************************************

                        1. Consultar un cliente por ID
                        2. Consultar todos los clientes
                        3. Salir
                        """);

                System.out.print("Seleccione una opción: ");

                if (!sc.hasNextLine()) {
                    return;
                }

                try {

                    opcion = Integer.parseInt(sc.nextLine().trim());

                    switch (opcion) {

                        case 1 -> {

                            System.out.print("Ingrese el ID del cliente: ");

                            if (!sc.hasNextLine()) {
                                return;
                            }

                            int customerId = Integer.parseInt(
                                    sc.nextLine().trim());

                            if (customerId <= 0) {

                                System.out.println("Identificador inválido");

                                continue;
                            }

                            Optional<CustomerDTO> customer = repository.executeFindById(customerId);

                            if (customer.isPresent()) {

                                String fullName = getFullName.executeGetFullName(customer.get());

                                System.out.println("Nombre completo: " + fullName);

                            } else {

                                System.out.println("Cliente no encontrado");
                            }
                        }

                        case 2 -> {

                            System.out.println("""
                                    ****************************************
                                    *          LISTA DE CLIENTES           *
                                    ****************************************
                                    """);

                            List<CustomerDTO> customers = repository.executeFindAll();

                            customers.forEach(customer -> {

                                System.out.println(
                                        customer.getCustomerId() + " | "
                                                + customer.getFirstName() + " | "
                                                + customer.getLastName() + " | "
                                                + customer.getNationality() + " | "
                                                + customer.getBirthDate());

                            });

                            System.out.println("Total de clientes: " + customers.size());
                        }

                        case 3 -> {

                            System.out.println("Adiós, hasta la próxima");
                            System.exit(0);
                        }

                        default -> {

                            System.out.println("Opción no válida");
                        }
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Debe ingresar un número entero");

                } catch (SQLException e) {

                    System.out.println("Error al consultar la base de datos: " + e.getMessage());
                }

                System.out.println();

            } while (opcion != 3);
        }
    }
}