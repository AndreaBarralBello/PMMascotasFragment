package com.example.mascotasfragment;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class Productos extends Fragment {

    //Cualquier clase que quiera escuchar lo que pase en Productos tiene que
    //comprometerse a tener el método OnDataSelectedListener
    public interface OnDataSelectedListener {
        void OnDataSelectedProductos(String data);
    }

    private String categoriaSeleccionada;
    //es la referencia al objeto listener que va a escuchar los eventos de este fragmento
    //que es la MainActivity, para luego ponder enviar como parámetro la categoría elegida
    private OnDataSelectedListener listener;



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
    public void onCreate (@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        if (getArguments() != null){
            categoriaSeleccionada = getArguments().getString("categoria");
        }
    }


}