package com.example.sqllite;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    EditText edtlop, edtmalop, edtsiso;
    Button btnthem, btnxoa, btnsua, btntruyvan;
    ListView lv;
    ArrayList<String> mylist;
    ArrayAdapter<String> myadt;
    SQLiteDatabase mydtb;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // anh xa
        edtlop = findViewById(R.id.edtlop);
        edtmalop = findViewById(R.id.edtmalop);
        edtsiso = findViewById(R.id.edtsiso);
        btnsua = findViewById(R.id.btnsua);
        btnthem = findViewById(R.id.btnthem);
        btnxoa = findViewById(R.id.btnxoa);
        btntruyvan = findViewById(R.id.btntruyvan);
        // tao list view
        lv = findViewById(R.id.lv);
        mylist = new ArrayList<>();
        myadt = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, mylist);
        lv.setAdapter(myadt);

        //tao csdl
        mydtb = openOrCreateDatabase("qlsv.db", MODE_PRIVATE, null);

        //tao table chua du lieu
        try {
            String sql = "CREATE TABLE tbl_lop(malop TEXT primary key, tenlop TEXT, siso INTERGER)";
            mydtb.execSQL(sql);
        }catch (Exception e){
            Log.e("error", "Table da ton tai");
        }

        btnthem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String malop = edtmalop.getText().toString();
                String tenlop = edtlop.getText().toString();
                int siso = Integer.parseInt(edtsiso.getText().toString());
                ContentValues myvalue = new ContentValues();

                myvalue.put("malop", malop);
                myvalue.put("tenlop", tenlop);
                myvalue.put("siso", siso);
                String msg = "";
                if(mydtb.insert("tbl_lop", null, myvalue) == -1){
                    msg = "Thêm không thành công";
                }else {
                    msg = "Thành công";
                }
                Toast.makeText(MainActivity.this, msg , Toast.LENGTH_SHORT).show();
            }
        });

        btnxoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String malop = edtmalop.getText().toString();
                int n = mydtb.delete("tbl_lop", "malop = ?", new String[]{malop});
                String msg = "";
                if(n == 0){
                    msg = "Không có mã này";
                }else {
                    msg = "Xóa thành công";
                }
                Toast.makeText(MainActivity.this, msg , Toast.LENGTH_SHORT).show();
            }
        });

        btnsua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int siso = Integer.parseInt(edtsiso.getText().toString());
                String malop = edtmalop.getText().toString();
                ContentValues myvalues = new ContentValues();
                myvalues.put("siso",siso);
                int n = mydtb.update("tbl_lop", myvalues, "malop = ?", new String[]{malop});
                String msg = "";
                if(n == 0){
                    msg = "Không có mã này";
                }else {
                    msg = "Sửa thành công";
                }
                Toast.makeText(MainActivity.this, msg , Toast.LENGTH_SHORT).show();
            }
        });

        btntruyvan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                mylist.clear();
                Cursor c = mydtb.query("tbl_lop", null, null, null, null, null, null);
                c.moveToNext();
                String data = "";
                while (c.isAfterLast() == false){
                    data = c.getString(0) + " " +c.getString(1) + " " + c.getString(2);
                    c.moveToNext();
                    mylist.add(data);
                }
                c.close();
                myadt.notifyDataSetChanged();
            }
        });
    }
}