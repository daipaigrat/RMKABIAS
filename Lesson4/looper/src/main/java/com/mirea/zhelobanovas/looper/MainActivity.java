package com.mirea.zhelobanovas.looper;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.mirea.zhelobanovas.looper.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Handler mainThreadHandler = new Handler(Looper.getMainLooper()) {
            @Override
            public void handleMessage(Message msg) {
                Log.d(MainActivity.class.getSimpleName(), "Task execute. This is result: " +
                        msg.getData().getString("result"));
            }
        };

        MyLooper myLooper = new MyLooper(mainThreadHandler);
        myLooper.start();

        binding.buttonMirea.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ageStr = binding.editTextAge.getText().toString();
                String job = binding.editTextJob.getText().toString();

                if (!ageStr.isEmpty() && !job.isEmpty()) {
                    Message msg = Message.obtain();
                    Bundle bundle = new Bundle();
                    bundle.putInt("AGE", Integer.parseInt(ageStr));
                    bundle.putString("JOB", job);
                    msg.setData(bundle);
                    myLooper.mHandler.sendMessage(msg);
                }
            }
        });
    }
}