package com.example.hazi5;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class MainActivity extends AppCompatActivity {

    ArrayAdapter<String> adapter;
    ArrayList<String> listItem;
    ArrayList<Integer> itemColors = new ArrayList<>();

    @SuppressLint("ResourceType")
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
        ListView list = findViewById(R.id.listView);
        String[] item = getResources().getStringArray(R.array.days);
        listItem = new ArrayList<>(Arrays.asList(item));

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listItem){
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View view= super.getView(position, convertView, parent);
                TextView text= view.findViewById(android.R.id.text1);
                text.setTextColor(itemColors.get(position));
                return view;
            }
        };
        list.setAdapter(adapter);
        registerForContextMenu(list);

        itemColors = new ArrayList<>();
        for (int i = 0; i < listItem.size(); i++) {
            itemColors.add(Color.WHITE);
        }


    }
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int position=info.position;
        int id = item.getItemId();
        if(id==R.id.piros){
            itemColors.set(position,Color.RED);
        }
        if(id==R.id.zold){
            itemColors.set(position,Color.GREEN);
        }
        if(id==R.id.sarga){
            itemColors.set(position,Color.YELLOW);
        }
        adapter.notifyDataSetChanged();
        return super.onContextItemSelected(item);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.option_menu, menu);
        return true;
    }
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.sort) {
            Collections.sort(listItem);
            Toast.makeText(this, "A lista rendezodott", Toast.LENGTH_SHORT).show();
            adapter.notifyDataSetChanged();
        } else if (id == R.id.delete) {
            listItem.removeAll(listItem);
            Toast.makeText(this, "A lista torlodott", Toast.LENGTH_SHORT).show();
            adapter.notifyDataSetChanged();
        }

        return true;
    }

}

