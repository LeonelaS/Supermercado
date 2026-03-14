package supermercado;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Supermercado {

    public static List<Producto> cargarProductos() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Bebida("Coca-Cola Zero", 1.5, 20));
        productos.add(new Bebida("Coca-Cola", 1.5, 18));
        productos.add(new ProductoHigiene("Shampoo Sedal", 500, 19));
        productos.add(new ProductoPeso("Frutillas", 64, "kilo"));
        return productos;
    }

    public static void main(String[] args) {
        List<Producto> productos = cargarProductos();

        for (Producto p : productos) {
            System.out.println(p);
        }

        System.out.println();
        System.out.println("=============================");
        System.out.println();
        System.out.println("Producto más caro: " + Collections.max(productos).getNombre());
        System.out.println();
        System.out.println("Producto más barato: " + Collections.min(productos).getNombre());
    }
}
