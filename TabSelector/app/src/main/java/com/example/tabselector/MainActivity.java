package com.example.tabselector;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TabHost;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText edtA, edtB;
    Button btnCong;
    TabHost mytab;

    ListView lv;
    ArrayList<String> mylist;
    ArrayAdapter<String> myAdt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        addContol();
        addElevent();
    }

    private void addElevent() {
        btnCong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int a = Integer.parseInt(edtA.getText().toString());
                int b = Integer.parseInt(edtB.getText().toString());
                int c = a + b;
                mylist.add(a+" + "+b + " = " + c);
                myAdt.notifyDataSetChanged();
            }
        });
    }

    private void addContol() {
        //anh xa id
        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        btnCong = findViewById(R.id.btnCong);
        //xu ly text view
        lv = findViewById(R.id.lv);
        mylist = new ArrayList<>();
        myAdt = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, mylist);
        lv.setAdapter(myAdt);
        //xu ly tab
        mytab = findViewById(R.id.mytab);
        mytab.setup();
        //khai bao tab con
        TabHost.TabSpec spec1, spec2;
        //ung voi moi tab con
        //tab 1
        spec1 = mytab.newTabSpec("t1");
        spec1.setContent(R.id.tab1);
        spec1.setIndicator("", getResources().getDrawable(R.drawable.cong));
        mytab.addTab(spec1);
        //tab 2
        spec2 = mytab.newTabSpec("t2");
        spec2.setContent(R.id.tab2);
        spec2.setIndicator("", getResources().getDrawable(R.drawable.lichsu));
        mytab.addTab(spec2);
    }
}