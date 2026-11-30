package OBJ2;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class servidor {

    public static void main(String[] args) {
        int puerto = 5000;

        // abrir servidor
        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado en" + puerto);

            // esperar a que un cliente se conecte y abrir los canales de comunicacion
            try (Socket clienteSocket = serverSocket.accept();
                    ObjectInputStream entrada = new ObjectInputStream(clienteSocket.getInputStream());
                    ObjectOutputStream salida = new ObjectOutputStream(clienteSocket.getOutputStream())) {

                System.out.println("cliente conectado.");

                // recibir array
                @SuppressWarnings("unchecked")
                // leer la lista que manda el cliente
                ArrayList<Casa> casasRecibidas = (ArrayList<Casa>) entrada.readObject();

                // llamar a logica
                // pasar las casas a la clase alquileres para que calcule los precios y
                // haga el texto
                String resultado = alquileres.generarInformeAlquileres(casasRecibidas);

                // devolver
                // enviar el texto con los resultados de vuelta al cliente y vaciar el canal
                salida.writeObject(resultado);
                salida.flush();
                System.out.println("Resultados enviados al cliente.");
            }

        } catch (Exception e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }
}