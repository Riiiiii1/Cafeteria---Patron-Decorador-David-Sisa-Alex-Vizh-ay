package modelos;

public class Ensalada implements Producto {
    @Override
    public String getDescripcion() {
        return "Ensalada sencilla";
    }

    @Override
    public double getPrecio() {
        return 3.00;
    }

    @Override
    public String getTipo() {
        return "ENSALADA";
    }
}