package com.example.thoikhoabieu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.ContentValues;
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
import android.widget.RelativeLayout;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText edt_t2_s, edt_t2_c, edt_t2_t;
    EditText edt_t3_s, edt_t3_c, edt_t3_t;
    EditText edt_t4_s, edt_t4_c, edt_t4_t;
    EditText edt_t5_s, edt_t5_c, edt_t5_t;
    EditText edt_t6_s, edt_t6_c, edt_t6_t;
    EditText edt_t7_s, edt_t7_c, edt_t7_t;
    EditText edt_cn_s, edt_cn_c, edt_cn_t;

    Button btn_func;
    ArrayList<EditText> list_edt;
    ArrayList<String> list_viec;
    SQLiteDatabase database;
    RelativeLayout luu_tkb, xem_list_tkb, close_dialog, update_tkb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        list_edt = new ArrayList<>();

        btn_func = findViewById(R.id.btn_func);

        edt_t2_s = findViewById(R.id.edt_t2_s);    list_edt.add(edt_t2_s);
        edt_t2_c = findViewById(R.id.edt_t2_c);    list_edt.add(edt_t2_c);
        edt_t2_t = findViewById(R.id.edt_t2_t);    list_edt.add(edt_t2_t);

        edt_t3_s = findViewById(R.id.edt_t3_s);    list_edt.add(edt_t3_s);
        edt_t3_c = findViewById(R.id.edt_t3_c);    list_edt.add(edt_t3_c);
        edt_t3_t = findViewById(R.id.edt_t3_t);    list_edt.add(edt_t3_t);

        edt_t4_s = findViewById(R.id.edt_t4_s);    list_edt.add(edt_t4_s);
        edt_t4_c = findViewById(R.id.edt_t4_c);    list_edt.add(edt_t4_c);
        edt_t4_t = findViewById(R.id.edt_t4_t);    list_edt.add(edt_t4_t);

        edt_t5_s = findViewById(R.id.edt_t5_s);    list_edt.add(edt_t5_s);
        edt_t5_c = findViewById(R.id.edt_t5_c);    list_edt.add(edt_t5_c);
        edt_t5_t = findViewById(R.id.edt_t5_t);    list_edt.add(edt_t5_t);

        edt_t6_s = findViewById(R.id.edt_t6_s);    list_edt.add(edt_t6_s);
        edt_t6_c = findViewById(R.id.edt_t6_c);    list_edt.add(edt_t6_c);
        edt_t6_t = findViewById(R.id.edt_t6_t);    list_edt.add(edt_t6_t);

        edt_t7_s = findViewById(R.id.edt_t7_s);    list_edt.add(edt_t7_s);
        edt_t7_c = findViewById(R.id.edt_t7_c);    list_edt.add(edt_t7_c);
        edt_t7_t = findViewById(R.id.edt_t7_t);    list_edt.add(edt_t7_t);

        edt_cn_s = findViewById(R.id.edt_cn_s);    list_edt.add(edt_cn_s);
        edt_cn_c = findViewById(R.id.edt_cn_c);    list_edt.add(edt_cn_c);
        edt_cn_t = findViewById(R.id.edt_cn_t);    list_edt.add(edt_cn_t);

        //tao csdl
        database = openOrCreateDatabase("tkb_07.db", MODE_PRIVATE, null );
        try {
            String sql = "CREATE TABLE tkb_09(id primary key, viec TEXT)";
            database.execSQL(sql);
        }catch (Exception e){
            Log.e("error", "Bang da ton tai");
        }

        //them dl vao csdl
        for(EditText edt: list_edt){
            String s = edt.getText().toString();
            if(s.equals("")){
                s = "0";
            }else {
                s = edt.getText().toString();
            }
            ContentValues myValues = new ContentValues();
            myValues.put("viec", s);
            database.insert("tkb_09", null, myValues);
        }
        for(int i = 1; i < 22; i++){
            ContentValues myValues = new ContentValues();
            myValues.put("id", i);
            database.insert("tkb_09", null, myValues);
        }


        list_viec = new ArrayList<>();
        String s;
        Cursor c = database.rawQuery("SELECT COUNT(*) FROM tkb_09", null );
        c.moveToFirst();
        int a = c.getInt(0);
        if(a != 0){
            list_viec.clear();
            Cursor cs = database.query("tkb_09", null, null, null, null, null, null);
            cs.moveToNext();
            while (cs.isAfterLast() == false){
                s = cs.getString(0);
                cs.moveToNext();
                list_viec.add(s);
            }
            cs.close();
        }
        c.close();

        btn_func.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Openfeedback(Gravity.CENTER);
            }
        });
     }
    private void  Openfeedback(int gravity){
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_layout);
        Window window = dialog.getWindow();
        if(window == null){
            return;
        }
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        WindowManager.LayoutParams wLayoutParams = window.getAttributes();
        wLayoutParams.gravity = gravity;
        window.setAttributes(wLayoutParams);

        if(Gravity.BOTTOM == gravity){
            dialog.setCancelable(true);
        }else {
            dialog.setCancelable(false);
        }

        //khai bao cac thanh phan giao dien co trong dialog
        update_tkb = dialog.findViewById(R.id.update_tkb);
        luu_tkb = dialog.findViewById(R.id.luu_tkb);
        xem_list_tkb = dialog.findViewById(R.id.xem_list_tkb);
        close_dialog = dialog.findViewById(R.id.close_dialog);

        //dong
        close_dialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        database = openOrCreateDatabase("tkb_07.db", MODE_PRIVATE, null );
        //luu tkb
        luu_tkb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
//        update_tkb.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                String data = "";
//                for(String s: list_viec){
//                    data += s;
//                }
//                Toast.makeText(dialog.getContext(), data , Toast.LENGTH_SHORT).show();
//            }
//        });
        dialog.show();
    }
}