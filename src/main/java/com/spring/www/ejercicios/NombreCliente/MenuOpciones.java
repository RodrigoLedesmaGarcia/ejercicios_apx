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

                showMenu();

                if (!sc.hasNextLine()) {
                    return;
                }

                try {

                    opcion = Integer.parseInt(sc.nextLine().trim());

                    switch (opcion) {

                        case 1 -> executeFindCustomer(sc, repository, getFullName);

                        case 2 -> executeListCustomers(repository);

                        case 3 -> showExitMessage();

                        default -> System.out.println("Opción no válida");
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Debe ingresar un número entero");

                } catch (SQLException e) {

                    System.out.println("Error de base de datos: " + e.getMessage());
                }

                System.out.println();

            } while (opcion != 3);
        }
    }

    private static void showMenu() {

        System.out.println("""
                ****************************************
                        MENU DE OPCIONES
                ****************************************

                1. Consultar un cliente por ID
                2. Consultar todos los clientes
                3. Salir
                """);

        System.out.print("Seleccione una opción: ");
    }

    private static void executeFindCustomer(Scanner sc, CustomerRepository repository, GetFullName getFullName) throws SQLException {

        System.out.print("\n "+"Ingrese el ID del cliente: ");

        if (!sc.hasNextLine()) {
            return;
        }

        int customerId = Integer.parseInt(sc.nextLine().trim());

        if (customerId <= 0) {
            System.out.println("Identificador inválido");
            return;
        }

        Optional<CustomerDTO> customer = repository.executeFindById(customerId);

        if (customer.isPresent()) {

            String fullName = getFullName.executeGetFullName(customer.get());

            System.out.println(" ");
            System.out.println("Nombre completo: " + fullName);

        } else {

            System.out.println(" ");
            System.out.println("Cliente no encontrado");
        }
    }

    private static void executeListCustomers(CustomerRepository repository) throws SQLException {

        System.out.println("""
                ****************************************
                        LISTA DE CLIENTES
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

        System.out.println(" ");
        System.out.println("Total de clientes: " + customers.size());
    }

    private static void showExitMessage() {

        System.out.println(" ");
        System.out.println("Adiós, hasta la próxima");
    }
}