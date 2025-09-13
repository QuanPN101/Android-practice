package com.example.cardview.main;

import static java.security.AccessController.getContext;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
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
import android.widget.TextView;
import android.widget.Toast;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.cardview.R;
import com.example.cardview.adapter.UserAdt;
import com.example.cardview.doituong.User;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rcvUser;
    private UserAdt mUserAdt;
    private Button btnDatHang;
    SQLiteDatabase mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ArrayList<SlideModel> slideModels = new ArrayList<>();

        rcvUser = findViewById(R.id.rcv_id);
        mUserAdt = new UserAdt(this);
        FloatingActionButton btn_DatHang = findViewById(R.id.btn_DatHang);

        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 3);
        rcvUser.setLayoutManager(gridLayoutManager);
        mUserAdt.setData(getListUser());
        rcvUser.setAdapter(mUserAdt);

        btn_DatHang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                OpenDialog(Gravity.BOTTOM);
            }
        });
    }

    private ArrayList<User> getListUser() {
        ArrayList listUser = new ArrayList();
        listUser.add(new User(R.drawable.ds, "Danh sách"));
        listUser.add(new User(R.drawable.tkdoanhthu, "Doanh thu"));
        listUser.add(new User(R.drawable.tknguyenlieu, "Nguyên liệu"));

        return listUser;
    }

    private void OpenDialog(int gravity){
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog);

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

        //tao csdl
        mDatabase = dialog.getContext().openOrCreateDatabase("t01.db", Context.MODE_PRIVATE, null);
        try {
            String sql = "CREATE TABLE tbl_banh(ten_kh TEXT PRIMARY KEY, soluong_kh INTERGER, diachi_kh TEXT, sdt_kh TEXT, ghichu_kh TEXT)";
            mDatabase.execSQL(sql);
        }catch (Exception e){
            Log.e("error", "Da ton tai ");
        }

        TextView txt_luu = dialog.findViewById(R.id.txt_luu);
        TextView txt_thoat = dialog.findViewById(R.id.txt_thoat);

        EditText edt_ten, edt_soluong, edt_diachi, edt_sdt, edt_ghichu;
        edt_ten = dialog.findViewById(R.id.edt_ten);
        edt_soluong = dialog.findViewById(R.id.edt_soluong);
        edt_diachi = dialog.findViewById(R.id.edt_diachi);
        edt_sdt = dialog.findViewById(R.id.edt_sdt);
        edt_ghichu = dialog.findViewById(R.id.edt_ghichu);



        txt_thoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();
            }
        });

        txt_luu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String msg = "";
                String ten_kh = edt_ten.getText().toString();
                String sdt_kh = edt_sdt.getText().toString();
                String diachi_kh = edt_diachi.getText().toString();
                String ghichu_kh = edt_ghichu.getText().toString();
                int soluong_kh;

                ContentValues myValues = new ContentValues();
                if (edt_soluong.getText().toString().equals("") || edt_ten.getText().toString().equals("")){
                    msg = "Vui lòng nhập đủ thông tin!";
                } else {

                    soluong_kh = Integer.parseInt(edt_soluong.getText().toString());

                    myValues.put("ten_kh", ten_kh);
                    myValues.put("sdt_kh", sdt_kh);
                    myValues.put("diachi_kh", diachi_kh);
                    myValues.put("soluong_kh", soluong_kh);
                    myValues.put("ghichu_kh", ghichu_kh);

                    if(mDatabase.insert("tbl_banh", null, myValues) == -1){
                        msg = "Thêm KHÔNG thành công vì ĐÃ CÓ TÊN!";
                    }else {
                        msg = "THÊM THÀNH CÔNG!";
                    }
                }
                Toast.makeText(dialog.getContext(), msg, Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }
}