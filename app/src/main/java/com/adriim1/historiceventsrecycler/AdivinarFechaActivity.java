package com.adriim1.historiceventsrecycler;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputLayout;

public class AdivinarFechaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adivinar_fecha);

        String nombre = getIntent().getStringExtra("nombre_evento");
        String fechaCorrecta = getIntent().getStringExtra("fecha_correcta");
        int posicion = getIntent().getIntExtra("posicion", -1);

        TextView tvTitulo = findViewById(R.id.tvPreguntaAdivinar);
        TextInputLayout tilRespuesta = findViewById(R.id.tilRespuestaFecha);
        Button btnValidar = findViewById(R.id.btnValidar);

        tvTitulo.setText("¿En qué año ocurrió:\n" + nombre + "?");

        btnValidar.setOnClickListener(v -> {
            String respuesta = tilRespuesta.getEditText().getText().toString().trim();

            if (respuesta.isEmpty()) {
                Toast.makeText(this, "Escribe un año", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra("posicion", posicion);

            if (respuesta.equals(fechaCorrecta)) {
                setResult(RESULT_OK, resultIntent);
            } else {
                setResult(RESULT_FIRST_USER, resultIntent);
            }
            finish();
        });
    }
}