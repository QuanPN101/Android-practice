package com.example.shareprefers;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    EditText edtA, edtB, edtKq;
    Button btnTong, btnXoa;
    TextView txt_lichsu;
    String lichsu = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        edtKq = findViewById(R.id.edtKq);
        btnTong = findViewById(R.id.btnTong);
        btnXoa = findViewById(R.id.btnXoa);
        txt_lichsu = findViewById(R.id.txt_lichsu);

        //doc lai dl da luu trong sharedprefers
        SharedPreferences myprefs = getSharedPreferences("mysave",MODE_PRIVATE);
        lichsu = myprefs.getString("ls", "");
        txt_lichsu.setText(lichsu);

        btnTong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a = Integer.parseInt(edtA.getText().toString());
                int b = Integer.parseInt(edtB.getText().toString());
                int c = a + b;
                edtKq.setText(c+"");
                lichsu += a + "+" + b + " = "+c;
                txt_lichsu.setText(lichsu);
                lichsu += "\n";
            }
        });
        btnXoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                lichsu = "";
                txt_lichsu.setText(lichsu);
            }
        });

    }

    @Override
    protected void onPause() {
        super.onPause();
        //4 buoc luu tru du lieu
        SharedPreferences myprefs = getSharedPreferences("mysave",MODE_PRIVATE);
        SharedPreferences.Editor myedit = myprefs.edit();
        myedit.putString("ls",lichsu);
        myedit.commit();
    }
}