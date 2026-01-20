package com.adriim1.historiceventsrecycler;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;

public class EventosAdaptadorRV extends RecyclerView.Adapter<EventosAdaptadorRV.SostenDeVistas> {
    Context context;
    ArrayList<EventModel> events;

    public EventosAdaptadorRV(Context context, ArrayList<EventModel> events) {
        this.context = context;
        this.events = events;
    }

    @Override
    public @NonNull SostenDeVistas onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater instanciadorXML = LayoutInflater.from(context);
        View view = instanciadorXML.inflate(R.layout.cv_row, parent, false);
        return new SostenDeVistas(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SostenDeVistas sosten, int position) {
        EventModel event = events.get(position);
        sosten.tvName.setText(event.getEventName());
        sosten.tvDate.setText(event.getEventDate());
        sosten.tvLocation.setText(event.getEventLocation());

        sosten.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                LayoutInflater inflater = LayoutInflater.from(context);
                View alertPopUpView = inflater.inflate(R.layout.event_popup, null);

                builder.setTitle(event.getEventName())
                        .setView(alertPopUpView)
                        .setPositiveButton("Continuar", (dialog, which) -> {
                            TextInputLayout añoTIL = alertPopUpView.findViewById(R.id.añoTIL);
                            String inputAño = añoTIL.getEditText().getText().toString();

                            if (inputAño.equals(event.getEventDate())) {
                                Toast.makeText(context, "¡Correcto!", Toast.LENGTH_SHORT).show();
                            } else {
                                sosten.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.rojo));
                                Toast.makeText(context, "Incorrecto. Era en " + event.getEventDate(), Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("Cancelar", null)
                        .show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public static class SostenDeVistas extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvLocation;
        CardView card;

        public SostenDeVistas(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvEventName);
            tvDate = itemView.findViewById(R.id.tvEventDate);
            tvLocation = itemView.findViewById(R.id.tvEventLocation);
            card = itemView.findViewById(R.id.eventCard);
        }
    }
}