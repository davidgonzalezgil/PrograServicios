package OBJ2;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class cliente {

    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 5000;

        ArrayList<Casa> listaCasas = crearListaCasas();

        // abrir conexion
        try (Socket socket = new Socket(host, puerto);
                ObjectOutputStream salida = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream entrada = new ObjectInputStream(socket.getInputStream())) {

            // enviar la lista al servidor y limpiar
            salida.writeObject(listaCasas);
            salida.flush();

            // esperar y leer el texto que nos devuelve el servidor
            String respuestaServidor = (String) entrada.readObject();
            System.out.println("valoracion");
            System.out.println(respuestaServidor);

        } catch (Exception e) {
            System.err.println("Error en el cliente: " + e.getMessage());
        }
    }

    // logica
    private static ArrayList<Casa> crearListaCasas() {
        ArrayList<Casa> casas = new ArrayList<>();
        // meter datos
        casas.add(new Casa(2, 1, false));
        casas.add(new Casa(7, 4, true));
        casas.add(new Casa(3, 2, true));
        casas.add(new Casa(1, 1, false));
        return casas;
    }
}