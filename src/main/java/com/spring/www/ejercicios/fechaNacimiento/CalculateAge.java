package com.spring.www.ejercicios.fechaNacimiento;

import com.spring.www.ejercicios.NombreCliente.CustomerDTO;

import java.time.LocalDate;
import java.time.Period;

public class CalculateAge {

   // public int executeCalculateAge(CustomerDTO customer) {return Period.between(customer.getBirthDate(), LocalDate.now()).getYears();}

    public int executeCalculateAge(CustomerDTO customer) {

        if (customer == null || customer.getBirthDate() == null) {
            throw new IllegalArgumentException("La fecha de nacimiento es obligatoria");
        }

        LocalDate birthDate = customer.getBirthDate();
        LocalDate currentDate = LocalDate.now();

        if (birthDate.isAfter(currentDate)) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura");
        }

        return Period.between(birthDate, currentDate).getYears();
    }
}
