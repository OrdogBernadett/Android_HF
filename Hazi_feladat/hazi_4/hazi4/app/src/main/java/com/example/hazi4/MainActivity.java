package com.example.hazi4;

import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity{

    CustomListAdapter adapter;
    String[] nameArray={"EUR" , "USD", "GBP", "AUD", "CAD","CHF", "HUF"};
    String[] currencyArray={"Euro", "Dolar american", "Lira sterlina", "Dolar australian",
            "Dolar australian", "Frank evetian", "Forint maghiar"};
    String[] cumparaArray= {"4,4100RON", "3,9750RON", "6,1250Ron", "2,9600RON", "3,0950RON",
            "4,2300RON", "0,0136RON"};
    String[] vindaArray={"4,5500RON", "4,1450RON", "6,3550RON", "3,0600RON", "3,2650RON",
            "4,3300RON", "0,0146RON"};

    Integer[] imageArray={
            R.drawable.eu, R.drawable.usa, R.drawable.brit, R.drawable.ujzeland,
            R.drawable.canada, R.drawable.svajc, R.drawable.magyar
    };

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        adapter = new CustomListAdapter(
                this, R.layout.list_item,nameArray,currencyArray,cumparaArray,vindaArray,
                imageArray
        );
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            TextView bitPrice = view.findViewById(R.id.bit_price);
            TextView AskPrice = view.findViewById(R.id.ask_price);
            TextView bid = view.findViewById(R.id.bid);
            TextView ask = view.findViewById(R.id.ask);

            bitPrice.setVisibility(View.VISIBLE);
            AskPrice.setVisibility(View.VISIBLE);
            bid.setVisibility(View.VISIBLE);
            ask.setVisibility(View.VISIBLE);
        });
    };

}