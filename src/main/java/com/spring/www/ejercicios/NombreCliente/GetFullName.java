package com.spring.www.ejercicios.NombreCliente;

public class GetFullName {

    public String executeGetFullName(CustomerDTO customer) {

        return String.join(" ", customer.getFirstName(), customer.getLastName());
    }
}
