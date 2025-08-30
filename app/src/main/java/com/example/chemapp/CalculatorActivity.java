package com.example.chemapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CalculatorActivity extends AppCompatActivity {
    EditText edtMass, edtMolarMass, edtMol, edtVolume;
    Button btnMol, btnConc;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        edtMass = findViewById(R.id.edtMass);
        edtMolarMass = findViewById(R.id.edtMolarMass);
        edtMol = findViewById(R.id.edtMol);
        edtVolume = findViewById(R.id.edtVolume);
        btnMol = findViewById(R.id.btnMol);
        btnConc = findViewById(R.id.btnConc);
        txtResult = findViewById(R.id.txtResult);

        btnMol.setOnClickListener(v -> {
            double mass = Double.parseDouble(edtMass.getText().toString());
            double molarMass = Double.parseDouble(edtMolarMass.getText().toString());
            double mol = ChemUtils.calcMol(mass, molarMass);
            txtResult.setText("จำนวนโมล = " + mol);
        });

        btnConc.setOnClickListener(v -> {
            double mol = Double.parseDouble(edtMol.getText().toString());
            double volume = Double.parseDouble(edtVolume.getText().toString());
            double conc = ChemUtils.calcConcentration(mol, volume);
            txtResult.setText("ความเข้มข้น = " + conc + " mol/L");
        });
    }
}
