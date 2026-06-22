package com.agencialocal.service;
import com.agencialocal.model.Empleado;
import java.util.ArrayList;

/**
 * Servicio encargado de administrar la colección
 * de empleados de la agencia de turismo.
 *
 * Permite realizar operaciones de búsqueda,
 * listado y filtrado sobre los empleados cargados.
 */
public class EmpleadoService {
    private ArrayList<Empleado> empleados;

    public EmpleadoService(ArrayList<Empleado> empleados) {
        this.empleados = empleados;
    }
    
    /**
    * Muestra por consola todos los empleados
    * almacenados en la colección.
    */
    public void listarEmpleados() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados cargados.");
        } else {
            for (Empleado empleado : empleados) {
                System.out.println(empleado);
            }
        }
    }
    
    /**
    * Busca un empleado utilizando su RUT.
    *
    * @param rut rut del empleado a buscar.
    */
    public void buscarPorRut(String rut){
        boolean encontrado = false;

        for (Empleado empleado : empleados) {
            if (empleado.getRut().getNumero().equalsIgnoreCase(rut)) {
                System.out.println(empleado);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro empleado con Rut: " + rut);
        }
    }
    
    /**
    * Filtra los empleados según el cargo indicado.
    *
    * @param cargo cargo que se desea buscar.
    */
    public void filtrarPorCargo(String cargo){
        boolean encontrado = false;
        
        for(Empleado empleado : empleados){
            if(empleado.getCargo().equalsIgnoreCase(cargo)){
                System.out.println(empleado);
                encontrado = true;
            }
        }
        
        if (!encontrado) {
            System.out.println("No se encontraron empleados con cargo: " + cargo);
        }
    }
}
