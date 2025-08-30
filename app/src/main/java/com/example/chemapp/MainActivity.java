package com.example.chemapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnScan, btnCalc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnScan = findViewById(R.id.btnScan);
        btnCalc = findViewById(R.id.btnCalc);

        btnScan.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ScanActivity.class)));

        btnCalc.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CalculatorActivity.class)));
    }
}
