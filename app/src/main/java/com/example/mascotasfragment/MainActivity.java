package com.example.mascotasfragment;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.toolbox.Volley;

public class MainActivity extends AppCompatActivity implements ProductoDetalle.OnDataSelectedListener,
        Categorias.OnDataSelectedListener, Productos.OnDataSelectedListener {

    // 1. Variable para recordar qué categoría estaba viendo el usuario
    private String categoriaActual = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ConexionInternet.queue = Volley.newRequestQueue(this);
    }

    @Override
    public void OnDataSelectedCategorias(String categoriaElegida) {
        // 2. Guardamos la categoría elegida antes de abrir Productos
        categoriaActual = categoriaElegida;

        Productos fragmentoProductos = new Productos();

        Bundle bundle = new Bundle();
        bundle.putString("categoria", categoriaElegida);
        fragmentoProductos.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainerView2, fragmentoProductos)
                .commit();
    }

    @Override
    public void OnDataSelectedProductoDetalle(String data) {
        // 3. Al volver, le pasamos 'categoriaActual' (en lugar de 'data')
        Productos fragmentoProductos = new Productos();

        Bundle bundle = new Bundle();
        bundle.putString("categoria", categoriaActual);
        fragmentoProductos.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainerView2, fragmentoProductos)
                .commit();
    }

    @Override
    public void OnDataSelectedProductos(String url) {
        ProductoDetalle fragmentoProductoDetalle = new ProductoDetalle();

        Bundle bundle = new Bundle();
        bundle.putString("url_imagen", url);
        fragmentoProductoDetalle.setArguments(bundle);

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainerView2, fragmentoProductoDetalle)
                .commit();
    }
}