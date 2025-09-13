package com.example.listview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    String myPhone[] = {"Dien thoai samsung","Dien thoai iphone", "Dien thoai vivo",
    "Dien thoai xiaomi", "Dien thoai cuc gach"};
    ArrayAdapter<String> myAdt;
    ListView lv1;
    TextView txt_select;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txt_select = findViewById(R.id.txt_select);
        lv1 = findViewById(R.id.lv1);

        myAdt = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, myPhone);
        lv1.setAdapter(myAdt);
        // bat su kien click item list view
        lv1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                txt_select.setText("Vi tri:"+i+" "+myPhone[i]);
            }
        });

    }
}