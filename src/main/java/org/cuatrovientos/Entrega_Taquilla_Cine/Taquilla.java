package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Taquilla implements Runnable {

	private ColaCine colaCine;
	private Semaphore semaforoClienteViendoPelicula;
	private boolean cerrarTaquilla;
	
	public Taquilla(ColaCine colaCine, Semaphore semaforoClienteViendoPelicula) {
		this.colaCine = colaCine;
		this.semaforoClienteViendoPelicula = semaforoClienteViendoPelicula;
		cerrarTaquilla = false;
	}
	
	private void venderEntrada() {
		Random random = new Random();
		long tiempoVenta = random.nextLong(Configuracion.TIEMPO_MIN_VENTA, Configuracion.TIEMPO_MAX_VENTA + 1);
		try {
			Thread.sleep(tiempoVenta);           
	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	    }
		if (!cerrarTaquilla) {
			return;
		}
		Cliente miCliente =	colaCine.venderEntrada();
		if (miCliente != null) {
			try {
				semaforoClienteViendoPelicula.acquire();
				Cine.clientesViendoPelicula.add(miCliente);
				semaforoClienteViendoPelicula.release();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	public void cerrarTaquilla() {
		cerrarTaquilla = true;
	}
	
	@Override
	public void run() {
		while (!cerrarTaquilla) {
			venderEntrada();
		}
	}

}
