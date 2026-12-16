package com.example.hotelsolydescanso.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hotelsolydescanso.R;
import com.example.hotelsolydescanso.modelo.Factura;
import com.example.hotelsolydescanso.modelo.Reserva;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class FacturaAdapter extends RecyclerView.Adapter<FacturaAdapter.FacturaViewHolder> {

    public interface OnVerDetalleClickListener {
        void onVerDetalleClick(Factura factura);
    }

    private final List<Factura> facturas;
    private final OnVerDetalleClickListener listener;
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public FacturaAdapter(List<Factura> facturas, OnVerDetalleClickListener listener) {
        this.facturas = facturas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public FacturaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_factura, parent, false);
        return new FacturaViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull FacturaViewHolder holder, int position) {
        Factura f = facturas.get(position);

        String idReserva = "-";
        String numeroHabitacion = "-";
        if (!f.getReservas().isEmpty()) {
            Reserva primeraReserva = f.getReservas().get(0);
            idReserva = primeraReserva.getIdReserva();
            numeroHabitacion = String.valueOf(primeraReserva.getNumeroHabitacion());
        }

        holder.tvIdFactura.setText("Factura " + f.getIdFactura());
        holder.tvReservaFactura.setText("Reserva: " + idReserva);
        holder.tvClienteFactura.setText("Cliente: " + f.getCliente().getNombreCompleto());
        holder.tvHabitacionFactura.setText("Habitación: " + numeroHabitacion);
        holder.tvFechaFactura.setText("Fecha: " + f.getFecha().format(FORMATO_FECHA));
        holder.tvTotalFactura.setText("Total: $" + f.getTotal());

        holder.btnVerDetalleFactura.setOnClickListener(v -> {
            if (listener != null) {
                listener.onVerDetalleClick(f);
            }
        });
    }

    @Override
    public int getItemCount() {
        return facturas.size();
    }

    static class FacturaViewHolder extends RecyclerView.ViewHolder {
        TextView tvIdFactura, tvReservaFactura, tvClienteFactura, tvHabitacionFactura, tvFechaFactura, tvTotalFactura, btnVerDetalleFactura;

        FacturaViewHolder(View itemView) {
            super(itemView);
            tvIdFactura = itemView.findViewById(R.id.tvIdFactura);
            tvReservaFactura = itemView.findViewById(R.id.tvReservaFactura);
            tvClienteFactura = itemView.findViewById(R.id.tvClienteFactura);
            tvHabitacionFactura = itemView.findViewById(R.id.tvHabitacionFactura);
            tvFechaFactura = itemView.findViewById(R.id.tvFechaFactura);
            tvTotalFactura = itemView.findViewById(R.id.tvTotalFactura);
            btnVerDetalleFactura = itemView.findViewById(R.id.btnVerDetalleFactura);
        }
    }
}
