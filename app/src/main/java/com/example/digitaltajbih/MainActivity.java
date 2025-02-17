package com.example.digitaltajbih;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView displayCount;
    Button addButton,subButton, resetButton,duaActivity,quranActivity,salatTime,qiblah;
    int count=0;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        displayCount=findViewById(R.id.displayCount);
        addButton=findViewById(R.id.addOnClick);
        subButton=findViewById(R.id.subOnClick);
        resetButton=findViewById(R.id.resetOnClick);
        duaActivity=findViewById(R.id.duaActivity);
        quranActivity=findViewById(R.id.quranActivity);
        salatTime=findViewById(R.id.salatTime);
        qiblah=findViewById(R.id.qiblah);

        //On click event control code

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count+=1;
                displayCount.setText(""+count);

            }
        });

        subButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count-=1;
                displayCount.setText(""+count);
            }
        });

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                count=0;
                displayCount.setText(""+count);
                Toast.makeText(MainActivity.this,"Reset Done.",Toast.LENGTH_SHORT).show();
            }
        });

        duaActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myIntent= new Intent(MainActivity.this,secondActivity.class);
                startActivity(myIntent);
            }
        });
        quranActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myIntent= new Intent(MainActivity.this,thirdActivity.class);
                startActivity(myIntent);
            }
        });
        salatTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myIntent= new Intent(MainActivity.this,fourthActivity.class);
                startActivity(myIntent);
            }
        });
        qiblah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myIntent= new Intent(MainActivity.this,fifthActivity.class);
                startActivity(myIntent);
            }
        });



//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
    }
}