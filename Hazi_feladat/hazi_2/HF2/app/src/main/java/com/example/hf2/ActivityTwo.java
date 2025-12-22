package com.example.hf2;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityTwo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_two);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainLayout2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Log.d("Status", "ActivityTwo:onCreate");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("Status", "ActivityTwo:onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("Status", "ActivityTwo:onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("Status", "ActivityTwo:onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("Status", "ActivityTwo:onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("Status", "ActivityTwo:onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("Status", "ActivityTwo:onDestroy");
    }
}
