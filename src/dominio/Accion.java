package dominio;

import java.util.Random;

public class Accion {
	
	private String nombre;
	private Integer valor;
	
	public Accion(String nombre, Integer valor) {
		this.nombre = nombre;
		this.valor = valor;
	
	}
	
	
	public String getNombre() {
		return this.nombre;
	}
	
	public Integer getValor() {
		return this.valor;
	}
	
	public void variarValor() {
		
		Random random = new Random();
  

        int numRand = random.nextInt(5 - (-5) + 1) + (-5);
     
        int aplicar = this.valor*numRand/100;
       
		this.valor =this.valor + aplicar;
	}
	
	
    @Override
    public String toString() {
        return "* " +this.nombre + ": $" + this.valor;
    }
    
    
	

}
