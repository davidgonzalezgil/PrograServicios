package NotasDam;

import java.io.Serializable;
import java.util.Scanner;

public class Asignatura implements Serializable {
    // atributos de la asignatura y datos extra pedidos
    private String nombre;
    private int curso;
    private double nota;
    private String alumno;
    private String profesor;
    private String aula;

    // constructor que recibe nombre, curso y los datos extra
    public Asignatura(String nombre, int curso, String alumno, String profesor, String aula) {
        this.nombre = nombre;
        this.curso = curso;
        this.alumno = alumno;
        this.profesor = profesor;
        this.aula = aula;
    }

    // metodo para pedir la nota por teclado y validar que este entre 0 y 10
    public void pedirNota() {
        Scanner sc = new Scanner(System.in);
        double n;
        do {
            System.out.print("introduce la nota para " + this.nombre + " (" + this.curso + " curso): ");
            n = sc.nextDouble();
            if (n < 0 || n > 10) {
                System.out.println("error, la nota debe estar entre 0 y 10");
            }
        } while (n < 0 || n > 10);
        this.nota = n;
    }

    // getters necesarios para que el servidor lea los datos
    public String getNombre() {
        return nombre;
    }

    public int getCurso() {
        return curso;
    }

    public double getNota() {
        return nota;
    }

    public String getAlumno() {
        return alumno;
    }

    public String getProfesor() {
        return profesor;
    }

    public String getAula() {
        return aula;
    }
}