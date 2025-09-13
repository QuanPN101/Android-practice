package com.example.cardview.main;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cardview.R;
import com.example.cardview.adapter.NguyenLieuAdt;
import com.example.cardview.doituong.KhachHang;
import com.example.cardview.doituong.NguyenLieu;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class Activity_NguyenLieu extends AppCompatActivity {
    private RecyclerView rcvNguyenlieu;
    private NguyenLieuAdt mNguyenLieuAdt;

    private ImageView img_back_nguyenlieu;
    private TextView nep_kg, do_kg, thit_kg, la_cai, khac_k;
    SQLiteDatabase myDatabase_NguyenLieu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nguyen_lieu);

        FloatingActionButton btn_NhapNguyenLieu = findViewById(R.id.btn_NhapNguyenLieu);

        rcvNguyenlieu = findViewById(R.id.rcvNguyenlieu);
        img_back_nguyenlieu = findViewById(R.id.img_back_nguyenlieu);
        nep_kg = findViewById(R.id.nep_kg);
        do_kg = findViewById(R.id.do_kg);
        thit_kg = findViewById(R.id.thit_kg);
        la_cai = findViewById(R.id.la_cai);
        khac_k = findViewById(R.id.khac_k);

        img_back_nguyenlieu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        btn_NhapNguyenLieu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OpenDialog_NguyenLieu(Gravity.BOTTOM);
            }
        });

        //tao csdl
        myDatabase_NguyenLieu =openOrCreateDatabase("t02.db", Context.MODE_PRIVATE, null);
        try {
            String sql = "CREATE TABLE tbl_nguyenlieu(nep_nl INTERGER, thit_nl INTERGER, do_nl INTERGER, la_nl INTERGER, khac_nl INTERGER)";
            myDatabase_NguyenLieu.execSQL(sql);
        }catch (Exception e){
            Log.e("error", "Da ton tai ");
        }

        mNguyenLieuAdt = new NguyenLieuAdt(this);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, RecyclerView.VERTICAL, false);
        rcvNguyenlieu.setLayoutManager(linearLayoutManager);
        mNguyenLieuAdt.setData(getlistNl());
        rcvNguyenlieu.setAdapter(mNguyenLieuAdt);

        int tong_nep = 0, tong_do = 0, tong_thit = 0, tong_la = 0, tong_khac = 0;
        for(NguyenLieu i: getlistNl()){
            tong_nep += i.getNep_nl();
            tong_thit += i.getThit_nl();
            tong_do += i.getDo_nl();
            tong_la += i.getLa_nl();
            tong_khac += i.getKhac_nl();
        }

        nep_kg.setText(tong_nep+"kg");
        la_cai.setText(tong_la+"");
        thit_kg.setText(tong_thit+"kg");
        khac_k.setText(tong_khac+"k");
        do_kg.setText(tong_do+"kg");

    }

    private void OpenDialog_NguyenLieu(int gravity) {
            final Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setContentView(R.layout.dialog_nguyenlieu);

            Window window = dialog.getWindow();
            if(window == null){
                return;
            }
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

            WindowManager.LayoutParams wLayoutParams = window.getAttributes();
            wLayoutParams.gravity = wLayoutParams.gravity;
            window.setAttributes(wLayoutParams);

            if(Gravity.BOTTOM == gravity){
                dialog.setCancelable(true);
            }else {
                dialog.setCancelable(false);
            }

            EditText edt_nep, edt_thit, edt_la, edt_do, edt_khac;
            Button btn_thoi_dialog_nl, btn_xacnhan_dialog_nl;

            edt_nep = dialog.findViewById(R.id.edt_nep);
            edt_thit = dialog.findViewById(R.id.edt_thit);
            edt_la = dialog.findViewById(R.id.edt_la);
            edt_do = dialog.findViewById(R.id.edt_do);
            edt_khac = dialog.findViewById(R.id.edt_khac);

            btn_thoi_dialog_nl = dialog.findViewById(R.id.btn_thoi_dialog_nl);
            btn_xacnhan_dialog_nl = dialog.findViewById(R.id.btn_xacnhan_dialog_nl);

            btn_thoi_dialog_nl.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialog.dismiss();
                }
            });

            btn_xacnhan_dialog_nl.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String msg = "";
                    int nep_nl = 0, thit_nl = 0, do_nl = 0, la_nl = 0, khac_nl = 0;

                    if(edt_nep.getText().toString().equals("") == false){
                        nep_nl = Integer.parseInt(edt_nep.getText().toString());
                    }
                    if(edt_do.getText().toString().equals("") == false){
                        do_nl = Integer.parseInt(edt_do.getText().toString());
                    }
                    if(edt_la.getText().toString().equals("") == false){
                        la_nl = Integer.parseInt(edt_la.getText().toString());
                    }
                    if(edt_thit.getText().toString().equals("") == false){
                        thit_nl = Integer.parseInt(edt_thit.getText().toString());
                    }
                    if(edt_khac.getText().toString().equals("") == false){
                        khac_nl = Integer.parseInt(edt_khac.getText().toString());
                    }

                    ContentValues myValues = new ContentValues();
                    myValues.put("nep_nl", nep_nl);
                    myValues.put("la_nl", la_nl);
                    myValues.put("do_nl", do_nl);
                    myValues.put("khac_nl", khac_nl);
                    myValues.put("thit_nl", thit_nl);

                    if(myDatabase_NguyenLieu.insert("tbl_nguyenlieu", null, myValues) == -1){
                            msg = "Thêm KHÔNG thành công";
                        }else {
                            msg = "THÊM THÀNH CÔNG!";
                        }
                    Toast.makeText(dialog.getContext(), msg, Toast.LENGTH_SHORT).show();
                    if(msg.equals("THÊM THÀNH CÔNG!")){
                        Intent intent = new Intent(getApplicationContext(), Activity_NguyenLieu.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(intent);
                        finish();
                    }
                    dialog.dismiss();
                    }

            });
            dialog.show();
    }
    private ArrayList<NguyenLieu> getlistNl(){
        ArrayList<NguyenLieu> listNl = new ArrayList<NguyenLieu>();
        myDatabase_NguyenLieu = openOrCreateDatabase("t02.db", Context.MODE_PRIVATE, null);
        Cursor c = myDatabase_NguyenLieu.query("tbl_nguyenlieu", null, null,null, null,null, null);
        c.moveToNext();
        while (c.isAfterLast() == false){
            listNl.add(new NguyenLieu(c.getInt(0), c.getInt(1), c.getInt(2), c.getInt(3), c.getInt(4)));
            c.moveToNext();
        }
        c.close();
        return listNl;
    }
}