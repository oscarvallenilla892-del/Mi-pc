package com.oscarvallenilla.mipc;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private final List<Juego> juegos = new ArrayList<>();
    private JuegosAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView lista = findViewById(R.id.listaJuegos);
        lista.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new JuegosAdapter(juegos, this::abrirJuego);
        lista.setAdapter(adapter);
        cargarJuegos();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) cargarJuegos();
    }

    private void cargarJuegos() {
        juegos.clear();
        juegos.add(new Juego("Poppy Playtime Chapter 5", "com.mobentertainment.PoppyPlaytimeChapter5"));
        juegos.add(new Juego("Roblox", "com.roblox.client"));
        juegos.add(new Juego("Free Fire", "com.dts.freefireth"));
        juegos.add(new Juego("Minecraft", "com.mojang.minecraftpe"));
        adapter.notifyDataSetChanged();
    }

    private void abrirJuego(Juego juego) {
        Intent launchIntent = getPackageManager().getLaunchIntentForPackage(juego.packageName);
        if (launchIntent != null) {
            try {
                startActivity(launchIntent);
            } catch (ActivityNotFoundException e) {
                mostrarEnTienda(juego);
            }
        } else {
            mostrarEnTienda(juego);
        }
    }

    private void mostrarEnTienda(Juego juego) {
        String url = "https://play.google.com/store/apps/details?id=" + juego.packageName;
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + juego.packageName)));
        } catch (ActivityNotFoundException e) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        }
    }
}
