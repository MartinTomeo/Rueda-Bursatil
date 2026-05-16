package dominio;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import helpers.Lectura;
import helpers.RiesgoDeQuiebraEx;

public class SimuladorRueda {
	
	public void simularRuedaDeBolsa(List<Accion> acciones) {
		
		System.out.println(">>> Simulacion de rueda bursatil <<<");
		
		for(int i=0; i<=100; i++) {
			System.out.println(">>> Round: "+ i + " <<<");
			for(int r=0; r<acciones.size();r++) {
				
				acciones.get(r).variarValor();
				System.out.println(acciones.get(r).toString());
				
			}
		}
		
			//TODO
			//calcularPorcentajeVariacion(acciones);
	
		
		System.out.println(">>> Finalizado <<<");
		
		
	}
	
	
	//TODO
	/*
	public void calcularPorcentajeVariacion(List<Accion> acciones) throws RiesgoDeQuiebraEx
	{
		
		Lectura datosBase = new Lectura();
		
		
		for(int i=0; i<acciones.size(); i++) {
			Integer porcentajeDeQuiebra = 15*datosBase.leerCsv().get(i).getValor()/100;
			
			if(acciones.get(i).getValor()<datosBase.get(i).getValor()-porcentajeDeQuiebra) {
				throw new RiesgoDeQuiebraEx(acciones.get(i).getNombre()+ "esta por Quebrar!!");
			}
			
			
		}
		
		
	}
	*/
	
	
	
	 
	 
	 
}