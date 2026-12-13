package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

public class Cine {
	
	public static Map<Taquilla, Thread> misTaquillas = new HashMap<>();
	public static ArrayList<Cliente> clientesViendoPelicula = new ArrayList<Cliente>();
	
	public static Semaphore semaforoColaCine = new Semaphore(1);
	public static Semaphore semaforoClienteViendoPelicula = new Semaphore(1);
	
	public static ColaCine colaCine = new ColaCine(semaforoColaCine);
	public static GeneradorClientes generadorClientes = new GeneradorClientes(colaCine);
	
	public static void abrirTaquillas() {
		
		Thread hiloGenerador = new Thread(generadorClientes);
		hiloGenerador.start();
		
		for (int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
			Taquilla taquilla = new Taquilla(colaCine, semaforoClienteViendoPelicula);
			Thread hilo = new Thread(taquilla);
			misTaquillas.put(taquilla, hilo);
			hilo.start();
		}
		
	}
	
	public static void main(String[] args) {

		abrirTaquillas();
		
		boolean taquillasCerradas = false;
		
		while (System.currentTimeMillis() - Configuracion.INICIO_PROGRAMA < Configuracion.TIEMPO_APERTURA_PREVIO) {
			if (clientesViendoPelicula.size() >= Configuracion.NUM_ASIENTOS) {
				for (Taquilla taquilla : misTaquillas.keySet()) {
				    taquilla.cerrarTaquilla();
				}
				taquillasCerradas = true;
				break;
			}
			try {
				Thread.sleep(100);           
		    } catch (InterruptedException e) {
		        Thread.currentThread().interrupt();
		    }
		}
		if (!taquillasCerradas) {
			for (Taquilla taquilla : misTaquillas.keySet()) {
			    taquilla.cerrarTaquilla();
			}
		}
		generadorClientes.terminarGenerador();
		
		System.out.println("Clientes que SI han vista la pelicula: " + clientesViendoPelicula.size());
		System.out.println("Clientes que NO han vista la pelicula: " + colaCine.size());
		System.out.println("TIEMPO_MIN_VENTA: " + Configuracion.TIEMPO_MIN_VENTA + "ms");
		System.out.println("TIEMPO_MAX_VENTA: " + Configuracion.TIEMPO_MAX_VENTA + "ms");
	}

}
