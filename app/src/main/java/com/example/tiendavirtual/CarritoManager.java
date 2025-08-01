package com.example.tiendavirtual;

import java.util.ArrayList;
import java.util.List;

public class CarritoManager {
    private static List<Producto> carrito = new ArrayList<>();

    public static void agregarProducto(Producto producto) {
        carrito.add(producto);
    }

    public static List<Producto> obtenerCarrito() {
        return carrito;
    }

    public static void limpiarCarrito() {
        carrito.clear();
    }
}
