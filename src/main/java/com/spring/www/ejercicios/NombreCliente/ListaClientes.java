package com.spring.www.ejercicios.NombreCliente;

import com.spring.www.ejercicios.database.CustomerRepository;

import java.sql.SQLException;
import java.util.List;

public class ListaClientes {

    public static void main(String[] args) {

        CustomerRepository repository = new CustomerRepository();

        System.out.println("""
                *****************************************************
                *                LISTA DE CLIENTES                  *
                *****************************************************
                """);

        try {

            List<CustomerDTO> customers = repository.executeFindAll();

            customers.forEach(customer -> {

                System.out.println(customer.getCustomerId() + " | "
                                + customer.getFirstName() + " | "
                                + customer.getLastName() + " | "
                                + customer.getNationality() + " | "
                                + customer.getBirthDate());

            });

        } catch (SQLException e) {

            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(" ");
        System.out.println("*****************************************************");
    }

}