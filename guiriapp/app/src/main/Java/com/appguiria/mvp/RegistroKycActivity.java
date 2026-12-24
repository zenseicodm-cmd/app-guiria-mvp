package com.appguiria.mvp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegistroKycActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_kyc);

        EditText etNombre = findViewById(R.id.etNombreKyc);
        EditText etCedula = findViewById(R.id.etCedulaKyc);
        EditText etTelefono = findViewById(R.id.etTelefonoKyc);
        Button btnEnviar = findViewById(R.id.btnEnviarKyc);

        btnEnviar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String cedula = etCedula.getText().toString().trim();
            String telefono = etTelefono.getText().toString().trim();

            if (nombre.isEmpty() || cedula.isEmpty() || telefono.isEmpty()) {
                Toast.makeText(this, "Completa todos los datos KYC", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Registro KYC guardado (MVP)", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
