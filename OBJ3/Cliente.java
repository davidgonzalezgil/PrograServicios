package OBJ3;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class Cliente {

    public static void main(String[] args) {
        String host = "localhost";
        int puerto = 5000;

        try (Socket socket = new Socket(host, puerto);
                ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
                ObjectInputStream ois = new ObjectInputStream(socket.getInputStream())) {

            ArrayList<Producto> carrito = Producto.generarCarritoCompra();

            oos.writeObject(carrito);
            oos.flush();

            String ticketRecibido = (String) ois.readObject();
            System.out.println(ticketRecibido);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}