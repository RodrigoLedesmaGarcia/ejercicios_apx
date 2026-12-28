package com.spring.www.ejercicios.NombreCliente;

import com.spring.www.ejercicios.database.CustomerRepository;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Scanner;

public class ClientePorNombre {

    public static void main(String[] args) {

        CustomerRepository repository = new CustomerRepository();
        GetFullName getFullName = new GetFullName();

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Ingrese el ID del cliente: ");

            int customerId = Integer.parseInt(scanner.nextLine());

            if (customerId <= 0) {
                System.out.println("Identificador inválido");
                return;
            }

            Optional<CustomerDTO> customer = repository.executeFindById(customerId);

            if (customer.isPresent()) {

                String fullName = getFullName.executeGetFullName(customer.get());

                System.out.println("Nombre completo: " + fullName);

            } else {

                System.out.println("Cliente no encontrado");
            }

        } catch (NumberFormatException e) {

            System.out.println("Debe ingresar un número entero");

        } catch (SQLException e) {

            System.out.println("Error al consultar la base de datos");
        }
    }
}