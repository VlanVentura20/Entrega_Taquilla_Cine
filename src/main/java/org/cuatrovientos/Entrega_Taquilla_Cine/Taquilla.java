package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Taquilla implements Runnable {

	private ArrayList<ColaCine> colasCine;
	private Semaphore semaforoClienteViendoPelicula;
	private boolean cerrarTaquilla;
	
	public Taquilla(ArrayList<ColaCine> colasCine, Semaphore semaforoClienteViendoPelicula) {
		this.colasCine = colasCine;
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
		if (cerrarTaquilla) {
			return;
		}
		Cliente miCliente =	colasCine.get(random.nextInt(colasCine.size())).venderEntrada();
		if (miCliente != null) {
			try {
				semaforoClienteViendoPelicula.acquire();
				if (Cine.clientesViendoPelicula.size() < Configuracion.NUM_ASIENTOS) {
				    Cine.clientesViendoPelicula.add(miCliente);
				} else {
				    cerrarTaquilla();
				}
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
