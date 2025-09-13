package com.example.cardview.main;

import androidx.appcompat.app.AppCompatActivity;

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
import com.example.cardview.doituong.KhachHang;

public class Activity_ThongTinKH extends AppCompatActivity {
    private TextView ten_ThongTinKH, sl_ThongTinKH, diachi_ThongTinKH, ghichu_ThongTinKH, sdt_ThongTinKH;
    private ImageView back_ThongTinKH, luu_ThongTinKH, xoa_ThongTinKH, thanhtoan_thongTinKH;
    SQLiteDatabase mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thong_tin_kh);

        mDatabase = openOrCreateDatabase("t01.db", Context.MODE_PRIVATE, null);

        Intent intent = getIntent();
        String ten_kh = intent.getStringExtra("ten_kh");
        String soluong_kh = intent.getStringExtra("soluong_kh");
        String ghichu_kh = intent.getStringExtra("ghichu_kh");
        String diachi_kh = intent.getStringExtra("diachi_kh");
        String sdt_kh = intent.getStringExtra("sdt_kh");

        ten_ThongTinKH = findViewById(R.id.ten_ThongTinKH);
        ten_ThongTinKH.setText(ten_kh);

        sl_ThongTinKH = findViewById(R.id.sl_ThongTinKH);
        sl_ThongTinKH.setText(soluong_kh);

        diachi_ThongTinKH = findViewById(R.id.diachi_ThongTinKH);
        if(diachi_kh.equals("")){
            diachi_ThongTinKH.setText("Không có thông tin!");
        }else{
            diachi_ThongTinKH.setText(diachi_kh);
        }

        ghichu_ThongTinKH = findViewById(R.id.ghichu_ThongTinKH);
        ghichu_ThongTinKH.setText(ghichu_kh);
        if(ghichu_kh.equals("")){
            ghichu_ThongTinKH.setText("Không có thông tin!");
        }else{
            ghichu_ThongTinKH.setText(ghichu_kh);
        }

        sdt_ThongTinKH = findViewById(R.id.sdt_ThongTinKh);
        sdt_ThongTinKH.setText(sdt_kh);
        if(sdt_kh.equals("")){
            sdt_ThongTinKH.setText("Không có thông tin!");
        }else{
            sdt_ThongTinKH.setText(sdt_kh);
        }

        //anh xa view va tao su kien cho nut luu thong tin kh
        luu_ThongTinKH = findViewById(R.id.luu_ThongTinKH);
        luu_ThongTinKH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OpenDialog_luukh(Gravity.BOTTOM);
            }
        });

        //anh xa view va tao su kien cho xoa luu thong tin kh
        xoa_ThongTinKH = findViewById(R.id.xoa_ThongTinKH);
        xoa_ThongTinKH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OpenDialog_xoakh(Gravity.BOTTOM);
            }
        });

        //anh xa view va tao su kien cho nut thoat thong tin kh
        back_ThongTinKH = findViewById(R.id.back_ThongTinKH);
        back_ThongTinKH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        //anh xa view va tao su kien cho nut tinh tien thong tin kh
        thanhtoan_thongTinKH = findViewById(R.id.thanhtoan_ThongTinKH);
        thanhtoan_thongTinKH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OpenDialog(Gravity.BOTTOM);
            }
        });
    }

    private void OpenDialog(int gravity){
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_xacnhan);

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
        Button btn_thoi_dialog, btn_xacnhan_dialog;
        EditText edt_thanhtoan_dialog;

        btn_thoi_dialog = dialog.findViewById(R.id.btn_thoi_dialog);
        btn_xacnhan_dialog = dialog.findViewById(R.id.btn_xacnhan_dialog);
        edt_thanhtoan_dialog = dialog.findViewById(R.id.edt_thanhtoan_dialog);

        btn_thoi_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }
    private void OpenDialog_luukh(int gravity){
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_luu_kh);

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

        Button btn_thoi_dialog_luukh, btn_xacnhan_dialog_luukh;
        btn_xacnhan_dialog_luukh = dialog.findViewById(R.id.btn_xacnhan_dialog_luukh);
        btn_thoi_dialog_luukh = dialog.findViewById(R.id.btn_thoi_dialog_luukh);

        btn_thoi_dialog_luukh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        btn_xacnhan_dialog_luukh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String ten_kh = ten_ThongTinKH.getText().toString();
                String ghichu_kh = ghichu_ThongTinKH.getText().toString();
                int soluong_kh = Integer.parseInt(sl_ThongTinKH.getText().toString());

                ContentValues values = new ContentValues();

                values.put("ten_kh", ten_kh);
                values.put("ghichu_kh", ghichu_kh);
                values.put("soluong_kh", soluong_kh);

                int n = mDatabase.update("tbl_banh", values, "ten_kh = ? ", new String[]{ten_kh} );
                String msg = "";
                if(n == 0){
                    msg = "Không có tên này";
                }else {
                    msg = "Sửa thành công";
                }
                Toast.makeText(Activity_ThongTinKH.this, msg , Toast.LENGTH_SHORT).show();
                if (msg.equals("Sửa thành công")){
                    Intent intent = new Intent(getApplicationContext(), Activity_DanhSach.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                }
                dialog.dismiss();
            }
        });

        dialog.show();
    }
    private void OpenDialog_xoakh(int gravity){
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_xoa_kh);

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
        Button btn_thoi_dialog_xoakh, btn_xacnhan_dialog_xoakh;
        btn_xacnhan_dialog_xoakh = dialog.findViewById(R.id.btn_xacnhan_dialog_xoakh);
        btn_thoi_dialog_xoakh = dialog.findViewById(R.id.btn_thoi_dialog_xoakh);

        btn_xacnhan_dialog_xoakh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String ten_kh = ten_ThongTinKH.getText().toString();
                int n = mDatabase.delete("tbl_banh", "ten_kh = ?", new String[]{ten_kh});
                String msg = "";
                if(n == 0){
                    msg = "Không có tên này";
                }else {
                    msg = "Xóa thành công";
                }
                Toast.makeText(Activity_ThongTinKH.this, msg , Toast.LENGTH_SHORT).show();
                if(msg.equals("Xóa thành công")){
                    Intent intent = new Intent(getApplicationContext(), Activity_DanhSach.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                }
                dialog.dismiss();
            }
        });

        btn_thoi_dialog_xoakh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });


        dialog.show();
    }
}