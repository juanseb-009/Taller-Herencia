package com.krakedev.herencia;

public class Hijo extends Padre {
	private int juguetes;
	
	public Hijo(int virtudes, int defectos, int juguetes, String nombre) {
		super(virtudes, defectos, nombre);
		
		this.juguetes = juguetes;
		
	}

	
	
	@Override
	public String toString() {
		return "Defectos: " + getDefectos() + " Virtudes: " + getVirtudes() + " Juguetes: " + juguetes + " Total Ahorrado: " +  getTotalAhorrado()
		+ " Nombre: " + getNombre();
				
	}
	
	public void ahorrar(double monto) {
		setTotalAhorrado(monto * 0.5);
		
	}
	
	
		

	
}
