package com.example.tiendavirtual;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerProductos;
    List<Producto> lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerProductos = findViewById(R.id.recyclerProductos);
        recyclerProductos.setLayoutManager(new LinearLayoutManager(this));

        // Cargar productos de ejemplo
        lista = new ArrayList<>();
        lista.add(new Producto("Camisa", "$35.000", R.drawable.camisa));
        lista.add(new Producto("Zapato", "$95.000", R.drawable.zapato));
        lista.add(new Producto("sombrero", "$70.000", R.drawable.sombrero));

        ProductoAdapter adapter = new ProductoAdapter(this,lista);
        recyclerProductos.setAdapter(adapter);

        // 🟢 Código para el botón "Ver Carrito"
        Button btnCarrito = findViewById(R.id.btnCarrito);
        btnCarrito.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CarritoActivity.class);
            startActivity(intent);
        });
    }
}
