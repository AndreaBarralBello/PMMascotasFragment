package com.example.mascotasfragment;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;

public class Categorias extends Fragment {
   public static ArrayList <String> listaCategorias= new ArrayList<>();


   //es la interfaz que envía la categoría seleccionada
    public interface OnDataSelectedListener {
       void OnDataSelectedCategorias(String data);
   }

   private OnDataSelectedListener listener;

    //es la referencia visual al spinner
   Spinner spcategorias;

   //es el momento en que el Fragment se engancha con MainActivity, y
    //verifica si ambos pueden comunicarse con ese aviso antes de empezar a trabaajr
    @Override
    public void onAttach(Context context) {
        super.onAttach(context);

        try{
            listener = (OnDataSelectedListener) context;
        }catch (ClassCastException e){
            listener.OnDataSelectedCategorias(context.toString()+ "implementar");
        }
    }

    @Override
    //se infla el layout
    public @Nullable View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_categorias, container, false );

        return view;
    }

    @Override
    //se trabaja sobre el layout cargado
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        //conexion
        super.onViewCreated(view, savedInstanceState);
        spcategorias = view.findViewById(R.id.spcategorias);

        //Conexion a intertet se repite en Categorias, ProductoDetalle, Productos, por eso
        //es mejor crear una interfaz


        JsonArrayRequest peticion = new JsonArrayRequest(
                "https://abarral.colexio-karbo.com/2025-27/tiendamascotas/tienda_mascotas.php",
                new Response.Listener<JSONArray>() {
                    @Override
                    //aquí cojo las categorías de mi array
                    public void onResponse(JSONArray jsonArray) {

                        //creo un arraylist vacío
                        listaCategorias= new ArrayList<>();


                        //lo recorro y voy añadiendo las categorías
                        for (int i = 0; i < jsonArray.length(); i++) {

                            JSONObject categoria = null;
                            try {
                                categoria = jsonArray.getJSONObject(i);
                                listaCategorias.add(categoria.getString("categoria"));
                            } catch (JSONException e) {
                                e.getLocalizedMessage();
                            }
                        }

                        //El array adapter coge esa lista listaCategorias y la muestra
                        //en el espiner
                        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                                getContext(),
                                android.R.layout.simple_spinner_item,
                                listaCategorias
                        );

                        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_item);
                        spcategorias.setAdapter(adaptador);


                        //ahroa que ya tenemos las categorias cargadas, que se pulse una y se guarde
                        spcategorias.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                            @Override
                            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                                if ((listener != null) && (position >= 0) && position < listaCategorias.size()){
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