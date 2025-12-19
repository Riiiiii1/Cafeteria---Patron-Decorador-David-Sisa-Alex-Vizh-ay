package decorador;

import modelos.Producto;

public class DecoradorAzucar extends DecoradorProducto {
    public DecoradorAzucar(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", azúcar";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 0.50;
    }
}