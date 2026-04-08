package com.example.miprimeraapp;

import android.os.Bundle;import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputEditText; // Importante
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        // Referenciamos el EditText interno, NO el TextInputLayout
        TextInputEditText txtnum1 = findViewById(R.id.txtnum1);
        TextInputEditText txtnum2 = findViewById(R.id.txtnum2);
        Button btnSuma = findViewById(R.id.btnSuma);

        if (btnSuma != null) {
            btnSuma.setOnClickListener(v -> {
                // Métrica de tiempo para medir rendimiento
                long startTime = System.nanoTime();

                // 1. Obtener texto y ELIMINAR ESPACIOS (Ejercicio solicitado)
                String raw1 = txtnum1.getText().toString().replace(" ", "");
                String raw2 = txtnum2.getText().toString().replace(" ", "");

                // 2. Validación de campos vacíos
                if (raw1.isEmpty() || raw2.isEmpty()) {
                    Toast.makeText(this, "Por favor llena ambos campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    // 3. Conversión segura
                    int n1 = Integer.parseInt(raw1);
                    int n2 = Integer.parseInt(raw2);
                    int resultado = n1 + n2;

                    // Mostrar resultado
                    Toast.makeText(this, "Resultado: " + resultado, Toast.LENGTH_LONG).show();
                    Log.d("SUMA", "Suma realizada: " + resultado);

                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Número inválido", Toast.LENGTH_SHORT).show();
                    Log.e("SUMA", "Error de formato: " + e.getMessage());
                }

                // Log de rendimiento
                long endTime = System.nanoTime();
                Log.d("PERFORMANCE", "Procesamiento: " + (endTime - startTime) + " ns");
            });
        }
    }
}
