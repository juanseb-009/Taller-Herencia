package com.krakedev.herencia;

public class Hija extends Padre {
	
	public Hija(int virtudes, int defectos) {
		super(virtudes, defectos);
	}
	
	
	public void escucharBadBunyy() {
		
		System.out.println("Escuchando esta música horrible");
		
	}

	@Override
	public String toString() {
		return "Defectos: " + getDefectos() + " Virtudes: " + getVirtudes()+" Total Ahorrado: " +  getTotalAhorrado();
				
	}

	
		
		
	}
	


