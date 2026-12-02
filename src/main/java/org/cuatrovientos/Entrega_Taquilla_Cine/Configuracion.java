package org.cuatrovientos.Entrega_Taquilla_Cine;

public class Configuracion {

	private static final int VELOCIDAD = 1;
	
	public static final int NUM_TAQUILLAS = 2;
	public static final int TIEMPO_APERTURA_PREVIO = (30 * 60) / VELOCIDAD;

    public static final int TIEMPO_MIN_VENTA = 20000 / VELOCIDAD;
    public static final int TIEMPO_MAX_VENTA = 30000 / VELOCIDAD;

    public static final int NUM_ASIENTOS = 200;

    public static final int NUM_COLAS = 1;
    public static final int MAX_PERSONAS_POR_COLA = -1;

    public static final int TASA_CREACION_COMPRADORES_MIN = 10;
    public static final int TASA_CREACION_COMPRADORES_MAX = 15;
    public static final int TASA_CREACION_COMPRADORES_TIEMPO = 60000 / VELOCIDAD;
	
	
}
