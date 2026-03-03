package logica;

import java.io.Serializable;

public class Estudiante implements Serializable {
	private String nombre;
	private String apellido;
	private int codigo;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public Estudiante(String nombre, String apellido, int codigo) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.codigo = codigo;
	}
	
	@Override
	public String toString() {
		return this.nombre + "\t" + this.apellido + "\t\t" + this.codigo;
	}
}
