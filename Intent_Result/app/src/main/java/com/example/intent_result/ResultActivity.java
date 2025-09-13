package com.example.intent_result;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class ResultActivity extends AppCompatActivity {
    EditText edtDataR;
    Button btnVe, btnBp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        edtDataR = findViewById(R.id.edtDataR);
        btnVe = findViewById(R.id.btnVe);
        btnBp = findViewById(R.id.btnBp);

        Intent myit = getIntent();

        int a = myit.getIntExtra("soa", 99);
        edtDataR.setText(a+"");

        btnVe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                myit.putExtra("kq", a);
                setResult(0, myit);
                finish();
            }
        });

        btnBp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                myit.putExtra("kq", a*a);
                setResult(1, myit);
                finish();
            }
        });
    }
}