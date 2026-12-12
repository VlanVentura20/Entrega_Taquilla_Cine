package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ColaCine implements Runnable {

	private ArrayList<Cliente> colaClientes;
	
	private boolean cerrarCola;
		
	public ColaCine() {
		colaClientes = new ArrayList<Cliente>();
		cerrarCola = false;
	}
	
	private void generarClientes() {
		Random random = new Random();
		int numClientes = random.nextInt(Configuracion.TASA_CREACION_CLIENTES_MIN, Configuracion.TASA_CREACION_CLIENTES_MAX + 1);
		long tiempoPorCliente = Configuracion.TASA_CREACION_CLIENTES_TIEMPO / numClientes;
		for (int i = 0; i < numClientes; i++) {
			try {
		           Thread.sleep(tiempoPorCliente);
		           if (!cerrarCola) {
					colaClientes.add(new Cliente());
				}
		           
		    } catch (InterruptedException e) {
		           Thread.currentThread().interrupt();
		    }
		}
	}
	
	public void cerrarCola() {
		cerrarCola = true;
	}
	
	public Cliente venderEntrada() {
		Cliente miCliente = colaClientes.get(0);
		colaClientes.remove(miCliente);
		return miCliente;
	}

	@Override
	public void run() {
		while (cerrarCola) {
			generarClientes();
		}
	}

}
