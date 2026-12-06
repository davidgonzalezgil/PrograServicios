package OBJ3;

import java.io.Serializable;
import java.util.ArrayList;

public class Producto implements Serializable {

    String nombre;
    double precio;
    int unidades;
    private static String[] PRODUCTOS = { "Pan", "Leche", "Huevos", "Arroz", "Pasta", "Aceite de oliva",
            "Azúcar", "Sal", "Café", "Tomate frito", "Galletas", "Queso" };

    public Producto(String nombre, double precio, int unidades) {
        this.nombre = nombre;
        this.precio = precio;
        this.unidades = unidades;
    }

    public Producto() {
        this.nombre = inventarNombre();
        this.precio = inventarPrecio();
        this.unidades = inventarUnidades();
    }

    public static double inventarPrecio() {
        double min = 0.67;
        double max = 12.23;
        return min + Math.random() * (max - min);
    }

    public static String inventarNombre() {
        double min = 0.67;
        double max = PRODUCTOS.length - 1;
        int indice = (int) (min + Math.random() * (max - min));
        return PRODUCTOS[indice];
    }

    public static int inventarUnidades() {
        int min = 1;
        int max = 8;
        return (int) (min + Math.random() * (max - min));
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setUnidades(int unidades) {
        this.unidades = unidades;
    }

    // ESTO ES UN REGALO AMIGO....

    public static ArrayList<Producto> generarCarritoCompra() {
        ArrayList<Producto> productos = new ArrayList<>();
        int cantidad = (int) ((Math.random() * (5)) + 1);

        for (int i = 0; i < cantidad; i++) {
            productos.add(new Producto());
        }

        return productos;
    }

    // con api streams
    public static void mostrarInfo(ArrayList<Producto> carrito) {
        carrito.stream().forEach(producto -> System.out.println(producto.toString()));
    }

    @Override
    public String toString() {
        return "Producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", unidades=" + unidades +
                '}';
    }
}