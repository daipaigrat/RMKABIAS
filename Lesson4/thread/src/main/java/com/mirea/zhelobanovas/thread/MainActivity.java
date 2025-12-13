package com.mirea.zhelobanovas.thread;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.mirea.zhelobanovas.thread.databinding.ActivityMainBinding;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private int counter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Thread mainThread = Thread.currentThread();
        binding.textView.setText("Имя текущего потока: " + mainThread.getName());
        mainThread.setName("МОЙ НОМЕР ГРУППЫ: БИСО-02-21, НОМЕР ПО СПИСКУ: 4, МОЙ ЛЮБИМЫЙ ФИЛЬМ: Титаник");
        binding.textView.append("\nНовое имя потока: " + mainThread.getName());
        Log.d(MainActivity.class.getSimpleName(), "Group: " + mainThread.getThreadGroup());
        Log.d(MainActivity.class.getSimpleName(), "Stack: " + Arrays.toString(mainThread.getStackTrace()));

        binding.buttonCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Thread(new Runnable() {
                    public void run() {
                        int numberThread = counter++;
                        Log.d("ThreadProject", String.format("Запущен поток № %d студентом группы № %s номер по списку № %d",
                                numberThread, "БИСО-02-21", 1));

                        String classesStr = binding.editTextClasses.getText().toString();
                        String daysStr = binding.editTextDays.getText().toString();

                        if (!classesStr.isEmpty() && !daysStr.isEmpty()) {
                            int totalClasses = Integer.parseInt(classesStr);
                            int totalDays = Integer.parseInt(daysStr);

                            try {
                                Thread.sleep(5000);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }

                            final double average = (double) totalClasses / totalDays;

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    binding.textViewResult.setText(String.format("Среднее количество пар в день: %.2f", average));
                                }
                            });
                        }

                        Log.d("ThreadProject", "Выполнен поток № " + numberThread);
                    }
                }).start();
            }
        });
    }
}