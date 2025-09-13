package com.example.banhchung;

import static android.database.sqlite.SQLiteDatabase.openOrCreateDatabase;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
public class HomeFragment extends Fragment{
    EditText edtTen, edtSdt, edtDiaChi, edtSoLuong, edtGhiChu, edtNgayLay;
    SQLiteDatabase mysql;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        // Inflate the layout for this fragment

        Button btnDathang = view.findViewById(R.id.btnDathang);
        btnDathang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Openfeedback(Gravity.BOTTOM);
            }
        });

        return view;
    }
    private void  Openfeedback(int gavity){
        final Dialog dialog = new Dialog(getContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_layout);

        Window window = dialog.getWindow();
        if(window == null){
            return;
        }
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        WindowManager.LayoutParams wLayoutParams = window.getAttributes();
        wLayoutParams.gravity = wLayoutParams.gravity;
        window.setAttributes(wLayoutParams);

        if(Gravity.BOTTOM == gavity){
            dialog.setCancelable(true);
        }else {
            dialog.setCancelable(false);
        }

        //tao csdl
        mysql = dialog.getContext().openOrCreateDatabase("h.db", Context.MODE_PRIVATE, null);
        try {
            String sql = "CREATE TABLE tbl_banh(Ten TEXT PRIMARY KEY, Sdt TEXT, DiaChi TEXT, SoLuong INTERGER, NgayLay INTERGER, GhiChu TEXT)";
            mysql.execSQL(sql);
        }catch (Exception e){
            Log.e("error", "Da ton tai ");
        }

        Button btnThoi = dialog.findViewById(R.id.btnThoi);
        Button btnDathang_dia = dialog.findViewById(R.id.btnDathang_dia);

        edtTen = dialog.findViewById(R.id.edtTen);
        edtSdt = dialog.findViewById(R.id.edtSdt);
        edtDiaChi = dialog.findViewById(R.id.edtDiachi);
        edtSoLuong = dialog.findViewById(R.id.edtSoluong);
        edtGhiChu = dialog.findViewById(R.id.edtGhichu);
        edtNgayLay = dialog.findViewById(R.id.edtNgaylay);

        btnThoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        btnDathang_dia.setOnClickListener(new View.OnClickListener() {
            @Override

            public void onClick(View v) {

                String msg = "";
                String Ten = edtTen.getText().toString();
                String Sdt = edtSdt.getText().toString();
                String DiaChi = edtDiaChi.getText().toString();
                String GhiChu = edtGhiChu.getText().toString();
                int SoLuong, NgayLay;

                ContentValues myValues = new ContentValues();
                if (edtSoLuong.getText().toString().equals("") || edtTen.getText().toString().equals("")){
                    msg = "Vui lòng nhập đủ thông tin!";
                } else {

                    SoLuong = Integer.parseInt(edtSoLuong.getText().toString());
                    if (edtNgayLay.getText().toString().equals("")){
                        NgayLay = 0;
                    }else {
                        NgayLay = Integer.parseInt(edtNgayLay.getText().toString());
                    }

                    myValues.put("Ten", Ten);
                    myValues.put("Sdt", Sdt);
                    myValues.put("DiaChi", DiaChi);
                    myValues.put("SoLuong", SoLuong);
                    myValues.put("NgayLay", NgayLay);
                    myValues.put("GhiCHu", GhiChu);

                    if(mysql.insert("tbl_banh", null, myValues) == -1){
                        msg = "Thêm KHÔNG thành công vì ĐÃ CÓ TÊN!";
                    }else {
                        msg = "THÊM THÀNH CÔNG!";
                    }
                }
                Toast.makeText(getContext(), msg, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });
        dialog.show();
    }
}