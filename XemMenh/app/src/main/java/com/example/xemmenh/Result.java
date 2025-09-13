package com.example.xemmenh;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Result extends AppCompatActivity {
    EditText edtNam, edtTuoi, edtMenh, edtCung;
    Button btnBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        edtNam = findViewById(R.id.edtNam);
        edtCung = findViewById(R.id.edtCung);
        edtMenh = findViewById(R.id.edtMenh);
        edtTuoi = findViewById(R.id.edtTuoi);
        btnBack = findViewById(R.id.btnBack);

        Intent myIt = getIntent();
        Bundle myBd = myIt.getBundleExtra("myPackage");
        //lay dl bundle
        int ng = myBd.getInt("ngay");
        int th = myBd.getInt("thang");
        int na = myBd.getInt("nam");

        //xem nam
        String can = "", chi="";
        switch (na % 10){
            case 0: can = "Canh"; break;
            case 1: can = "Tân"; break;
            case 2: can = "Nhâm"; break;
            case 3: can = "Quý"; break;
            case 4: can = "Giáp"; break;
            case 5: can = "Ất"; break;
            case 6: can = "Bính"; break;
            case 7: can = "Đinh"; break;
            case 8: can = "Mậu"; break;
            case 9: can = "Kỳ"; break;
        }
        switch (na % 12){
            case 0: chi = "Thân"; break;
            case 1: chi = "Dậu"; break;
            case 2: chi = "Tuất"; break;
            case 3: chi = "Hợi"; break;
            case 4: chi = "Tý"; break;
            case 5: chi = "Sửu"; break;
            case 6: chi = "Dần"; break;
            case 7: chi = "Mão"; break;
            case 8: chi = "Thìn"; break;
            case 9: chi = "Tỵ"; break;
            case 10: chi = "Ngọ"; break;
            case 11: chi = "Mùi"; break;
        }
        edtNam.setText(can+" "+chi);


        //xem tuoi
        Date date = new Date();
        SimpleDateFormat sp = new SimpleDateFormat();
        sp.applyPattern("yyyy");
        String nam = sp.format(date);
        int a = Integer.parseInt(nam);
        edtTuoi.setText((a - na)+"");

        //xem cung
        if((ng >= 20 && th >=1 ) || (ng <=18 && th <=2 )){
            edtCung.setText("Bảo bình");
        }else if(ng <=20 && th <=3 ){
            edtCung.setText("Song ngư");
        }
        //xem menh
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}