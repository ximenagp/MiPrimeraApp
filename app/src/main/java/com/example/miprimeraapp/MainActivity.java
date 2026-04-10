package com.example.miprimeraapp;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    //Declaración de variables
    private EditText txtNombre;
    private Button btnEnviar;
    private Button btnCalculadora;
    private Button btnVelementos;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Configuración de márgenes para diseño EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicialización de vistas
        txtNombre = findViewById(R.id.txtNombre2);
        btnEnviar = findViewById(R.id.btnEnviar);
        btnCalculadora = findViewById(R.id.btnCalculadora);
        btnVelementos = findViewById(R.id.btnVelementos);

        if (btnEnviar != null && txtNombre != null) {
            btnEnviar.setOnClickListener(v -> {

                // Obtenemos el texto
                String inputOriginal = txtNombre.getText().toString().toUpperCase();

                // EJERCICIO 1: Validar si el texto está vacío (después de quitar espacios accidentales)
                if (inputOriginal.trim().isEmpty()) {
                    txtNombre.setError("Completa tu nombre");
                    Log.w(TAG, "completa el campo vacío");
                } else {
                    // EJERCICIO 2: Eliminar TODOS los espacios en blanco de la cadena
                    // .replace(" ", "") elimina los espacios entre palabras también
                    String nombreProcesado = inputOriginal.replace(" ", "");

                    // Actualizamos el campo de texto con el nombre sin espacios (opcional)
                    txtNombre.setText(nombreProcesado);
                    Log.d(TAG, "Nombre procesado con éxito: " + nombreProcesado);
                    Toast.makeText(this, "Nombre ingresado con éxito", Toast.LENGTH_SHORT).show();
                }
            });
        }
        btnCalculadora.setOnClickListener( v -> {
            Intent intent = new Intent(this, MainActivity2.class);
            startActivity(intent);
        });
        btnVelementos.setOnClickListener( v -> {
            Intent intent = new Intent(this, MainActivity3.class);
            startActivity(intent);
        });
        }
    }
}