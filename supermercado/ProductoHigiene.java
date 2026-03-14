package supermercado;

public class ProductoHigiene extends Producto {

    private int contenido;

    public ProductoHigiene(String nombre, int contenido, int precio) {
        super(nombre, precio);
        this.contenido = contenido;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " /// Contenido: " + contenido + "ml /// Precio: $" + precio;
    }
}
