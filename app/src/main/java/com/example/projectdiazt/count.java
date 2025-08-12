package com.example.projectdiazt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class count extends AppCompatActivity {

    private int angka =0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_count);

        TextView textView2 =findViewById(R.id.textView1);
        Button buttonTambah =findViewById(R.id.button);
        Button button3Reset =findViewById(R.id.button3);

        buttonTambah.setOnClickListener(v -> {
            angka++;
            textView2.setText(String.valueOf(angka));
        });
        button3Reset.setOnClickListener(v -> {
            angka=0;
            Toast.makeText(count.this, "Sukses berhasil josjis", Toast.LENGTH_SHORT).show();
            textView2.setText(String.valueOf(angka));
        });


        Button kembali = findViewById(R.id.buttonK);
        kembali.setOnClickListener(v-> {
                    Intent intent = new Intent(count.this, MainActivity.class);
                    startActivity(intent);
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}