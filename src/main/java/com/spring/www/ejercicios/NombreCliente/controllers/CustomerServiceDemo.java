package com.spring.www.ejercicios.NombreCliente.controllers;

import com.spring.www.ejercicios.NombreCliente.GetFullName;
import com.spring.www.ejercicios.NombreCliente.services.CustomerService;
import com.spring.www.ejercicios.NombreCliente.services.CustomerServiceImpl;
import com.spring.www.ejercicios.calcularedad.CalculateAge;
import com.spring.www.ejercicios.database.CustomerRepository;

import java.sql.SQLException;

public class CustomerServiceDemo {

    public static void main(String[] args) {

        CustomerRepository repository = new CustomerRepository();

        GetFullName getFullName = new GetFullName();

        CalculateAge calculateAge = new CalculateAge();

        CustomerService service = new CustomerServiceImpl(repository, getFullName, calculateAge);

        try {

            service.executeFindById(1).ifPresent(customer -> System.out.println(service.executeGetFullName(customer)));

            System.out.println("Total de clientes: " + service.executeFindAll().size());

            showCustomerExists(service, 1);
            showCustomerExists(service, 999);

        } catch (SQLException | IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void showCustomerExists(CustomerService service, int customerId) throws SQLException {

        boolean exists = service.executeCustomerExists(customerId);

        String result = exists ? "Sí existe" : "No existe";

        System.out.println("¿Existe el cliente " + customerId + "? " + result);
    }
}