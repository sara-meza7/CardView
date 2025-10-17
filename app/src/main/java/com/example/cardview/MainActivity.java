package com.example.cardview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cardview.adaptadores.PeliculaAdaptador;
import com.example.cardview.clases.Pelicula;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    RecyclerView rcv_peliculas;
    List<Pelicula> listaPelicula = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rcv_peliculas = findViewById(R.id.rcv_peliculas);


        Pelicula peli1 = new Pelicula(
                "Dune: Part Two",
                "Ciencia Ficción",
                "Fantasia",
                "https://image.tmdb.org/t/p/w500/8b8R8l88Qje9dn9OE8Ya0oYZXEn.jpg"
        );

        Pelicula peli2 = new Pelicula(
                "Godzilla x Kong: The New Empire",
                "Acción",
                "Ciencia ficción",
                "https://image.tmdb.org/t/p/w500/v4uvGFAc9Aau5WcNr23DP2d12iG.jpg"
        );

        Pelicula peli3 = new Pelicula(
                "Kung Fu Panda 4",
                "Animación",
                "Comedia",
                "https://image.tmdb.org/t/p/w500/kDp1vUB0mY0Qc36bvB4yAYI7X2A.jpg"
        );

        Pelicula peli4 = new Pelicula(
                "Kingdom of the Planet of the Apes",
                "Ciencia ficción",
                "Aventura",
                "https://image.tmdb.org/t/p/w500/gKkl37BQuKTanygYQG1pyYgLVgf.jpg"
        );


        Pelicula peli5 = new Pelicula(
                "The Fall Guy",
                "Acción",
                "Comedia",
                "https://image.tmdb.org/t/p/w500/oI4yUvG0s2Tz9iFzQ2X21I5sRIg.jpg"
        );

        Pelicula peli6 = new Pelicula(
                "Inside Out 2",
                "Animación",
                "Familia",
                "https://image.tmdb.org/t/p/w500/gMBd3YV1s7B5A0Gu2f91eU5eGgK.jpg"
        );


        listaPelicula.add(peli1);
        listaPelicula.add(peli2);
        listaPelicula.add(peli3);
        listaPelicula.add(peli4);
        listaPelicula.add(peli5);
        listaPelicula.add(peli6);


        rcv_peliculas.setLayoutManager(new LinearLayoutManager(this));
        rcv_peliculas.setAdapter(new PeliculaAdaptador(listaPelicula));
    }
}