package OBJ3;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Servidor {

    public static void main(String[] args) {
        int puerto = 5000;
        double IVA = 0.21;

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
            while (true) {
                try (Socket socket = serverSocket.accept();
                        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
                        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream())) {

                    ArrayList<Producto> carrito = (ArrayList<Producto>) ois.readObject();

                    String ticket = "";
                    double subtotal = 0;

                    for (Producto p : carrito) {
                        double sub = p.getPrecio() * p.getUnidades();
                        subtotal += sub;
                        ticket += p.getNombre() + " " + p.getUnidades() + " " + p.getPrecio() + " " + sub + "\n";
                    }

                    double total = subtotal + subtotal * IVA;
                    ticket += "Subtotal " + subtotal + "\n";
                    ticket += "Total " + total;

                    oos.writeObject(ticket);
                    oos.flush();

                } catch (ClassNotFoundException | IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}