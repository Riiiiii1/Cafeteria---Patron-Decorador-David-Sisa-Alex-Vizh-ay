package decorador;

import modelos.Producto;

public class DecoradorSalami extends DecoradorProducto {
    public DecoradorSalami(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", salami";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 3.00;
    }
}