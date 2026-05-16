package helpers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import dominio.Accion;

public class Lectura {
	
	public List<Accion> leerCsv() throws IOException {
        
		 List<Accion> acciones = new ArrayList<>();
		 BufferedReader in = null;
		 
		 try {
			 in = new BufferedReader(new FileReader("acciones.csv"));
			 String line;

	            while ((line = in.readLine()) != null) 
	            {
	                String[] data = line.split(",");

	                
	                if (data.length == 2) 
	                {
	                    String nom = data[0].trim();
	                    Integer val = Integer.parseInt(data[1].trim());
	                    
	                    acciones.add(new Accion(nom, val));
	                }
	            }

		 	 }finally {
		 		if (in != null)
					in.close();
		 	 }
		 
		 return acciones;
	
	 }
	 
	
}
