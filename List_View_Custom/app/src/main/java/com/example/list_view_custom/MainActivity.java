package com.example.list_view_custom;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

   int stt[] = {1,2,3,4,5};
   String ten[] = {"Quân Hòa", "Tâm Đệ", "Hiệp Hòa", "Quỳnh Sun", "Bùi Tuyết"};
   String sdt[] = {"0984321864", "03455193253", "0394772972", "09816649184", "0365649269"};
   String diachi[] = {"Phúc Điền", "Thành Phố", "Cày", "Thạch Hội", "Thạch Diền"};
   int sl[] = {12, 33, 5, 23, 34};
   int ngaylay[] = {29,30,28,30,30};
   String ghichu[] = {"Đẳng cấp cao","Đẳng cấp cao","Đẳng cấp cao","Đẳng cấp cao","Đẳng cấp cao"};
    MyArrayAdapter myadt;
    ArrayList<Nguoi> myarr;
    ListView lv1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lv1 = findViewById(R.id.lv1);

        myarr = new ArrayList<>();
        for (int i=0; i<5;i++){
            myarr.add(new Nguoi(stt[i], ten[i], sdt[i], diachi[i],  sl[i], ngaylay[i], ghichu[i]));
        }

        myadt = new MyArrayAdapter(this, R.layout.layout, myarr);
        lv1.setAdapter(myadt);


    }
}