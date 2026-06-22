package com.agencialocal.app;

import com.agencialocal.exception.RutInvalidoException;
import com.agencialocal.model.Cliente;
import com.agencialocal.model.Empleado;
import com.agencialocal.model.Rut;
import com.agencialocal.service.ClienteService;
import java.util.ArrayList;
import java.util.Scanner;
import com.agencialocal.service.EmpleadoService;
import com.agencialocal.util.LectorArchivo;

/**
 * Clase principal del sistema Llanquihue Tour.
 *
 * Permite cargar información desde archivos,
 * realizar búsquedas y mostrar los resultados
 * por consola mediante un menú interactivo.
 *
 */
public class Main {
    
    /**
    * Punto de entrada del sistema.
    *
    * Inicializa los servicios, carga los datos
    * desde archivos y muestra el menú principal.
    *
    * @param args argumentos de línea de comandos.
    */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String rutaArchivoEmpleados = "src/main/java/com/agencialocal/resources/empleados.txt";
        String rutaArchivoClientes = "src/main/java/com/agencialocal/resources/clientes.txt";

        
        LectorArchivo lectorArchivo = new LectorArchivo();
        ArrayList<Empleado> empleados = lectorArchivo.cargarEmpleados(rutaArchivoEmpleados);
        ArrayList<Cliente> clientes = lectorArchivo.cargarClientes(rutaArchivoClientes);
        
        EmpleadoService empleadoService = new EmpleadoService(empleados);
        ClienteService clienteService = new ClienteService(clientes);
        
        System.out.println("===== SISTEMA AGENCIA DE TURISMO LLANQUIHUE TOUR  =====");
        int opcion = 0;

        do {
            System.out.println("\n=== Gestión Agencia de Turismo ===");
            System.out.println("1. Listar todos los empleados");
            System.out.println("2. Listar todos los clientes");
            System.out.println("3. Buscar empleado por Rut");
            System.out.println("4. Buscar empleado por cargo");
            System.out.println("5. Buscar cliente por ID");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        empleadoService.listarEmpleados();
                        break;
                    case 2:
                        clienteService.listarClientes();
                        break;
                    case 3:
                        System.out.print("Ingrese rut a buscar: ");
                        String rutIngresado = scanner.nextLine();
                        try {
                            Rut rut = new Rut(rutIngresado);
                            empleadoService.buscarPorRut(rut.getNumero());

                        } catch (RutInvalidoException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                    case 4:
                        System.out.print("Ingrese cargo a buscar: ");
                        String cargo = scanner.nextLine();
                        empleadoService.filtrarPorCargo(cargo);
                        break;
                    case 5:
                        System.out.print("Ingrese Id del cliente a buscar: ");
                        int idCliente = Integer.parseInt(scanner.nextLine());
                        clienteService.buscarPorIdCliente(idCliente);
                        break;
                    case 6:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }

        } while (opcion != 6);

        scanner.close();
    
    }
}
