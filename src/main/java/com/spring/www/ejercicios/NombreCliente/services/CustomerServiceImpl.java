package com.spring.www.ejercicios.NombreCliente.services;

import com.spring.www.ejercicios.NombreCliente.CustomerDTO;
import com.spring.www.ejercicios.NombreCliente.GetFullName;
import com.spring.www.ejercicios.NombreCliente.pages.PaginationDTO;
import com.spring.www.ejercicios.calcularedad.CalculateAge;
import com.spring.www.ejercicios.database.CustomerRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final GetFullName getFullName;
    private final CalculateAge calculateAge;

    public CustomerServiceImpl(CustomerRepository repository, GetFullName getFullName, CalculateAge calculateAge) {
        this.repository = repository;
        this.getFullName = getFullName;
        this.calculateAge = calculateAge;
    }


    @Override
    public Optional<CustomerDTO> executeFindById(int customerId) throws SQLException {

        if (customerId <= 0) {
            throw new IllegalArgumentException("Identificador inválido");
        }

        return repository.executeFindById(customerId);
    }

    @Override
    public List<CustomerDTO> executeFindAll() throws SQLException {

        return repository.executeFindAll();
    }

    @Override
    public String executeGetFullName(CustomerDTO customer) {

        return getFullName.executeGetFullName(customer);
    }

    @Override
    public boolean executeCustomerExists(int customerId) throws SQLException {

        return executeFindById(customerId).isPresent();
    }

    @Override
    public List<CustomerDTO> executeFindByNationality(String nationality) throws SQLException {

        if (nationality == null || nationality.trim().isEmpty()) {

            throw new IllegalArgumentException("La nacionalidad es obligatoria");
        }

        String normalized = nationality.trim();

        if (!normalized.matches("[a-zA-Z]{2}")) {

            throw new IllegalArgumentException("La nacionalidad debe contener dos letras");
        }

        normalized = normalized.toUpperCase(Locale.ROOT);

        return repository.executeFindByNationality(normalized);
    }

    @Override
    public Optional<Integer> executeCalculateAgeById(int customerId) throws SQLException {

        return executeFindById(customerId).map(calculateAge::executeCalculateAge);
    }

    @Override
    public List<CustomerDTO> executeFindByDocument(String documentType, String documentNumber) throws SQLException {

        if (documentNumber == null || documentNumber.trim().isEmpty()) {

            throw new IllegalArgumentException("El número de documento es obligatorio");
        }

        String documentCode = resolveDocumentCode(documentType);

        return repository.executeFindByDocument(documentCode, documentNumber.trim());
    }

    private String resolveDocumentCode(String documentType) {

        if (documentType == null || documentType.trim().isEmpty()) {

            throw new IllegalArgumentException("El tipo de documento es obligatorio");
        }

        return switch (documentType.trim().toUpperCase(Locale.ROOT)) {

            case "NIE" -> "1";

            case "NIF" -> "2";

            case "RFC" -> "3";

            case "CURP" -> "4";

            default -> throw new IllegalArgumentException("Tipo de documento no válido");
        };
    }

    @Override
    public Map<String, Long> executeCountByNationality() throws SQLException {

        return executeFindAll()
                .stream()
                .filter(customer -> customer.getNationality() != null)
                .collect(Collectors.groupingBy(
                        CustomerDTO::getNationality,
                        TreeMap::new,
                        Collectors.counting()
                ));
    }

    @Override
    public Optional<CustomerDTO> executeFindOldestCustomer() throws SQLException {

        LocalDate currentDate = LocalDate.now();

        return executeFindAll()
                .stream()
                .filter(customer -> customer.getBirthDate() != null)
                .filter(customer ->
                        !customer.getBirthDate().isAfter(currentDate))
                .min(Comparator.comparing(CustomerDTO::getBirthDate)
                        .thenComparing(CustomerDTO::getCustomerId));
    }

    @Override
    public OptionalDouble executeCalculateAverageAge() throws SQLException {

        LocalDate currentDate = LocalDate.now();

        return executeFindAll()
                .stream()
                .filter(customer -> customer.getBirthDate() != null)
                .filter(customer ->
                        !customer.getBirthDate().isAfter(currentDate))
                .mapToInt(calculateAge::executeCalculateAge)
                .average();
    }

    @Override
    public PaginationDTO<CustomerDTO> executeFindAllPaginated(int page, int pageSize) throws SQLException {

        if (page <= 0) {

            throw new IllegalArgumentException("El número de página debe ser mayor que cero");
        }

        if (pageSize <= 0 || pageSize > 100) {

            throw new IllegalArgumentException("El tamaño de página debe estar entre 1 y 100");
        }

        long offset = (long) (page - 1) * pageSize;

        long totalElements = repository.executeCountCustomers();

        List<CustomerDTO> customers = repository.executeFindAllPaginated(pageSize, offset);

        return new PaginationDTO<>(
                customers,
                page,
                pageSize,
                totalElements
        );
    }

    private String validateRequired(String value, String fieldName) {

        if (value == null || value.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El campo " + fieldName + " es obligatorio");
        }

        return value.trim();
    }

    private void prepareCustomerForWrite(
            CustomerDTO customer,
            String documentType) {

        if (customer == null) {

            throw new IllegalArgumentException(
                    "Los datos del cliente son obligatorios");
        }

        customer.setFirstName(
                validateRequired(
                        customer.getFirstName(), "nombre"));

        customer.setLastName(
                validateRequired(
                        customer.getLastName(), "apellido"));

        // Validar fecha de nacimiento
        calculateAge.executeCalculateAge(customer);

        // Validar nacionalidad
        String nationality = validateRequired(
                customer.getNationality(), "nacionalidad");

        if (!nationality.matches("[a-zA-Z]{2}")) {

            throw new IllegalArgumentException(
                    "La nacionalidad debe contener dos letras");
        }

        customer.setNationality(
                nationality.toUpperCase(Locale.ROOT));

        // Convertir el tipo de documento a código
        customer.setDocumentCode(
                resolveDocumentCode(documentType));

        customer.setDocumentNumber(
                validateRequired(
                        customer.getDocumentNumber(),
                        "número de documento"));

        customer.setPhoneNumber(
                validateRequired(
                        customer.getPhoneNumber(), "teléfono"));

        // Validar correo electrónico
        String email = validateRequired(
                customer.getEmail(), "correo electrónico");

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Correo electrónico inválido");
        }

        customer.setEmail(email);

        customer.setCodBranch(
                validateRequired(
                        customer.getCodBranch(), "sucursal"));

        customer.setAudUser("APX_USER");
    }

    private void validateDocumentAvailability(
            CustomerDTO customer,
            Integer excludedCustomerId) throws SQLException {

        List<CustomerDTO> customers =
                repository.executeFindByDocument(
                        customer.getDocumentCode(),
                        customer.getDocumentNumber());

        boolean duplicated = customers.stream()
                .anyMatch(existingCustomer ->
                        excludedCustomerId == null
                                || !Objects.equals(
                                existingCustomer.getCustomerId(),
                                excludedCustomerId));

        if (duplicated) {

            throw new IllegalArgumentException(
                    "El documento ya pertenece a otro cliente");
        }
    }

    @Override
    public int executeInsertCustomer(CustomerDTO customer, String documentType) throws SQLException {

        prepareCustomerForWrite(customer, documentType);

        validateDocumentAvailability(customer, null);

        int customerId =
                repository.executeInsertCustomer(customer);

        customer.setCustomerId(customerId);

        return customerId;
    }

    @Override
    public int executeUpdateCustomer(
            CustomerDTO customer,
            String documentType) throws SQLException {

        if (customer == null
                || customer.getCustomerId() == null
                || customer.getCustomerId() <= 0) {

            throw new IllegalArgumentException(
                    "Identificador del cliente inválido");
        }

        Integer customerId = customer.getCustomerId();

        if (executeFindById(customerId).isEmpty()) {

            throw new IllegalArgumentException(
                    "Cliente no encontrado");
        }

        prepareCustomerForWrite(customer, documentType);

        validateDocumentAvailability(customer, customerId);

        return repository.executeUpdateCustomer(customer);
    }

    @Override
    public int executeDeleteCustomer(int customerId)
            throws SQLException {

        if (customerId <= 0) {

            throw new IllegalArgumentException(
                    "Identificador del cliente inválido");
        }

        return repository.executeDeleteCustomer(customerId);
    }
}