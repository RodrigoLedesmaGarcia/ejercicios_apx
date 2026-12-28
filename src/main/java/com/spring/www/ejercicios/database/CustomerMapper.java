package com.spring.www.ejercicios.database;

import com.spring.www.ejercicios.NombreCliente.CustomerDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CustomerMapper {

    public static CustomerDTO toDTO(ResultSet result) throws SQLException {

        CustomerDTO customer = new CustomerDTO();

        customer.setCustomerId(result.getObject("customer_id", Integer.class));

        customer.setFirstName(result.getString("first_name"));

        customer.setLastName(result.getString("last_name"));

        customer.setBirthDate(result.getObject("birth_date", LocalDate.class));

        customer.setNationality(result.getString("nationality"));

        customer.setDocumentCode(result.getString("document_code"));

        customer.setDocumentNumber(result.getString("document_number"));

        customer.setPhoneNumber(result.getString("phone_number"));

        customer.setEmail(result.getString("email"));

        customer.setAudUser(result.getString("aud_user"));

        customer.setCodBranch(result.getString("cod_branch"));

        customer.setAudDate(result.getObject("aud_date", LocalDateTime.class));

        return customer;
    }
}