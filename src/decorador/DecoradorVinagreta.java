package decorador;

import modelos.Producto;

public class DecoradorVinagreta extends DecoradorProducto {
    public DecoradorVinagreta(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", vinagreta";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 0.50;
    }
}