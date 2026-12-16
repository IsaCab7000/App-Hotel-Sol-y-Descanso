package com.example.hotelsolydescanso.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hotelsolydescanso.R;
import com.example.hotelsolydescanso.modelo.Habitacion;

import java.util.List;

public class Habitacionadapter extends RecyclerView.Adapter<Habitacionadapter.HabitacionViewHolder> {

    private final List<Habitacion> habitaciones;

    public Habitacionadapter(List<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }

    @NonNull
    @Override
    public HabitacionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_habitacion, parent, false);
        return new HabitacionViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull HabitacionViewHolder holder, int position) {
        Habitacion h = habitaciones.get(position);
        holder.tvNumeroHabitacion.setText("Habitación " + h.getCodigo());
        holder.tvTipoHabitacion.setText("Tipo: " + h.getTipo().name());
        holder.tvCapacidadHabitacion.setText("Tarifa base: $" + h.getTarifaBase());
        holder.tvEstadoHabitacion.setText("Estado: " + h.getEstado().name());
    }

    @Override
    public int getItemCount() {
        return habitaciones.size();
    }

    static class HabitacionViewHolder extends RecyclerView.ViewHolder {
        TextView tvNumeroHabitacion, tvTipoHabitacion, tvCapacidadHabitacion, tvEstadoHabitacion;

        HabitacionViewHolder(View itemView) {
            super(itemView);
            tvNumeroHabitacion = itemView.findViewById(R.id.tvNumeroHabitacion);
            tvTipoHabitacion = itemView.findViewById(R.id.tvTipoHabitacion);
            tvCapacidadHabitacion = itemView.findViewById(R.id.tvCapacidadHabitacion);
            tvEstadoHabitacion = itemView.findViewById(R.id.tvEstadoHabitacion);
        }
    }
}