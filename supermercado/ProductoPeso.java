package supermercado;

public class ProductoPeso extends Producto {

    private String unidadVenta;

    public ProductoPeso(String nombre, int precio, String unidadVenta) {
        super(nombre, precio);
        this.unidadVenta = unidadVenta;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " /// Precio: $" + precio + " /// Unidad de venta: " + unidadVenta;
    }
}
