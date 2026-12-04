package com.krakedev.herencia;

public class Hija extends Padre {
	
	public Hija(int virtudes, int defectos, String nombre) {
		super(virtudes, defectos, nombre);
	}
	
    public Hija(int virtudes, int defectos) {
        super(virtudes, defectos, "Sin nombre");
    }
	public void escucharBadBunny() {
		System.out.println("Escuchando esta música horrible");
	}

	@Override
	public String toString() {
		return "Defectos: " + getDefectos() + "Virtudes: " + getVirtudes();
	}
	
}
