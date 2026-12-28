package com.spring.www.ejercicios.NombreCliente.controllers;

import com.spring.www.ejercicios.NombreCliente.CustomerDTO;
import com.spring.www.ejercicios.NombreCliente.GetFullName;
import com.spring.www.ejercicios.NombreCliente.pages.PaginationDTO;
import com.spring.www.ejercicios.NombreCliente.services.CustomerService;
import com.spring.www.ejercicios.NombreCliente.services.CustomerServiceImpl;
import com.spring.www.ejercicios.calcularedad.CalculateAge;
import com.spring.www.ejercicios.database.CustomerRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class MenuOpciones {

    public static void main(String[] args) {

        CustomerRepository repository = new CustomerRepository();

        GetFullName getFullName = new GetFullName();

        CalculateAge calculateAge = new CalculateAge();

        CustomerService service = new CustomerServiceImpl(repository, getFullName, calculateAge);

        int opcion = 0;

        try (Scanner sc = new Scanner(System.in)) {

            do {

                showMenu();

                if (!sc.hasNextLine()) {
                    return;
                }

                try {

                    opcion = Integer.parseInt(sc.nextLine().trim());

                    switch (opcion) {
                        case 1 -> executeFindCustomer(sc, service);
                        case 2 -> executeListCustomers(service);
                        case 3 -> executeCustomerExists(sc, service);
                        case 4 -> executeFindByNationality(sc, service);
                        case 5 -> executeCalculateAgeById(sc, service);
                        case 6 -> executeFindByDocument(sc, service);
                        case 7 -> executeCountByNationality(service);
                        case 8 -> executeFindOldestCustomer(service);
                        case 9 -> executeCalculateAverageAge(service);
                        case 10 -> executeFindAllPaginated(sc, service);
                        case 11 -> executeInsertCustomer(sc,service);
                        case 12 -> executeUpdateCustomer(sc, service);
                        case 13 -> executeDeleteCustomer(sc, service);
                        case 14 -> showExitMessage();
                        default ->{
                            System.out.println(" ");
                            System.out.println("-------------------------------------------------");
                            System.out.println("Opción no valida");
                            System.out.println("-------------------------------------------------");
                            System.out.println(" ");
                        }
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Debe ingresar un número entero");

                } catch (SQLException | IllegalArgumentException e) {

                    System.out.println("Error: " + e.getMessage());
                }

                System.out.println();

            } while (opcion != 14);
        }
    }

    private static void showMenu() {

        System.out.println("""
            **********************************************************
            *       MENU DE OPCIONES                          _ □ X  *
            **********************************************************
            *                                                        *
            * 1. Consultar un cliente por ID                         *
            * 2. Consultar todos los clientes                        *
            * 3. Comprobar si existe un cliente                      *
            * 4. Consultar clientes por nacionalidad                 *
            * 5. Calcular la edad de un cliente                      *
            * 6. Consultar cliente por documento                     *
            * 7. Contar clientes por nacionalidad                    *
            * 8. Consultar cliente de mayor edad                     *
            * 9. Calcular edad promedio                              *
            * 10. Consultar clientes paginados                       *
            * 11. Registrar un nuevo cliente                         *
            * 12. Actualizar un cliente                              *
            * 13. Eliminar un cliente                                *
            * 14. Salir                                              *
            *                                                        *
            **********************************************************
            
            """);

        System.out.print("Seleccione una opción: ");
    }

    private static void executeFindCustomer(Scanner sc, CustomerService service) throws SQLException {

        System.out.print("Ingrese el ID del cliente: ");

        if (!sc.hasNextLine()) {
            return;
        }

        int customerId = Integer.parseInt(sc.nextLine().trim());

        Optional<CustomerDTO> customer =
                service.executeFindById(customerId);

        if (customer.isPresent()) {

            String fullName =
                    service.executeGetFullName(customer.get());

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Nombre completo: " + fullName);
            System.out.println("-------------------------------------------------");
            System.out.println(" ");

        } else {
            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Cliente no encontrado");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
        }
    }

    private static void executeListCustomers(CustomerService service) throws SQLException {

        System.out.println("""
                ****************************************
                        LISTA DE CLIENTES
                ****************************************
                """);

        List<CustomerDTO> customers = service.executeFindAll();

        System.out.println("-------------------------------------------------");
        printCustomers(service.executeFindAll());
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("Total de clientes: " + customers.size());
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static void executeCustomerExists(Scanner sc, CustomerService service) throws SQLException {

        System.out.print("Ingrese el ID del cliente: ");

        if (!sc.hasNextLine()) {
            return;
        }

        int customerId = Integer.parseInt(sc.nextLine().trim());

        boolean exists = service.executeCustomerExists(customerId);

        String result = exists ? "Sí existe" : "No existe";

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("¿Existe el cliente con el id: " + customerId + "? " + result);
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static void showExitMessage() {

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("Adiós, hasta la próxima");
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static void executeFindByNationality(Scanner sc, CustomerService service) throws SQLException {

        System.out.print("Ingrese la nacionalidad del cliente: ");

        if (!sc.hasNextLine()) {
            return;
        }

        String nationality = sc.nextLine();

        List<CustomerDTO> customers = service.executeFindByNationality(nationality);

        if (customers.isEmpty()) {
            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("No se encontraron clientes");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
            return;
        }

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        printCustomers(service.executeFindAll());
        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("Total de clientes: " + customers.size());
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static void printCustomers(List<CustomerDTO> customers) {

        if (customers.isEmpty()) {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("No se encontraron clientes");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
            return;
        }

        customers.forEach(customer -> {

            System.out.printf("%d | %s | %s | %s | %s%n",
                    customer.getCustomerId(),
                    customer.getFirstName(),
                    customer.getLastName(),
                    customer.getNationality(),
                    customer.getBirthDate());
        });

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("Total de clientes: " + customers.size());
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static void executeCalculateAgeById(Scanner sc, CustomerService service) throws SQLException {

        System.out.print("Ingrese el ID del cliente: ");

        if (!sc.hasNextLine()) {
            return;
        }

        int customerId = Integer.parseInt(sc.nextLine().trim());

        Optional<Integer> age = service.executeCalculateAgeById(customerId);

        if (age.isPresent()) {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("El cliente tiene " + age.get() + " años de edad");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");

        } else {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Cliente no encontrado");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
        }
    }

    private static void executeFindByDocument(Scanner sc, CustomerService service) throws SQLException {

        System.out.print("Ingrese el tipo de documento (NIE/NIF/RFC/CURP): ");

        if (!sc.hasNextLine()) {
            return;
        }

        String documentType = sc.nextLine();

        System.out.print("Ingrese el número de documento: ");

        if (!sc.hasNextLine()) {
            return;
        }

        String documentNumber = sc.nextLine();

        List<CustomerDTO> customers = service.executeFindByDocument(documentType, documentNumber);

        printCustomers(customers);
    }

    private static void executeCountByNationality(CustomerService service) throws SQLException {

        System.out.println("""
            ****************************************
                   CLIENTES POR NACIONALIDAD
            ****************************************
            """);

        Map<String, Long> customers = service.executeCountByNationality();

        customers.forEach((nationality, total) -> {

            System.out.println(nationality + " | " + total);
        });

        long totalCustomers = customers.values().stream().mapToLong(Long::longValue).sum();

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("Total de clientes agrupados: " + totalCustomers);
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static void executeFindOldestCustomer(
            CustomerService service) throws SQLException {

        Optional<CustomerDTO> result =
                service.executeFindOldestCustomer();

        result.ifPresentOrElse(

                customer -> {

                    System.out.println(" ");
                    System.out.println("-------------------------------------------------");
                    System.out.println("Cliente de mayor edad: " + service.executeGetFullName(customer));
                    System.out.println("Identificador: " + customer.getCustomerId());
                    System.out.println("Fecha de nacimiento: " + customer.getBirthDate());
                    System.out.println("-------------------------------------------------");
                    System.out.println(" ");
                },

                () -> System.out.println(
                        "No se encontraron clientes")
        );
    }

    private static void executeCalculateAverageAge(CustomerService service) throws SQLException {

        OptionalDouble result = service.executeCalculateAverageAge();

        if (result.isPresent()) {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.printf(Locale.ROOT, "Edad promedio: %.2f años%n", result.getAsDouble());
            System.out.println("-------------------------------------------------");
            System.out.println(" ");

        } else {
            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("No existen clientes con fechas de nacimiento válidas");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
        }
    }

    private static void executeFindAllPaginated(Scanner sc, CustomerService service) throws SQLException {

        System.out.print("Ingrese el número de página: ");

        if (!sc.hasNextLine()) {
            return;
        }

        int page = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Ingrese la cantidad de clientes por página: ");

        if (!sc.hasNextLine()) {
            return;
        }

        int pageSize = Integer.parseInt(sc.nextLine().trim());

        PaginationDTO<CustomerDTO> pagination = service.executeFindAllPaginated(page, pageSize);

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        printCustomers(pagination.getContent());
        System.out.println("-------------------------------------------------");
        System.out.println(" ");

        System.out.println(" ");
        System.out.println("-------------------------------------------------");

        System.out.println("Página solicitada: " + pagination.getPage());

        System.out.println("Tamaño de página: " + pagination.getPageSize());

        System.out.println("Total de clientes: " + pagination.getTotalElements());

        System.out.println("Total de páginas: " + pagination.getTotalPages());

        System.out.println("Página siguiente: " + pagination.hasNext());

        System.out.println("Página anterior: " + pagination.hasPrevious());
        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static String readInput(
            Scanner sc, String message) {

        System.out.print(message);

        if (!sc.hasNextLine()) {

            throw new IllegalArgumentException("No hay más datos de entrada");
        }

        return sc.nextLine().trim();
    }

    private static void executeInsertCustomer(
            Scanner sc, CustomerService service)
            throws SQLException {

        System.out.println("""
            ****************************************
                    REGISTRAR NUEVO CLIENTE
            ****************************************
            
            "-------------------------------------------------"
            """);

        CustomerDTO customer = new CustomerDTO();

        customer.setFirstName(readInput(sc, "Ingrese el nombre: "));

        customer.setLastName(readInput(sc, "Ingrese el apellido: "));

        customer.setBirthDate(LocalDate.parse(readInput(sc, "Fecha de nacimiento (yyyy-MM-dd): ")));

        customer.setNationality(readInput(sc, "Ingrese la nacionalidad: "));

        String documentType = readInput(sc, "Tipo de documento (NIE/NIF/RFC/CURP): ");

        customer.setDocumentNumber(readInput(sc, "Número de documento: "));

        customer.setPhoneNumber(readInput(sc, "Número de teléfono: "));

        customer.setEmail(readInput(sc, "Correo electrónico: "));

        customer.setCodBranch(readInput(sc, "Código de sucursal: "));

        int customerId = service.executeInsertCustomer(customer, documentType);

        System.out.println("Cliente registrado correctamente");

        System.out.println("Identificador generado: " + customerId);

        System.out.println("-------------------------------------------------");
        System.out.println(" ");
    }

    private static void executeUpdateCustomer(Scanner sc, CustomerService service) throws SQLException {

        System.out.println("""
            ****************************************
                    ACTUALIZAR CLIENTE
            ****************************************
            """);

        int customerId = Integer.parseInt(readInput(sc, "Ingrese el ID del cliente: "));

        Optional<CustomerDTO> result = service.executeFindById(customerId);

        if (result.isEmpty()) {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Cliente no encontrado");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
            return;
        }

        CustomerDTO customer = result.get();

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("Cliente encontrado: " + service.executeGetFullName(customer));
        customer.setFirstName(readInput(sc, "Ingrese el nombre: "));
        customer.setLastName(readInput(sc, "Ingrese el apellido: "));
        customer.setBirthDate(LocalDate.parse(readInput(sc, "Fecha de nacimiento (yyyy-MM-dd): ")));
        customer.setNationality(readInput(sc, "Ingrese la nacionalidad: "));
        String documentType = readInput(sc, "Tipo de documento (NIE/NIF/RFC/CURP): ");
        customer.setDocumentNumber(readInput(sc, "Número de documento: "));
        customer.setPhoneNumber(readInput(sc, "Número de teléfono: "));
        customer.setEmail(readInput(sc, "Correo electrónico: "));
        customer.setCodBranch(readInput(sc, "Código de sucursal: "));
        System.out.println("-------------------------------------------------");
        System.out.println(" ");

        int rowsAffected = service.executeUpdateCustomer(customer, documentType);

        if (rowsAffected == 1) {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Cliente actualizado correctamente");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");

        } else {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("No se reportaron filas actualizadas");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
        }
    }

    private static void executeDeleteCustomer(
            Scanner sc, CustomerService service)
            throws SQLException {

        System.out.println("""
            ****************************************
                    ELIMINAR CLIENTE
            ****************************************
            """);

        int customerId = Integer.parseInt(readInput(sc, "Ingrese el ID del cliente: "));

        Optional<CustomerDTO> result = service.executeFindById(customerId);

        if (result.isEmpty()) {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Cliente no encontrado");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
            return;
        }

        CustomerDTO customer = result.get();

        System.out.println(" ");
        System.out.println("-------------------------------------------------");
        System.out.println("Cliente encontrado: " + service.executeGetFullName(customer));
        System.out.println("Correo electrónico: " + customer.getEmail());
        System.out.println("Número de documento: " + customer.getDocumentNumber());
        System.out.println("-------------------------------------------------");
        System.out.println(" ");

        String confirmation = readInput(sc, "Escriba ELIMINAR para confirmar: ");

        if (!"ELIMINAR".equalsIgnoreCase(confirmation)) {

            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Operación cancelada");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
            return;
        }

        int rowsAffected = service.executeDeleteCustomer(customerId);

        if (rowsAffected == 1) {
            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("Cliente eliminado correctamente");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");

        } else {
            System.out.println(" ");
            System.out.println("-------------------------------------------------");
            System.out.println("No se pudo eliminar el cliente");
            System.out.println("-------------------------------------------------");
            System.out.println(" ");
        }
    }
}