package decorador;

import modelos.Producto;

public abstract class DecoradorProducto implements Producto {
    protected Producto productoDecorado;

    public DecoradorProducto(Producto productoDecorado) {
        this.productoDecorado = productoDecorado;
    }

    @Override
    public String getDescripcion() {
        return productoDecorado.getDescripcion();
    }

    @Override
    public double getPrecio() {
        return productoDecorado.getPrecio();
    }

    @Override
    public String getTipo() {
        return productoDecorado.getTipo();
    }
}