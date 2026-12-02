package org.cuatrovientos.Entrega_Taquilla_Cine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Cine {

	public static ArrayList<ColaCine> misColasCine = new ArrayList<ColaCine>();
	
	public static Map<Taquilla, Thread> misTaquillas = new HashMap<>();
	public static ArrayList<Cliente> clientesViendoPelicula = new ArrayList<Cliente>();
	
	public static void abrirTaquillas() {
		for (int i = 0; i < Configuracion.NUM_COLAS; i++) {
			ColaCine colaCine = new ColaCine();
			misColasCine.add(colaCine);
		}
		
		for (int i = 0; i < Configuracion.NUM_TAQUILLAS; i++) {
			Taquilla taquilla = new Taquilla();
			Thread hilo = new Thread(taquilla);
			misTaquillas.put(taquilla, hilo);
			hilo.start();
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
