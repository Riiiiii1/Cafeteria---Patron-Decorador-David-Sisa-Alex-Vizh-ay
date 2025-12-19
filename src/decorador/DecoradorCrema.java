package decorador;

import modelos.Producto;

public class DecoradorCrema extends DecoradorProducto {
    public DecoradorCrema(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", crema";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 1.20; // Precio de la crema según requerimientos
    }
}