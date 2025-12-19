package decorador;

import modelos.Producto;

public class DecoradorTomate extends DecoradorProducto {
    
    public DecoradorTomate(Producto productoDecorado) {
        super(productoDecorado);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + ", tomate";
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + 1.10; 
    }
}