package com.david.actividad8;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Aquí puedes inicializar tus vistas y manejar eventos
        // Ejemplo básico:
        Button btnTest = findViewById(R.id.btn_test);
        if (btnTest != null) {
            btnTest.setOnClickListener(v -> {
                Toast.makeText(this, "Botón presionado", Toast.LENGTH_SHORT).show();
            });
        }
    }
}