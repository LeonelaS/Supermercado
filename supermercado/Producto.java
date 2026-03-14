package supermercado;

public abstract class Producto implements Comparable<Producto> {

    protected String nombre;
    protected int precio;

    public Producto(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecio() {
        return precio;
    }

    @Override
    public int compareTo(Producto otro) {
        return Integer.compare(this.precio, otro.precio);
    }

    @Override
    public abstract String toString();
}
