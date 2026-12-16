package com.example.hotelsolydescanso.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hotelsolydescanso.R;
import com.example.hotelsolydescanso.modelo.Reserva;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReservaCancelableAdapter extends RecyclerView.Adapter<ReservaCancelableAdapter.ReservaViewHolder> {

    public interface OnCancelarClickListener {
        void onCancelarClick(Reserva reserva);
    }

    private final List<Reserva> reservas;
    private final OnCancelarClickListener listener;
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ReservaCancelableAdapter(List<Reserva> reservas, OnCancelarClickListener listener) {
        this.reservas = reservas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ReservaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cancelar_reserva, parent, false);
        return new ReservaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservaViewHolder holder, int position) {
        Reserva r = reservas.get(position);
        holder.tvIdReserva.setText("Reserva " + r.getIdReserva());
        holder.tvHabitacion.setText("Habitación: " + r.getNumeroHabitacion());
        holder.tvFechaEntrada.setText("Entrada: " + r.getFechaEntrada().format(FORMATO_FECHA));
        holder.tvFechaSalida.setText("Salida: " + r.getFechaSalida().format(FORMATO_FECHA));
        holder.tvEstadoReserva.setText("Estado: " + r.getEstado().name());

        holder.btnCancelarReserva.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCancelarClick(r);
            }
        });
    }

    @Override
    public int getItemCount() {
        return reservas.size();
    }

    static class ReservaViewHolder extends RecyclerView.ViewHolder {
        TextView tvIdReserva, tvHabitacion, tvFechaEntrada, tvFechaSalida, tvEstadoReserva, btnCancelarReserva;

        ReservaViewHolder(View itemView) {
            super(itemView);
            tvIdReserva = itemView.findViewById(R.id.tvIdReserva);
            tvHabitacion = itemView.findViewById(R.id.tvHabitacion);
            tvFechaEntrada = itemView.findViewById(R.id.tvFechaEntrada);
            tvFechaSalida = itemView.findViewById(R.id.tvFechaSalida);
            tvEstadoReserva = itemView.findViewById(R.id.tvEstadoReserva);
            btnCancelarReserva = itemView.findViewById(R.id.btnCancelarReserva);
        }
    }
}