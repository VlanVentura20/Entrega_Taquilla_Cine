package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.ArrayList;
import java.util.Random;

public class GeneradorClientes implements Runnable {

	private ArrayList<ColaCine> colasCine;
	
	private boolean terminarGenerador;
	
	public GeneradorClientes(ArrayList<ColaCine> colasCine) {
		this.colasCine = colasCine;
		terminarGenerador = false;
	}

	private void generarClientes() {
		Random random = new Random();
		int numClientes = random.nextInt(Configuracion.TASA_CREACION_CLIENTES_MIN, Configuracion.TASA_CREACION_CLIENTES_MAX + 1);
		long tiempoPorCliente = Configuracion.TASA_CREACION_CLIENTES_TIEMPO / numClientes;
		for (int i = 0; i < numClientes; i++) {
			try {
				if (!terminarGenerador) {
					colasCine.get(random.nextInt(colasCine.size())).clienteNuevo(new Cliente());
				}
		        Thread.sleep(tiempoPorCliente);
		    } catch (InterruptedException e) {
		        Thread.currentThread().interrupt();
		    }
		}
	}
	
	public void terminarGenerador() {
		terminarGenerador = true;
	}
	
	@Override
	public void run() {
		while (!terminarGenerador) {
			generarClientes();
		}
	}

}
