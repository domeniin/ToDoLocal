package com.example.recyclerviewapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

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

        RecyclerView recyclerView = findViewById(R.id.recyclerView);

        // Lista di stringhe da mostrare
        String[] studenti = {"Anna", "Marco", "Giulia", "Luca", "Sara"};
        int[] immagini = {
                R.drawable.ic_user_2,
                R.drawable.ic_user_3,
                R.drawable.ic_user_1,
                R.drawable.ic_user_3,
                R.drawable.ic_user_2
        };

        // Impostiamo LayoutManager (lista verticale)
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Colleghiamo l'adapter
        recyclerView.setAdapter(new MyAdapter(studenti,immagini));
    }
}