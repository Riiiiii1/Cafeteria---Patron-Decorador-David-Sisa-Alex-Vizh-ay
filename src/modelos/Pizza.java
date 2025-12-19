package modelos;

public class Pizza implements Producto {
    @Override
    public String getDescripcion() {
        return "Pizza sencilla";
    }

    @Override
    public double getPrecio() {
        return 5.00;
    }

    @Override
    public String getTipo() {
        return "PIZZA";
    }
}