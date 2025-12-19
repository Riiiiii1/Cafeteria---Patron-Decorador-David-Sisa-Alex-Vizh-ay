
package decorador;

import modelos.Producto;


public class DecoradorPollo extends DecoradorProducto {
    public DecoradorPollo(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", pollo";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 1.50;
    }
}