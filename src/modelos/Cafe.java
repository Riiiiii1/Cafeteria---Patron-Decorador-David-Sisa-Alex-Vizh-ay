package modelos;

public class Cafe implements Producto {
    @Override
    public String getDescripcion() {
        return "Café";
    }

    @Override
    public double getPrecio() {
        return 2.20;
    }

    @Override
    public String getTipo() {
        return "CAFE";
    }
}