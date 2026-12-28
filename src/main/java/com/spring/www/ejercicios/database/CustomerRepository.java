package com.spring.www.ejercicios.database;

import com.spring.www.ejercicios.NombreCliente.CustomerDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerRepository {

    public Optional<CustomerDTO> executeFindById(int customerId)
            throws SQLException {

        String sql = "SELECT * FROM customers WHERE customer_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, customerId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return Optional.of(
                            CustomerMapper.toDTO(result)
                    );
                }

                return Optional.empty();
            }
        }
    }

    public List<CustomerDTO> executeFindAll() throws SQLException {

        String sql = "SELECT * FROM customers ORDER BY customer_id";

        List<CustomerDTO> customers = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                customers.add(CustomerMapper.toDTO(result));

            }
        }

        return customers;
    }
}