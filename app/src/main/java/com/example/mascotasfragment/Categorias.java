package com.example.mascotasfragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class Categorias extends Fragment {

    public static ArrayList<String> listaCategorias = new ArrayList<>();

    public interface OnDataSelectedListener {
        void OnDataSelectedCategorias(String data);
    }

    private OnDataSelectedListener listener;

    // 1. Aquí SOLO declaramos la variable (sin view.findViewById)
    Spinner spcategorias;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        if (context instanceof OnDataSelectedListener) {
            listener = (OnDataSelectedListener) context;
        } else {
            throw new ClassCastException(context.toString() + " debe implementar OnDataSelectedListener");
        }
    }

    @Override
    public @Nullable View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_categorias, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 2. Aquí sí existe 'view', así que enlazamos el Spinner
        spcategorias = view.findViewById(R.id.spcategorias);

        JsonArrayRequest peticion = new JsonArrayRequest(
                "https://abarral.colexio-karbo.com/2025-27/tiendamascotas/tienda_mascotas.php",
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        listaCategorias = new ArrayList<>();

                        for (int i = 0; i < jsonArray.length(); i++) {
                            try {
                                JSONObject categoriaObj = jsonArray.getJSONObject(i);
                                String nombreCategoria = categoriaObj.getString("categoria");

                                // Evitamos que salgan categorías duplicadas en el Spinner
                                if (!listaCategorias.contains(nombreCategoria)) {
                                    listaCategorias.add(nombreCategoria);
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }

                        // 3. Usa R.layout.spinner_item (SIN 'android.' delante)
                        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                                requireContext(),
                                R.layout.spinner_item,
                                listaCategorias
                        );

                        adaptador.setDropDownViewResource(R.layout.spinner_item);
                        spcategorias.setAdapter(adaptador);

                        spcategorias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                            @Override
                            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                                if (listener != null && position >= 0 && position < listaCategorias.size()) {
                                    String categoriaElegida = listaCategorias.get(position);
                                    listener.OnDataSelectedCategorias(categoriaElegida);
                                }
                            }

                            @Override
                            public void onNothingSelected(AdapterView<?> parent) {
                            }
                        });
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                    }
                }
        );

        ConexionInternet.queue.add(peticion);
    }
}