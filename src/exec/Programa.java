package exec;
import java.io.IOException;

import dominio.Accion;
import dominio.SimuladorRueda;
import helpers.Lectura;

public class Programa {

	public static void main(String[] args) throws IOException {
		
		
		
		//inicio de simulacion de rueda
		SimuladorRueda rueda = new SimuladorRueda();
		
		//lectura del csv y pasado por consola
		Lectura datos = new Lectura();
		System.out.println(datos.leerCsv());
		rueda.simularRuedaDeBolsa(datos.leerCsv());
		
		
	}

}
