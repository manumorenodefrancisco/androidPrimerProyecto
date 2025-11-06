package com.manumorenodefrancisco.first;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Integer contador = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button mainButton = findViewById(R.id.mainButton);
        TextView textView = findViewById(R.id.mainTV);
        textView.setText(0);
        TextView saludo = findViewById(R.id.saludo);

        String username = getIntent().getStringExtra("username");
        if (username != null && !username.isEmpty()) {
            saludo.setText("Hola, " + username + "!");
        } else {
            saludo.setText("Hola!");
        }
        contador = 0;
        textView.setText(String.valueOf(contador));

        mainButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contador++;
                textView.setText(contador);
            }
        });
    }
}

