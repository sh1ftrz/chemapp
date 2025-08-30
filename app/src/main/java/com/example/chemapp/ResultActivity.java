package com.example.chemapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    TextView txtName, txtInfo, txtProp, txtFirstAid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        txtName = findViewById(R.id.txtName);
        txtInfo = findViewById(R.id.txtInfo);
        txtProp = findViewById(R.id.txtProp);
        txtFirstAid = findViewById(R.id.txtFirstAid);

        String code = getIntent().getStringExtra("code");

        ChemData data = ChemData.getData(this, code);

        if (data != null) {
            txtName.setText("ชื่อสาร: " + data.getName());
            txtInfo.setText("ข้อมูล: " + data.getInfo());
            txtProp.setText("คุณสมบัติ: " + data.getProperties());
            txtFirstAid.setText("ปฐมพยาบาล: " + data.getFirstAid());
        } else {
            txtName.setText("ไม่พบข้อมูลสาร");
        }
    }
}
