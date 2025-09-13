package com.example.quanly;

import static android.widget.Toast.LENGTH_SHORT;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

public class ListActivity extends AppCompatActivity {
    String myPhone[] = {"Dien thoai samsung","Dien thoai iphone", "Dien thoai vivo",
            "Dien thoai xiaomi", "Dien thoai cuc gach"};
    ArrayAdapter<String> myAdapter;
    ListView lv1;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        btnBack = findViewById(R.id.btnBack);
        lv1 = findViewById(R.id.lv1);
        myAdapter = new ArrayAdapter<>(ListActivity.this, android.R.layout.simple_list_item_1, myPhone);
        lv1.setAdapter(myAdapter);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
//        lv1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//                Openfeedback(Gravity.BOTTOM);
//            }
//        });
    }
//    private void  Openfeedback(int gavity){
//        final Dialog dialog = new Dialog(this);
//        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
//        dialog.setContentView(R.layout.activity_sua_xoa);
//        Window window = dialog.getWindow();
//        if(window == null){
//            return;
//        }
//        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
//        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
//
//        WindowManager.LayoutParams wLayoutParams = window.getAttributes();
//        wLayoutParams.gravity = wLayoutParams.gravity;
//        window.setAttributes(wLayoutParams);
//
//        if(Gravity.BOTTOM == gavity){
//            dialog.setCancelable(true);
//        }else {
//            dialog.setCancelable(false);
//        }
//
//        Button btnThoi = dialog.findViewById(R.id.btnThoi);
//        Button btnDathang_dia = dialog.findViewById(R.id.btnDathang_dia);
//
//        btnThoi.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dialog.dismiss();
//            }
//        });
//
//        btnDathang_dia.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Toast.makeText(ListActivity.this, "OK!", LENGTH_SHORT).show();
//            }
//        });
//        dialog.show();
//    }
}