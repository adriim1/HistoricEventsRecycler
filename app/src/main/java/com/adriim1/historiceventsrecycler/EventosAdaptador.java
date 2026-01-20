package com.adriim1.historiceventsrecycler;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class EventosAdaptador extends RecyclerView.Adapter<EventosAdaptador.SostenDeVistas> {
    Context context;
    ArrayList<EventModel> events;

    public EventosAdaptador(Context context, ArrayList<EventModel> events) {
        this.context = context;
        this.events = events;
    }

    @NonNull
    @Override
    public SostenDeVistas onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.cv_row, parent, false);
        return new SostenDeVistas(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SostenDeVistas sosten, int position) {
        EventModel event = events.get(position);

        sosten.tvName.setText(event.getEventName());
        sosten.tvLocation.setText(event.getEventLocation());
        sosten.tvDate.setText("????"); 

        if (event.isHasFailed()) {
            sosten.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.rojillo));
        } else {
            sosten.card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.cafe));
        }

        sosten.itemView.setOnClickListener(view -> {
            Intent intent = new Intent(context, AdivinarFechaActivity.class);
            intent.putExtra("nombre_evento", event.getEventName());
            intent.putExtra("fecha_correcta", event.getEventDate());
            intent.putExtra("posicion", sosten.getAdapterPosition());

            ((Activity) context).startActivityForResult(intent, MainActivity.REQUEST_CODE_ADIVINAR);
        });
    }

    @Override
    public int getItemCount() { return events.size(); }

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