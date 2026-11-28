package com.krakedev.herencia.test;

import com.krakedev.herencia.Hija;
import com.krakedev.herencia.Hijo;
import com.krakedev.herencia.Padre;

public class TestAhorros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Padre p = new Padre(0, 0);
		p.ahorrar(23);
		
		System.out.println(p);

		
		Hija hA = new Hija(0, 0);
		hA.ahorrar(23);
		
		System.out.println("Total Ahorrado" + hA);
		
		
		Hijo hO = new Hijo(0, 0, 0);
		hO.ahorrar(23);
		
		System.out.println("Total Ahorrado" + hO);
		
		
		
	}

}
