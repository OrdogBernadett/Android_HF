package com.example.hazi_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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

        EditText szam1 = findViewById(R.id.szam1);
        EditText szam2 = findViewById(R.id.szam2);
        TextView eredmeny = findViewById(R.id.eredmeny);
        Button ossz = findViewById(R.id.osszeadas);
        Button kiv = findViewById(R.id.kivonas);
        Button szor = findViewById(R.id.szorzas);
        Button osszt = findViewById(R.id.osztas);

        ossz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double megoldas = Double.parseDouble(szam1.getText().toString()) +
                            Double.parseDouble(szam2.getText().toString());
                    eredmeny.setText(Double.toString(megoldas));
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        kiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double megoldas = Double.parseDouble(szam1.getText().toString()) -
                            Double.parseDouble(szam2.getText().toString());
                    eredmeny.setText(Double.toString(megoldas));
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        szor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double megoldas = Double.parseDouble(szam1.getText().toString()) *
                            Double.parseDouble(szam2.getText().toString());
                    eredmeny.setText(Double.toString(megoldas));
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        osszt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    double megoldas = Double.parseDouble(szam1.getText().toString()) /
                            Double.parseDouble(szam2.getText().toString());
                    eredmeny.setText(Double.toString(megoldas));
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}