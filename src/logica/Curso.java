package logica;

import java.io.Serializable;

public class Curso implements Serializable{
	private String nombre;
	private int creditos;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getCreditos() {
		return creditos;
	}
	public void setCreditos(int creditos) {
		this.creditos = creditos;
	}
	public Curso(String nombre, int creditos) {
		this.nombre = nombre;
		this.creditos = creditos;
	}
	
	@Override
	public String toString() {
		return this.nombre + "\t" + this.creditos;
	}
	
}
