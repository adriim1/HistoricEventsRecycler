package com.adriim1.historiceventsrecycler;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<EventModel> listaEventos;
    EventosAdaptador adaptador;
    public static final int REQUEST_CODE_ADIVINAR = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.historicEventRecycler);

        listaEventos = new ArrayList<>();

        String[] nombres = getResources().getStringArray(R.array.event_names);
        String[] fechas = getResources().getStringArray(R.array.event_dates);
        String[] lugares = getResources().getStringArray(R.array.event_locations);

        for (int i = 0; i < nombres.length; i++) {
            listaEventos.add(new EventModel(nombres[i], fechas[i], lugares[i]));
        }

        adaptador = new EventosAdaptador(this, listaEventos);
        recyclerView.setAdapter(adaptador);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_ADIVINAR && data != null) {
            int posicion = data.getIntExtra("posicion", -1);
            if (posicion == -1) return;

            if (resultCode == RESULT_OK) {
                listaEventos.remove(posicion);
                adaptador.notifyItemRemoved(posicion);
                Toast.makeText(this, "¡Correcto! Evento superado.", Toast.LENGTH_SHORT).show();
            }
            else if (resultCode == RESULT_FIRST_USER) {
                listaEventos.get(posicion).setHasFailed(true);
                adaptador.notifyItemChanged(posicion);
                Toast.makeText(this, "¡Fallaste! Inténtalo de nuevo más tarde.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}