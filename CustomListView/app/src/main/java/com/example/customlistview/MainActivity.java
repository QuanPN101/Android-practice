package com.example.customlistview;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    int img[] = {R.drawable.samsung, R.drawable.htc, R.drawable.ip, R.drawable.lg, R.drawable.wp, R.drawable.sky};
    String name[] = {"dien thoai samsung", "dien thoai htc", "dien thoai ip", "dien thoai lg","dien thoai wp", "dien thoai sky"};
    ArrayList<Phone> mylist;
    MyArrayAdapter myadt;
    ListView lv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lv = findViewById(R.id.lv);

        mylist = new ArrayList<>();
        for(int i=0; i< img.length;i++){
            mylist.add(new Phone(img[i], name[i]));
        }
        myadt = new MyArrayAdapter(MainActivity.this, R.layout.layout_item, mylist);
        lv.setAdapter(myadt);
        //xu ly click


    }
}