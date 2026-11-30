package OBJ2;

import java.io.Serializable;

public class Casa implements Serializable {
    private int habitaciones;
    private int baños;
    private boolean tieneTrastero;

    public Casa(int habitaciones, int banos, boolean tieneTrastero) {
        this.habitaciones = habitaciones;
        this.baños = banos;
        this.tieneTrastero = tieneTrastero;
    }

    public int getHabitaciones() {
        return habitaciones;
    }

    public int getBaños() {
        return baños;
    }

    public boolean isTieneTrastero() {
        return tieneTrastero;
    }
}