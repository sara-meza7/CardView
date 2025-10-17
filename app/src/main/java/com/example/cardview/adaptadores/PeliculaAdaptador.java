package com.example.cardview.adaptadores;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cardview.R;
import com.example.cardview.clases.Pelicula;
import com.squareup.picasso.Picasso;

import java.util.List;

public class PeliculaAdaptador extends RecyclerView.Adapter<PeliculaAdaptador.ViewHolder> {

    private final List<Pelicula> datos;
    private List<Pelicula> dato;

    public PeliculaAdaptador(List<Pelicula> datos){
        this.datos = datos;
    }

    @NonNull
    @Override
    public PeliculaAdaptador.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pelicula, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PeliculaAdaptador.ViewHolder holder, int position) {
        Pelicula dato = datos.get(position);
        holder.bind(dato);
    }

    @Override
    public int getItemCount()  {
        return datos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView txt_titulo, txt_genero1, txt_genero2;
        ImageView img_poster;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txt_titulo = itemView.findViewById(R.id.txt_titulo);
            txt_genero1 = itemView.findViewById(R.id.txt_genero1);
            txt_genero2 = itemView.findViewById(R.id.txt_genero2);
            img_poster = itemView.findViewById(R.id.img_poster);
        }

        public void bind(Pelicula dato){
            txt_titulo.setText(dato.getTitulo());
            txt_genero1.setText(dato.getGenero1());
            txt_genero2.setText(dato.getGenero2());
            //imagen libreria
            Picasso.get().load(dato.getImagen()).into(img_poster);
        }



    }
}
