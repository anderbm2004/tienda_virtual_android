// CarritoActivity.java
package com.example.tiendavirtual;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class CarritoActivity extends AppCompatActivity {

    private TextView textCarrito;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        textCarrito = findViewById(R.id.textCarrito);

        List<Producto> productosCarrito = CarritoManager.obtenerCarrito();

        StringBuilder builder = new StringBuilder();
        for (Producto p : productosCarrito) {
            builder.append("• ").append(p.getNombre())
                    .append(" - $").append(p.getPrecio()).append("\n");
        }

        textCarrito.setText(builder.toString());
    }
}
