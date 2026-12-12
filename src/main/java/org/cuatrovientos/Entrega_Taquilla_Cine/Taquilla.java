package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.Random;
import java.util.concurrent.Semaphore;

public class Taquilla implements Runnable {

	private ColaCine colaCine;
	private Semaphore semaforoClienteViendoPelicula;
	
	public Taquilla(ColaCine colaCine, Semaphore semaforoClienteViendoPelicula) {
		this.colaCine = colaCine;
		this.semaforoClienteViendoPelicula = semaforoClienteViendoPelicula;
	}
	
	public void venderEntrada() {
		Random random = new Random();
		long tiempoVenta = random.nextLong(Configuracion.TIEMPO_MIN_VENTA, Configuracion.TIEMPO_MAX_VENTA + 1);
		try {
			Thread.sleep(tiempoVenta);           
	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	    }
		Cliente miCliente =	colaCine.venderEntrada();
		try {
			semaforoClienteViendoPelicula.acquire();
			Cine.clientesViendoPelicula.add(miCliente);
			semaforoClienteViendoPelicula.release();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
	}
	
	@Override
	public void run() {
		
	}

}
