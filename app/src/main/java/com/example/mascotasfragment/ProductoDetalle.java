package com.example.mascotasfragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;

public class ProductoDetalle extends Fragment {

    public interface OnDataSelectedListener {
        void OnDataSelectedProductoDetalle(String data);
    }

    private String urlImagen;
    private OnDataSelectedListener listener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnDataSelectedListener) {
            listener = (OnDataSelectedListener) context;
        } else {
            throw new ClassCastException(context + " debe implementar ProductoDetalle.OnDataSelectedListener");
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            urlImagen = getArguments().getString("url_imagen");
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_producto_detalle, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Asegúrate de que estos IDs coinciden con los de tu fragment_producto_detalle.xml
        ImageView imProductoDetalle = view.findViewById(R.id.imProducto);
        Button btnVolver = view.findViewById(R.id.btnVolver);

        // 1. Descargamos y mostramos la foto grande
        if (urlImagen != null && !urlImagen.isEmpty()) {
            cargarImagen(urlImagen, imProductoDetalle);
        }

        // 2. Al pulsar volver, avisamos al MainActivity
        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.OnDataSelectedProductoDetalle("volver");
                }
            }
        });
    }

    private void cargarImagen(String url, ImageView imageView) {
        ImageRequest imageRequest = new ImageRequest(
                url,
                new Response.Listener<Bitmap>() {
                    @Override
                    public void onResponse(Bitmap bitmap) {
                        imageView.setImageBitmap(bitmap);
                    }
                },
                0, 0, ImageView.ScaleType.CENTER_INSIDE, Bitmap.Config.RGB_565,
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Andrea", "Error cargando imagen detalle: " + error.toString());
                    }
                }
        );

        ConexionInternet.queue.add(imageRequest);
    }

    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;
    }
}