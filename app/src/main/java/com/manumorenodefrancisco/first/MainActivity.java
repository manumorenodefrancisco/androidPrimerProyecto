package com.manumorenodefrancisco.first;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.manumorenodefrancisco.first.databinding.ActivityMainBinding;
import com.manumorenodefrancisco.first.ui.frmanager.Paginador;
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;


    private Paginador paginador;
    private int contador = 0;
    private TextView mainTV;
    private ViewPager viewPager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mainTV = findViewById(R.id.mainTV);
        Button mainButton = findViewById(R.id.mainButton);
        viewPager = findViewById(R.id.ViewPager);

        String nombre = getIntent().getStringExtra("nombre");

        if (nombre != null) {
            mainTV.setText("Hola, " + nombre);
        } else {
            mainTV.setText(String.valueOf(contador));
        }
        mainButton.setOnClickListener(v -> mainTV.setText(String.valueOf(++contador)));
        paginador = new Paginador(this, getSupportFragmentManager());
        viewPager.setAdapter(paginador);
    }
}


