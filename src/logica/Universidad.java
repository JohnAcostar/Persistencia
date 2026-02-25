package logica;

import java.util.ArrayList;

import persistencia.ArchivoPlano;

public class Universidad {
	private ArrayList<Estudiante> estudiantes;
	private ArrayList<Curso> cursos;
	private ArchivoPlano archivoPlano;
	
	public Universidad() {
		this.estudiantes = new ArrayList<Estudiante>();
		this.cursos = new ArrayList<Curso>();
	}
	
	public void escribirEtudiantes() {
		ArrayList<String> datos = new ArrayList<String>();
		for(Estudiante estudiante : this.estudiantes) {
			datos.add(estudiante.getNombre() + "," + estudiante.getApellido() + "," + estudiante.getCodigo());
		}
		this.archivoPlano.escribir("estudiantes.csv", datos);
	}

	public void escribirCursos() {
		ArrayList<String> datos = new ArrayList<String>();
		for(Curso curso : this.cursos) {
			datos.add(curso.getNombre() + "," + curso.getCreditos());
		}
		this.archivoPlano.escribir("cursos.csv", datos);
	}
	
	public void leerEstudiantes() {
		ArrayList<String> datos = this.archivoPlano.leer("estudiantes.csv");
		for(String dato : datos) {
			String[] valores = dato.split(",");
			this.estudiantes.add(new Estudiante(valores[0], valores[1], Integer.parseInt(valores[2])));
		}
	}

	public void leerCursos() {
		ArrayList<String> datos = this.archivoPlano.leer("cursos.csv");
		for(String dato : datos) {
			String[] valores = dato.split(",");
			this.cursos.add(new Curso(valores[0], Integer.parseInt(valores[1])));
		}
	}
	
}
