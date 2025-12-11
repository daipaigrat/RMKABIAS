package com.mirea.zhelobanovas.toastapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickShowToast(View view) {
        EditText editText = findViewById(R.id.editText);
        String text = editText.getText().toString();
        int count = text.length();

        String message = "СТУДЕНТ № 1 ГРУППА БСБО-01-21 Количество символов - " + count;
        Toast toast = Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG);
        toast.show();
    }
}