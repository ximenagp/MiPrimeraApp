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

import java.util.function.BiFunction;

public class MainActivity2 extends AppCompatActivity {

    private EditText txtnum1, txtnum2;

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

        txtnum1 = findViewById(R.id.txtnum1);
        txtnum2 = findViewById(R.id.txtnum2);

        setupButton(R.id.btnSuma, "suma", (n1, n2) -> n1 + n2);
        setupButton(R.id.btnResta, "resta", (n1, n2) -> n1 - n2);
        setupButton(R.id.btnMultiplica, "multiplicación", (n1, n2) -> n1 * n2);
        setupButton(R.id.btnDivide, "división", (n1, n2) -> n2 != 0 ? n1 / n2 : null);
    }

    private void setupButton(int buttonId, String operationName, BiFunction<Integer, Integer, Integer> operation) {
        findViewById(buttonId).setOnClickListener(v -> {
            String num1Str = txtnum1.getText().toString();
            String num2Str = txtnum2.getText().toString();

            if (num1Str.isEmpty() || num2Str.isEmpty()) {
                Toast.makeText(this, "Completa ambos campos", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int n1 = Integer.parseInt(num1Str);
                int n2 = Integer.parseInt(num2Str);
                Integer result = operation.apply(n1, n2);

                if (result == null) {
                    Toast.makeText(this, "Error: División por cero", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "La " + operationName + " es: " + result, Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Ingresa números válidos", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
