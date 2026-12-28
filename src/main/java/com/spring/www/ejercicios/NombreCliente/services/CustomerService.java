package com.spring.www.ejercicios.NombreCliente.services;

import com.spring.www.ejercicios.NombreCliente.CustomerDTO;
import com.spring.www.ejercicios.NombreCliente.pages.PaginationDTO;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;

public interface CustomerService {

    Optional<CustomerDTO> executeFindById(int customerId) throws SQLException;

    List<CustomerDTO> executeFindAll() throws SQLException;

    String executeGetFullName(CustomerDTO customer);

    boolean executeCustomerExists(int customerId) throws SQLException;

    List<CustomerDTO> executeFindByNationality(String nationality) throws SQLException;

    Optional<Integer> executeCalculateAgeById(int customerId) throws SQLException;

    List<CustomerDTO> executeFindByDocument(String documentType, String documentNumber) throws SQLException;

    Map<String, Long> executeCountByNationality() throws SQLException;

    Optional<CustomerDTO> executeFindOldestCustomer() throws SQLException;

    OptionalDouble executeCalculateAverageAge() throws SQLException;

    PaginationDTO<CustomerDTO> executeFindAllPaginated(int page, int pageSize) throws SQLException;

    int executeInsertCustomer(CustomerDTO customer, String documentType) throws SQLException;

    int executeUpdateCustomer(CustomerDTO customer, String documentType) throws SQLException;

    int executeDeleteCustomer(int customerId) throws SQLException;
}