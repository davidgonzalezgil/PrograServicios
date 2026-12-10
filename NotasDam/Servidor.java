package NotasDam;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {
    public static void main(String[] args) {
        int puerto = 5000;

        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("servidor iniciado, esperando cliente...");

            // aceptamos la conexion del cliente
            Socket cliente = servidor.accept();
            System.out.println("cliente conectado");

            // flujos para recibir el arraylist y enviar el resultado
            ObjectInputStream entrada = new ObjectInputStream(cliente.getInputStream());
            ObjectOutputStream salida = new ObjectOutputStream(cliente.getOutputStream());

            // leemos la lista de asignaturas enviada por el cliente
            ArrayList<Asignatura> lista = (ArrayList<Asignatura>) entrada.readObject();

            double sumaPrimero = 0;
            int contPrimero = 0;
            double sumaSegundo = 0;
            int contSegundo = 0;

            // recorremos las asignaturas para sumar las notas segun el curso
            for (Asignatura a : lista) {
                if (a.getCurso() == 1) {
                    sumaPrimero += a.getNota();
                    contPrimero++;
                } else if (a.getCurso() == 2) {
                    sumaSegundo += a.getNota();
                    contSegundo++;
                }
            }

            // calculamos las tres medias
            double mediaPrimero = sumaPrimero / contPrimero;
            double mediaSegundo = sumaSegundo / contSegundo;
            double mediaTotal = (sumaPrimero + sumaSegundo) / lista.size();

            // preparamos el mensaje con el certificado de notas
            String alumno = lista.get(0).getAlumno();
            String aula = lista.get(0).getAula();

            String resultado = "certificado de notas dam "
                    + "alumno: " + alumno + " | aula: " + aula + "\n"
                    + "media de primero: " + String.format("%.2f", mediaPrimero) + "\n"
                    + "media de segundo: " + String.format("%.2f", mediaSegundo) + "\n"
                    + "media total del ciclo: " + String.format("%.2f", mediaTotal);

            // enviamos el texto de vuelta al cliente
            salida.writeObject(resultado);

            // cerramos recursos
            entrada.close();
            salida.close();
            cliente.close();
            System.out.println("calculos enviados y conexion cerrada");

        } catch (Exception e) {
            System.out.println("error en el servidor: " + e.getMessage());
        }
    }
}