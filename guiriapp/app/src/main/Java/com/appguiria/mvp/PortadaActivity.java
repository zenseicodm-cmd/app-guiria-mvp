package com.appguiria.mvp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class PortadaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_portada);

        Button btnEntrarCliente = findViewById(R.id.btnEntrarCliente);
        Button btnEntrarMotorizado = findViewById(R.id.btnEntrarMotorizado);
        Button btnRegistroKyc = findViewById(R.id.btnRegistroKyc);

        btnEntrarCliente.setOnClickListener(v -> {
            Intent intent = new Intent(this, ContenedorActivity.class);
            intent.putExtra("modo", "cliente");
            startActivity(intent);
        });

        btnEntrarMotorizado.setOnClickListener(v -> {
            Intent intent = new Intent(this, ContenedorActivity.class);
            intent.putExtra("modo", "motorizado");
            startActivity(intent);
        });

        btnRegistroKyc.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegistroKycActivity.class);
            startActivity(intent);
        });
    }
}
