package com.oscarvallenilla.mipc;

import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class JuegosAdapter extends RecyclerView.Adapter<JuegosAdapter.JuegoViewHolder> {
    public interface OnJuegoClickListener {
        void onJuegoClick(Juego juego);
    }

    private final List<Juego> listaJuegos;
    private final OnJuegoClickListener listener;

    public JuegosAdapter(List<Juego> listaJuegos, OnJuegoClickListener listener) {
        this.listaJuegos = listaJuegos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JuegoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_juego, parent, false);
        return new JuegoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull JuegoViewHolder holder, int position) {
        Juego juego = listaJuegos.get(position);
        holder.txtNombre.setText(juego.nombre);

        PackageManager pm = holder.itemView.getContext().getPackageManager();
        try {
            Drawable icono = pm.getApplicationIcon(juego.packageName);
            holder.imgIcono.setImageDrawable(icono);
            holder.txtEstado.setText(R.string.game_installed);
            holder.txtEstado.setTextColor(holder.itemView.getContext().getColor(R.color.installed));
        } catch (PackageManager.NameNotFoundException e) {
            holder.imgIcono.setImageResource(android.R.drawable.sym_def_app_icon);
            holder.txtEstado.setText(R.string.game_not_installed);
            holder.txtEstado.setTextColor(holder.itemView.getContext().getColor(R.color.not_installed));
        }

        holder.itemView.setOnClickListener(v -> listener.onJuegoClick(juego));
    }

    @Override
    public int getItemCount() {
        return listaJuegos.size();
    }

    static class JuegoViewHolder extends RecyclerView.ViewHolder {
        final ImageView imgIcono;
        final TextView txtNombre;
        final TextView txtEstado;

        JuegoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgIcono = itemView.findViewById(R.id.imgIconoJuego);
            txtNombre = itemView.findViewById(R.id.txtNombreJuego);
            txtEstado = itemView.findViewById(R.id.txtEstadoJuego);
        }
    }
}
