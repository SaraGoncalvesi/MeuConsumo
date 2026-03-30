package com.example.meuconsumo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etDistancia, etConsumo;
    Button btnCalcular;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etDistancia = findViewById(R.id.etDistancia);
        etConsumo = findViewById(R.id.etConsumo);
        btnCalcular = findViewById(R.id.btnCalcular);
        tvResultado = findViewById(R.id.tvResultado);

        btnCalcular.setOnClickListener(v -> {

            String distanciaStr = etDistancia.getText().toString();
            String consumoStr = etConsumo.getText().toString();

            if (distanciaStr.isEmpty() || consumoStr.isEmpty()) {
                tvResultado.setText("Preencha todos os campos!");
                return;
            }

            double distancia = Double.parseDouble(distanciaStr);
            double consumo = Double.parseDouble(consumoStr);

            if (consumo <= 0) {
                tvResultado.setText("Consumo inválido!");
                return;
            }

            double litros = distancia / consumo;

            tvResultado.setText(
                    String.format("Você precisará de %.2f litros", litros)
            );
        });
    }
}