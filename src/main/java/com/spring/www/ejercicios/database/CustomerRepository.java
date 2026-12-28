package com.spring.www.ejercicios.database;

import com.spring.www.ejercicios.NombreCliente.CustomerDTO;

import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class CustomerRepository {

    public Optional<CustomerDTO> executeFindById(int customerId) throws SQLException {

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

    public List<CustomerDTO> executeFindByNationality(
            String nationality) throws SQLException {

        String sql = "SELECT * FROM customers WHERE nationality = ? ORDER BY customer_id";

        List<CustomerDTO> customers = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, nationality);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    customers.add(CustomerMapper.toDTO(result));
                }
            }
        }

        return customers;
    }

    public List<CustomerDTO> executeFindByDocument(
            String documentCode,
            String documentNumber) throws SQLException {

        String sql = "SELECT * FROM customers WHERE document_code = ? AND document_number = ? ORDER BY customer_id ";

        List<CustomerDTO> customers = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, documentCode);
            statement.setString(2, documentNumber);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    customers.add(CustomerMapper.toDTO(result));
                }
            }
        }

        return customers;
    }

    public Optional<CustomerDTO> executeFindOldestCustomer() throws SQLException {

        String sql = "SELECT * FROM customers WHERE birth_date IS NOT NULL AND birth_date <= ? ORDER BY birth_date ASC, customer_id ASC LIMIT 1";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDate(1, java.sql.Date.valueOf(LocalDate.now()));

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    return Optional.of(CustomerMapper.toDTO(result));
                }

                return Optional.empty();
            }
        }
    }

    public long executeCountCustomers() throws SQLException {

        String sql = "SELECT COUNT(*) AS total FROM customers";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            if (result.next()) {

                return result.getLong("total");
            }

            return 0L;
        }
    }

    public List<CustomerDTO> executeFindAllPaginated(
            int pageSize, long offset) throws SQLException {

        String sql = """
            SELECT *
            FROM customers
            ORDER BY customer_id
            LIMIT ? OFFSET ?
            """;

        List<CustomerDTO> customers = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, pageSize);
            statement.setLong(2, offset);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    customers.add(CustomerMapper.toDTO(result));
                }
            }
        }

        return customers;
    }

    public int executeInsertCustomer(CustomerDTO customer)
            throws SQLException {

        String sql = """
            INSERT INTO customers (
                first_name,
                last_name,
                birth_date,
                nationality,
                document_code,
                document_number,
                phone_number,
                email,
                aud_user,
                cod_branch,
                aud_date
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_TIMESTAMP)
            """;

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, customer.getFirstName());
            statement.setString(2, customer.getLastName());

            statement.setDate(3,
                    java.sql.Date.valueOf(customer.getBirthDate()));

            statement.setString(4, customer.getNationality());
            statement.setString(5, customer.getDocumentCode());
            statement.setString(6, customer.getDocumentNumber());
            statement.setString(7, customer.getPhoneNumber());
            statement.setString(8, customer.getEmail());
            statement.setString(9, customer.getAudUser());
            statement.setString(10, customer.getCodBranch());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected != 1) {

                throw new SQLException(
                        "No se pudo insertar el cliente");
            }

            try (ResultSet result = statement.getGeneratedKeys()) {

                if (result.next()) {

                    return result.getInt(1);
                }

                throw new SQLException(
                        "Cliente insertado, pero no se recuperó su ID");
            }
        }
    }

    public int executeUpdateCustomer(CustomerDTO customer)
            throws SQLException {

        String sql = """
            UPDATE customers
            SET first_name = ?,
                last_name = ?,
                birth_date = ?,
                nationality = ?,
                document_code = ?,
                document_number = ?,
                phone_number = ?,
                email = ?,
                aud_user = ?,
                cod_branch = ?,
                aud_date = CURRENT_TIMESTAMP
            WHERE customer_id = ?
            """;

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, customer.getFirstName());
            statement.setString(2, customer.getLastName());

            statement.setDate(3,
                    java.sql.Date.valueOf(customer.getBirthDate()));

            statement.setString(4, customer.getNationality());
            statement.setString(5, customer.getDocumentCode());
            statement.setString(6, customer.getDocumentNumber());
            statement.setString(7, customer.getPhoneNumber());
            statement.setString(8, customer.getEmail());
            statement.setString(9, customer.getAudUser());
            statement.setString(10, customer.getCodBranch());
            statement.setInt(11, customer.getCustomerId());

            return statement.executeUpdate();
        }
    }

    public int executeDeleteCustomer(int customerId)
            throws SQLException {

        String sql = """
            DELETE FROM customers
            WHERE customer_id = ?
            """;

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, customerId);

            return statement.executeUpdate();
        }
    }
}