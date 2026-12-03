package com.example.mascotasfragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;
import com.android.volley.toolbox.JsonArrayRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Productos extends Fragment {

    public interface OnDataSelectedListener {
        void OnDataSelectedProductos(String data);
    }

    private String categoriaSeleccionada;
    private OnDataSelectedListener listener;
    private LinearLayout contenedorLista;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnDataSelectedListener) {
            listener = (OnDataSelectedListener) context;
        } else {
            throw new ClassCastException(context + " debe implementar Productos.OnDataSelectedListener");
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            categoriaSeleccionada = getArguments().getString("categoria");
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_productos, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        contenedorLista = view.findViewById(R.id.contenedorListaProductos);
        cargarProductos();
    }

    private void cargarProductos() {
        if (categoriaSeleccionada == null) {
            return;
        }

        String url = "https://abarral.colexio-karbo.com/2025-27/tiendamascotas/tienda_mascotas.php";

        JsonArrayRequest peticion = new JsonArrayRequest(
                url,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        contenedorLista.removeAllViews();

                        for (int i = 0; i < jsonArray.length(); i++) {
                            try {
                                JSONObject producto = jsonArray.getJSONObject(i);

                                if (producto.has("categoria") &&
                                        producto.getString("categoria").equalsIgnoreCase(categoriaSeleccionada)) {
                                    inflarProducto(producto);
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        if (getContext() != null) {
                            Toast.makeText(getContext(), "Error al cargar productos", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        ConexionInternet.queue.add(peticion);
    }

    private void inflarProducto(JSONObject producto) {
        if (getContext() == null) {
            return;
        }

        View fila = LayoutInflater.from(getContext())
                .inflate(R.layout.item_productos, contenedorLista, false);

        ImageView imProducto = fila.findViewById(R.id.imProducto);
        TextView tvNombre = fila.findViewById(R.id.tvNombre);
        EditText tvDescripcion = fila.findViewById(R.id.tvDescripcion);

        String nombre = producto.optString("nombre", "Sin nombre");
        String descripcion = producto.optString("descripcion", "");
        String idProducto = producto.optString("Aid", "");

        // URL construida limpiamente concatenando la variable idProducto
        String urlImagen = "https://abarral.colexio-karbo.com/2025-27/tiendamascotas/imagenes/" + idProducto + ".jpg";

        tvNombre.setText(nombre);
        tvDescripcion.setText(descripcion);

        ImageRequest imageRequest = new ImageRequest(
                urlImagen,
                new Response.Listener<Bitmap>() {
                    @Override
                    public void onResponse(Bitmap bitmap) {
                        imProducto.setImageBitmap(bitmap);
                    }
                },
                0,
                0,
                ImageView.ScaleType.CENTER_CROP,
                Bitmap.Config.RGB_565,
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("TIENDA", "Error imagen (" + urlImagen + "): " + error.toString());
                    }
                }
        );

        // Añadimos la petición a la cola de Volley para descargar la foto
        ConexionInternet.queue.add(imageRequest);

        fila.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.OnDataSelectedProductos(urlImagen);
                }
            }
        });

        contenedorLista.addView(fila);
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}