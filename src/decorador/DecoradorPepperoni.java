package decorador;

import modelos.Producto;

public class DecoradorPepperoni extends DecoradorProducto {
    public DecoradorPepperoni(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", pepperoni";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 1.10;
    }
}