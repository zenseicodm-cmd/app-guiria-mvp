package com.appguiria.mvp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ContenedorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contenedor);

        String modo = getIntent().getStringExtra("modo");
        if (modo == null) {
            modo = "cliente";
        }

        TextView tvModo = findViewById(R.id.tvModoActual);
        tvModo.setText("Modo activo: " + modo);
    }
}
