package com.example.cardview.main;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.cardview.R;
import com.example.cardview.adapter.KhachHangAdt;
import com.example.cardview.doituong.KhachHang;
import com.example.cardview.doituong.User;

import java.util.ArrayList;

public class Activity_DanhSach extends AppCompatActivity {
    private RecyclerView rcvKh;
    private KhachHangAdt mKhachHangAdt;
    private TextView soluong_kh, soluong_banh;
    private ImageView img_back;
    SQLiteDatabase mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach);

        rcvKh = findViewById(R.id.rcvKh);
        soluong_kh = findViewById(R.id.soluong_kh);
        soluong_banh = findViewById(R.id.soluong_banh);
        img_back = findViewById(R.id.img_back);

        img_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        mKhachHangAdt = new KhachHangAdt(this);

        mKhachHangAdt.notifyDataSetChanged();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, RecyclerView.VERTICAL, false);
        rcvKh.setLayoutManager(linearLayoutManager);
        mKhachHangAdt.setData(getListKh());
        rcvKh.setAdapter(mKhachHangAdt);

        soluong_kh.setText(getListKh().size()+"");
        int sl_banh = 0;
        for(KhachHang i: getListKh()){
            sl_banh = sl_banh + i.getSoluong_kh();
        }
        soluong_banh.setText(sl_banh+"");
    }
    private ArrayList<KhachHang> getListKh() {
        ArrayList<KhachHang> listKh = new ArrayList<>();
        mDatabase = openOrCreateDatabase("t01.db", Context.MODE_PRIVATE, null);
        Cursor c = mDatabase.query("tbl_banh", null, null,null, null,null, null);
        c.moveToNext();
        while (c.isAfterLast() == false){
            listKh.add(new KhachHang(c.getString(0), c.getInt(1), c.getString(2), c.getString(3), c.getString(4)));
            c.moveToNext();
        }
        c.close();

        return  listKh;
    }
}