package com.example.mu_app;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button attendence;
    ProgressBar pro;
    TextView tvpro;
    int i=0;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        attendence=findViewById(R.id.attendence);
        pro=findViewById(R.id.pro);
        tvpro=findViewById(R.id.tvpro);
        attendence.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(MainActivity.this,Attendence.class);
                startActivity(i);
            }
        });
        final Handler handler=new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
             if(i<=92)
             {
                 tvpro.setText(i+"%");
                 pro.setProgress(i);
                 i++;
                 handler.postDelayed(this,180);

             }
             else {
                 handler.removeCallbacks(this);
             }
            }
        },200);
    }
}