package com.example.cardview.main;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.cardview.R;

public class Activity_DoanhThu extends AppCompatActivity {
    private TextView kh_doanhthu, doanhthu_doanhthu;
    private ImageView img_back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doanh_thu);
        kh_doanhthu = findViewById(R.id.kh_doanhthu);
        doanhthu_doanhthu = findViewById(R.id.doanhthu_doanhthu);
        img_back = findViewById(R.id.img_back);

        img_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

    }
}