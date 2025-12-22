package com.example.hazi3_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Product> productList = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView etCode = findViewById(R.id.etCode);
        TextView etName = findViewById(R.id.etName);
        TextView etPrice = findViewById(R.id.etPrice);
        TextView tvProducts = findViewById(R.id.tvProducts);

        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnCancel = findViewById(R.id.btnCancel);
        Button btnShow = findViewById(R.id.btnShow);



        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!etCode.getText().toString().isEmpty() && !etName.getText().toString().isEmpty()
                        && !etPrice.getText().toString().isEmpty()) {
                    Product product = new Product(etCode.getText().toString(),
                            etName.getText().toString(),
                            etPrice.getText().toString());
                    productList.add(product);
                    Toast.makeText(MainActivity.this, "Product added", Toast.LENGTH_SHORT).show();
                    ;
                } else {
                    Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                    ;
                }
            }
        });
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etCode.setText("");
                etName.setText("");
                etPrice.setText("");
            }
        });

        btnShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(productList.isEmpty()){
                    tvProducts.setText("not products");
                }else {
                    Product text=productList.get(0);
                    tvProducts.setText(text.name + " "+ text.code + " "+ text.price);
                }
            }
        });

    }
}