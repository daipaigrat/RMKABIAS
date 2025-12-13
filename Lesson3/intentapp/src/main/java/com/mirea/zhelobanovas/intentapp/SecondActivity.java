package com.mirea.zhelobanovas.intentapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView textViewTime = findViewById(R.id.textViewTime);

        Intent intent = getIntent();
        String time = intent.getStringExtra("time");
        int square = intent.getIntExtra("square", 0);

        String message = "КВАДРАТ ЗНАЧЕНИЯ МОЕГО НОМЕРА ПО СПИСКУ В ГРУППЕ СОСТАВЛЯЕТ " +
                square + ", а текущее время " + time;
        textViewTime.setText(message);
    }
}