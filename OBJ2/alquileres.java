package OBJ2;

import java.util.ArrayList;

public class alquileres {

    public static int calcularPrecioCasa(Casa c) {
        int precio = (c.getHabitaciones() * 75) + (c.getBaños() * 50);
        if (c.isTieneTrastero()) {
            precio = precio + 100;
        }
        return precio;
    }

    public static String generarInformeAlquileres(ArrayList<Casa> casas) {
        String informe = "";
        int totalAlquileres = 0;

        for (int i = 0; i < casas.size(); i++) {
            Casa c = casas.get(i);
            int precioCasa = calcularPrecioCasa(c);
            totalAlquileres = totalAlquileres + precioCasa;

            String textoTrastero;
            if (c.isTieneTrastero()) {
                textoTrastero = "con trastero";
            } else {
                textoTrastero = "sin trastero";
            }

            informe += "el alquiler de la casa con " + c.getHabitaciones() + " habitaciones, "
                    + c.getBaños() + " baño y " + textoTrastero + " vale: " + precioCasa + "\n";
        }

        informe += "total de los alquileres de las casas: " + totalAlquileres;
        return informe;
    }
}