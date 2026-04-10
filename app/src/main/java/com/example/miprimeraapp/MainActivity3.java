package com.example.miprimeraapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    private EditText txtNombre, txtPass1, txtPass2, txtNum1;
    private Button btnEnviar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inicialización de componentes
        txtNombre = findViewById(R.id.txtNombre);
        txtPass1 = findViewById(R.id.txtPass1);
        txtPass2 = findViewById(R.id.txtPass2);
        txtNum1 = findViewById(R.id.txtNum1);
        btnEnviar = findViewById(R.id.btnEnviar);

        btnEnviar.setOnClickListener(v -> validarYEnviar());
    }

    /**
     * Valida los campos del formulario y muestra un mensaje con los datos.
     */
    private void validarYEnviar() {
        String nombre = txtNombre.getText().toString().trim();
        String pass1 = txtPass1.getText().toString().trim();
        String pass2 = txtPass2.getText().toString().trim();
        String numero = txtNum1.getText().toString().trim();

        // 1. Validar campos vacíos
        if (nombre.isEmpty() || pass1.isEmpty() || pass2.isEmpty() || numero.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Validar que las contraseñas coincidan
        if (!pass1.equals(pass2)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            txtPass2.setError("Las contraseñas deben ser iguales");
            return;
        }

        // 3. Mostrar éxito y datos (excluyendo contraseñas por seguridad en un caso real)
        String mensaje = "Registro exitoso:\n" +
                "Nombre: " + nombre + "\n" +
                "Número: " + numero;

        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        
        // Opcional: Limpiar campos después de enviar
        // limpiarCampos();
    }
}
