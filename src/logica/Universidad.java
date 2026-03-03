package logica;

import java.util.ArrayList;

import persistencia.ArchivoPlano;
import persistencia.ArchivoSerializable;

public class Universidad {
	private ArrayList<Estudiante> estudiantes;
	private ArrayList<Curso> cursos;
	private ArchivoPlano archivoPlano;
	private ArchivoSerializable archivoSerializable;
	
	public ArrayList<Estudiante> getEstudiantes() {
		return estudiantes;
	}

	public ArrayList<Curso> getCursos() {
		return cursos;
	}

	public ArchivoPlano getArchivoPlano() {
		return archivoPlano;
	}

	public Universidad() {
		this.estudiantes = new ArrayList<Estudiante>();
		this.cursos = new ArrayList<Curso>();
		this.archivoPlano = new ArchivoPlano();
		this.archivoSerializable = new ArchivoSerializable();
	}
	
	public void agregarEstudiante(String nombre, String apellido, int codigo) {
		this.estudiantes.add(new Estudiante(nombre, apellido, codigo));
	}
	
	public void agregarCurso(String nombre, int creditos) {
		this.cursos.add(new Curso(nombre, creditos));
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
	
	public void escribirSerializable() {
		ArrayList<Object> datos = new ArrayList<Object>();
		datos.add(this.estudiantes);
		datos.add(this.cursos);
		this.archivoSerializable.escribir(datos, "universidad.bin");
		
	}
	
	public void leerSerializable() {
		ArrayList<Object> datos = (ArrayList<Object>) this.archivoSerializable.leer("universidad.bin");
		this.estudiantes = (ArrayList<Estudiante>) datos.get(0);
		this.cursos = (ArrayList<Curso>) datos.get(1);
	}
	
}
