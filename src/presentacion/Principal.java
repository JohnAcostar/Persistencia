package presentacion;

import logica.Curso;
import logica.Estudiante;
import logica.Universidad;

public class Principal {
	private Universidad universidad;
	
	public Principal() {
		this.universidad = new Universidad();
		//this.crearDatos();
		//this.leerDatos();
		this.leerSerializable();
		this.imprimirDatos();
		//this.escribirSerializable();
	}
	
	public void leerSerializable() {
		this.universidad.leerSerializable();
	}
	
	public void escribirSerializable() {
		this.universidad.escribirSerializable();
	}
	
	public void imprimirDatos() {
		System.out.println("Nombre\tApellido\tCodigo");
		for(Estudiante e : this.universidad.getEstudiantes()) {
			System.out.println(e);
		}
		System.out.println("Nombre\tCreditos");
		for(Curso c : this.universidad.getCursos()) {
			System.out.println(c);
		}
	}
	
	
	public void leerDatos() {
		this.universidad.leerEstudiantes();
		this.universidad.leerCursos();
	}
	
	public void crearDatos() {
		this.universidad.agregarEstudiante("Homero", "Simpson", 10);
		this.universidad.agregarEstudiante("Ned", "Flanders", 20);
		this.universidad.agregarEstudiante("Moe", "Sislac", 30);
		
		this.universidad.agregarCurso("DPOO", 3);
		this.universidad.agregarCurso("IP", 3);
		this.universidad.agregarCurso("Calculo", 2);

		this.universidad.escribirEtudiantes();
		this.universidad.escribirCursos();
	}
	
	
	public static void main(String[] args) {
		new Principal();
	}
}
