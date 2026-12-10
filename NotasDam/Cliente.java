package NotasDam;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 5000;
        Scanner sc = new Scanner(System.in);

        // pedimos los datos generales una sola vez para no repetirlos 12 veces
        System.out.print("nombre del alumno: ");
        String alumno = sc.nextLine();
        System.out.print("aula: ");
        String aula = sc.nextLine();
        System.out.print("profesor tutor: ");
        String profesor = sc.nextLine();

        // creamos el arraylist con las 12 asignaturas oficiales de dam (6 de primero y
        // 6 de segundo)
        ArrayList<Asignatura> asignaturas = new ArrayList<>();

        // asignaturas de primero
        asignaturas.add(new Asignatura("sistemas informaticos", 1, alumno, profesor, aula));
        asignaturas.add(new Asignatura("bases de datos", 1, alumno, profesor, aula));
        asignaturas.add(new Asignatura("programacion", 1, alumno, profesor, aula));
        asignaturas.add(new Asignatura("lenguajes de marcas", 1, alumno, profesor, aula));
        asignaturas.add(new Asignatura("entornos de desarrollo", 1, alumno, profesor, aula));
        asignaturas.add(new Asignatura("fol", 1, alumno, profesor, aula));

        // asignaturas de segundo
        asignaturas.add(new Asignatura("acceso a datos", 2, alumno, profesor, aula));
        asignaturas.add(new Asignatura("desarrollo de interfaces", 2, alumno, profesor, aula));
        asignaturas.add(new Asignatura("programacion multimedia", 2, alumno, profesor, aula));
        asignaturas.add(new Asignatura("servicios y procesos", 2, alumno, profesor, aula));
        asignaturas.add(new Asignatura("sistemas de gestion empresarial", 2, alumno, profesor, aula));
        asignaturas.add(new Asignatura("empresa e iniciativa emprendedora", 2, alumno, profesor, aula));

        // llamamos al metodo pedirnota de cada objeto para rellenar las notas
        System.out.println("\n--- introduce las notas ---");
        for (Asignatura a : asignaturas) {
            a.pedirNota();
        }

        // conectamos con el servidor para enviar la lista
        try (Socket socket = new Socket(host, puerto)) {
            ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream());

            // enviamos el arraylist completo al servidor
            salida.writeObject(asignaturas);

            // recibimos y mostramos el resultado calculado por el servidor
            String respuesta = (String) entrada.readObject();
            System.out.println(respuesta);

            salida.close();
            entrada.close();

        } catch (Exception e) {
            System.out.println("error en el cliente: " + e.getMessage());
        }
    }
}