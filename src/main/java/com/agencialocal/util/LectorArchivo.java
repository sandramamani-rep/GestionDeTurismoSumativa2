package com.agencialocal.util;

import com.agencialocal.model.Cliente;
import com.agencialocal.model.Empleado;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import com.agencialocal.model.Direccion;
import com.agencialocal.model.Rut;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Clase utilitaria encargada de leer archivos de texto
 * y convertir su contenido en objetos del sistema.
 *
 * Permite cargar empleados y clientes desde archivos
 * externos para almacenarlos en colecciones dinámicas.
 */
public class LectorArchivo {
    
    /**
    * Lee un archivo de texto que contiene información
    * de empleados y los carga en una colección.
    *
    * Cada línea del archivo debe contener los datos
    * separados por punto y coma (;).
    *
    * @param rutaArchivo ruta del archivo de empleados.
    * @return lista de empleados cargados desde el archivo.
    */
    public ArrayList<Empleado> cargarEmpleados(String rutaArchivo) {
        ArrayList<Empleado> empleados = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");

                if (datos.length == 12) {
                    Rut rut = new Rut(datos[0]);
                    String nombre = datos[1];
                    String telefono = datos[2];
                    String correo = datos[3];
                    
                    String calle = datos[4];
                    int numero = Integer.parseInt(datos[5]);
                    String ciudad = datos[6];
                    String region = datos[7];
                    Direccion direccion = new Direccion(calle, numero, ciudad, region);
                    
                    int edad = Integer.parseInt(datos[8]);
                    String cargo = datos[9];
                    double sueldo = Double.parseDouble(datos[10]);
                    String fechaContratacion = datos[11];

                    Empleado empleado = new Empleado(rut, nombre, telefono, correo, direccion, edad, cargo, sueldo, fechaContratacion);
                    empleados.add(empleado);
                } else {
                    System.out.println("Línea con formato incorrecto: " + linea);
                }
            }

        }catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo: "+ rutaArchivo);
        }
        catch (IOException e) {
            System.out.println("Error al leer el archivo: "+ e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error inesperado: "+ e.getMessage());
        }

        return empleados;
    }
    
    /**
    * Lee un archivo de texto que contiene información
    * de clientes y los carga en una colección.
    *
    * Cada línea del archivo debe contener los datos
    * separados por punto y coma (;).
    *
    * @param rutaArchivo ruta del archivo de clientes.
    * @return lista de clientes cargados desde el archivo.
    */
    public ArrayList<Cliente> cargarClientes(String rutaArchivo) {
        ArrayList<Cliente> clientes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");

                if (datos.length == 11) {
                    Rut rut = new Rut(datos[0]);
                    String nombre = datos[1];
                    String telefono = datos[2];
                    String correo = datos[3];
                    
                    String calle = datos[4];
                    int numero = Integer.parseInt(datos[5]);
                    String ciudad = datos[6];
                    String region = datos[7];
                    Direccion direccion = new Direccion(calle, numero, ciudad, region);
                    
                    int edad = Integer.parseInt(datos[8]);
                    int idCliente = Integer.parseInt(datos[9]);
                    String pasaporte = datos[10];
                    

                    Cliente cliente = new Cliente(rut, nombre, telefono, correo, direccion, edad, idCliente, pasaporte);
                    clientes.add(cliente);
                } else {
                    System.out.println("Línea con formato incorrecto: " + linea);
                }
            }

        }catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo: "+ rutaArchivo);
        }
        catch (IOException e) {
            System.out.println("Error al leer el archivo: "+ e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Error inesperado: "+ e.getMessage());
        }

        return clientes;
    }
}
