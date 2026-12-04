package com.krakedev.herencia;

public class Hijo extends Padre {
	
	
	private int juguetes;
	

	public Hijo(int virtudes, int defectos, int juguetes) {
	    super(virtudes, defectos);
	    this.juguetes = juguetes;
	}
	public Hijo(int virtudes, int defectos, int juguetes, String nombre) {
		    super(virtudes, defectos, nombre);
		    this.juguetes = juguetes;
		}
	

	@Override
	
	public String toString() {
		return super.toString() + ", juguetes" + juguetes;
	}
	public void ahorrar(double monto) {
		    super.ahorrar(monto * 0.5);
	}
}
