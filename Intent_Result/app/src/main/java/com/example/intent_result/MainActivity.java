package com.example.intent_result;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    EditText edtData, edtKq;
    Button btnGui;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtData = findViewById(R.id.edtData);
        edtKq = findViewById(R.id.edtKq);
        btnGui = findViewById(R.id.btnGui);

        btnGui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //kb du lieu
                Intent myit = new Intent(MainActivity.this, ResultActivity.class);
                int a = Integer.parseInt(edtData.getText().toString());
                //dua du lieu
                myit.putExtra("soa", a);
                startActivityForResult(myit, 99);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 99 && resultCode == 0){
            int kq = data.getIntExtra("kq", 0);
            edtKq.setText("Gia tri goc: "+kq);
        }
        if(requestCode == 99 && resultCode == 1){
            int kq = data.getIntExtra("kq", 0);
            edtKq.setText("Gia tri binh phuong: "+kq);
        }
    }
}