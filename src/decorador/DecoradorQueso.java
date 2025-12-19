package decorador;

import modelos.Producto;

public class DecoradorQueso extends DecoradorProducto {
    public DecoradorQueso(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", queso";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 1.00;
    }
}