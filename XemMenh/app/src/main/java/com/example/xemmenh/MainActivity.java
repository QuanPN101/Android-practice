package com.example.xemmenh;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText edtDay, edtMonth, edtYear;
    Button btnXem;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtDay = findViewById(R.id.edtDay);
        edtMonth = findViewById(R.id.edtMonth);
        edtYear = findViewById(R.id.edtYear);
        btnXem = findViewById(R.id.btnXem);

        btnXem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIt = new Intent(MainActivity.this, Result.class);

                int ng = Integer.parseInt(edtDay.getText().toString());
                int th = Integer.parseInt(edtMonth.getText().toString());
                int na = Integer.parseInt(edtYear.getText().toString());

                // dong goi trong bundle
                Bundle myBd =  new Bundle();
                //dua dl
                myBd.putInt("ngay", ng);
                myBd.putInt("thang", th);
                myBd.putInt("nam", na);
                //dua lai inten
                myIt.putExtra("myPackage", myBd);
                //khoi don
                startActivity(myIt);
            }
        });
    }
}