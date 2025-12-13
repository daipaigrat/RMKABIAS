package com.mirea.zhelobanovas.favoritebook;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ShareActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_share);

        TextView textDevBook = findViewById(R.id.textDevBook);
        TextView textDevQuote = findViewById(R.id.textDevQuote);
        EditText editTextBook = findViewById(R.id.editTextBook);
        EditText editTextQuote = findViewById(R.id.editTextQuote);
        Button buttonSend = findViewById(R.id.buttonSend);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String bookName = extras.getString(MainActivity.BOOK_NAME_KEY);
            String quotesName = extras.getString(MainActivity.QUOTES_KEY);
            textDevBook.setText("Любимая книга разработчика: " + bookName);
            textDevQuote.setText("Цитата: " + quotesName);
        }

        buttonSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userBook = editTextBook.getText().toString();
                String userQuote = editTextQuote.getText().toString();
                String message = "Название Вашей любимой книги: " + userBook + ". Цитата: " + userQuote;

                Intent data = new Intent();
                data.putExtra(MainActivity.USER_MESSAGE, message);
                setResult(Activity.RESULT_OK, data);
                finish();
            }
        });
    }
}