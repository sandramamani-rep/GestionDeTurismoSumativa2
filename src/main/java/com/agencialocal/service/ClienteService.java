package com.agencialocal.service;

import com.agencialocal.model.Cliente;
import java.util.ArrayList;

/**
 * Servicio encargado de administrar la colección
 * de clientes de la agencia de turismo.
 *
 * Permite realizar búsquedas y listados
 * de los clientes registrados.
 */
public class ClienteService {
      private ArrayList<Cliente> clientes;

    public ClienteService(ArrayList<Cliente> clientes) {
        this.clientes = clientes;
    }
    
    /**
    * Muestra por consola todos los clientes
    * almacenados en la colección.
    */
    public void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes cargados.");
        } else {
            for (Cliente cliente : clientes) {
                System.out.println(cliente);
            }
        }
    }
    
    /**
    * Busca un cliente utilizando su identificador único.
    *
    * @param idCliente identificador del cliente.
    */
    public void buscarPorIdCliente(int idCliente){
        boolean encontrado = false;

        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente() == idCliente) {
                System.out.println(cliente);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro cliente con ID: " + idCliente);
        }
    }
}
