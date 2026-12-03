package com.example.mascotasfragment;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

public class MainActivity extends AppCompatActivity implements ProductoDetalle.OnDataSelectedListener,
Categorias.OnDataSelectedListener, Productos.OnDataSelectedListener{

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
        //Creo el objeto fragmentoProductos
        Productos fragmentoProductos = new Productos();

        //Le paso a la clase Productos la información
        Bundle bundle = new Bundle();
        bundle.putString("categoria", categoriaElegida);
        fragmentoProductos.setArguments(bundle);

        //Mostramos en pantalla la categoría seleccionada
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainerView2, fragmentoProductos)
                .commit();
    }


    @Override
    public void OnDataSelectedProductoDetalle(String data) {

    }

    @Override
    public void OnDataSelectedProductos(String data) {

    }
}