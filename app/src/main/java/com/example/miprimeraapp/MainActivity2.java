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

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //declaración de variables
        EditText txtnum1 = findViewById(R.id.txtnum1);
        EditText txtnum2 = findViewById(R.id.txtnum2);
        Button btnSuma = findViewById(R.id.btnSuma);
        Button btnResta = findViewById(R.id.btnResta);
        Button btnMultiplica = findViewById(R.id.btnMultiplica);
        Button btnDivide = findViewById(R.id.btnDivide);

        btnSuma.setOnClickListener(v -> {
            String num1 = txtnum1.getText().toString();
            String num2 = txtnum2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(this, "Completa ambos campos", Toast.LENGTH_SHORT).show();
            } else {
                int n1 = Integer.parseInt(num1);
                int n2 = Integer.parseInt(num2);
                int suma = n1 + n2;
                Toast.makeText(this, "La suma es: " + suma, Toast.LENGTH_SHORT).show();
            }
        });
        btnResta.setOnClickListener( v -> {
            String num1 = txtnum1.getText().toString();
            String num2 = txtnum2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(this, "Completa ambos campos", Toast.LENGTH_SHORT).show();
            } else {
                int n1 = Integer.parseInt(num1);
                int n2 = Integer.parseInt(num2);
                int resta = n1 - n2;
                Toast.makeText(this, "La resta es: " + resta, Toast.LENGTH_SHORT).show();
            }
        });
        btnMultiplica.setOnClickListener( v -> {
            String num1 = txtnum1.getText().toString();
            String num2 = txtnum2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(this, "Completa ambos campos", Toast.LENGTH_SHORT).show();
            } else {
                int n1 = Integer.parseInt(num1);
                int n2 = Integer.parseInt(num2);
                int multiplica = n1 * n2;
                Toast.makeText(this, "La Multiplicación es: " + multiplica, Toast.LENGTH_SHORT).show();
            }
        });
        btnDivide.setOnClickListener( v -> {
            String num1 = txtnum1.getText().toString();
            String num2 = txtnum2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(this, "Completa ambos campos", Toast.LENGTH_SHORT).show();
            } else {
                int n1 = Integer.parseInt(num1);
                int n2 = Integer.parseInt(num2);
                int divide = n1 / n2;
                Toast.makeText(this, "La división es: " + divide, Toast.LENGTH_SHORT).show();
            }
        });
    }
}