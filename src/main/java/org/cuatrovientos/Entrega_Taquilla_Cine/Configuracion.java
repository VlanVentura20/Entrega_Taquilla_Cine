package org.cuatrovientos.Entrega_Taquilla_Cine;

public class Configuracion {

	private static final int VELOCIDAD = 1000;
	
	public static final int NUM_TAQUILLAS = 2;
	public static final long TIEMPO_APERTURA_PREVIO = (30 * 60000) / VELOCIDAD;

    public static final long TIEMPO_MIN_VENTA = 20000 / VELOCIDAD;
    public static final long TIEMPO_MAX_VENTA = 30000 / VELOCIDAD;

    public static final int NUM_ASIENTOS = 200;

    public static final int NUM_COLAS = 4;
    
    //Poner a -1 para colas de tamaño infinito
    public static final int MAX_PERSONAS_POR_COLA = 10;

    public static final int TASA_CREACION_CLIENTES_MIN = 10;
    public static final int TASA_CREACION_CLIENTES_MAX = 15;
    public static final long TASA_CREACION_CLIENTES_TIEMPO = 60000 / VELOCIDAD;
    
    public static final long INICIO_PROGRAMA = System.currentTimeMillis();
	
	
}
