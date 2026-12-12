package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ColaCine implements Runnable {

	private ArrayList<Cliente> colaClientes;
	private Semaphore semaforoColaCine;
	
	private boolean cerrarCola;
		
	public ColaCine(Semaphore semaforoColaCine) {
		colaClientes = new ArrayList<Cliente>();
		cerrarCola = false;
		this.semaforoColaCine = semaforoColaCine;
	}
	
	private void generarClientes() {
		Random random = new Random();
		int numClientes = random.nextInt(Configuracion.TASA_CREACION_CLIENTES_MIN, Configuracion.TASA_CREACION_CLIENTES_MAX + 1);
		long tiempoPorCliente = Configuracion.TASA_CREACION_CLIENTES_TIEMPO / numClientes;
		for (int i = 0; i < numClientes; i++) {
			try {
		           Thread.sleep(tiempoPorCliente);
		           if (Configuracion.MAX_PERSONAS_POR_COLA == -1) {
		        	   if (!cerrarCola) {
							colaClientes.add(new Cliente());
						}
					} else if (colaClientes.size() < Configuracion.MAX_PERSONAS_POR_COLA) {
						if (!cerrarCola) {
							colaClientes.add(new Cliente());
						}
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
		Cliente miCliente = null;
		if (colaClientes.isEmpty()) {
			return null;
		}
		try {
			semaforoColaCine.acquire();
			miCliente = colaClientes.get(0);
			colaClientes.remove(miCliente);
			semaforoColaCine.release();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		return miCliente;
	}
	
	public int size() {
		return colaClientes.size();
	}

	@Override
	public void run() {
		while (!cerrarCola) {
			generarClientes();
		}
	}

}
