package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ColaCine {

	private ArrayList<Cliente> colaClientes;
	private Semaphore semaforoColaCine;
			
	public ColaCine(Semaphore semaforoColaCine) {
		colaClientes = new ArrayList<Cliente>();
		this.semaforoColaCine = semaforoColaCine;
	}
	
	public void clienteNuevo(Cliente miCliente) {
		if (Configuracion.MAX_PERSONAS_POR_COLA == -1) {
			colaClientes.add(miCliente);
			} else if (colaClientes.size() < Configuracion.MAX_PERSONAS_POR_COLA) {
			colaClientes.add(miCliente);
			}
	}
	
	public Cliente venderEntrada() {
	    Cliente miCliente = null;

	    try {
	        semaforoColaCine.acquire();

	        if (!colaClientes.isEmpty()) {
	            miCliente = colaClientes.get(0);
	            colaClientes.remove(miCliente);
	        }

	        semaforoColaCine.release();

	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	    }

	    return miCliente;
	}
	
	public int size() {
		return colaClientes.size();
	}


}
