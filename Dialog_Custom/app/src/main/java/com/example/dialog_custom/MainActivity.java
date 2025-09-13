package com.example.dialog_custom;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnop = findViewById(R.id.btnop);
        Button btndia = findViewById(R.id.btndia);

        btnop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Openfeedback(Gravity.CENTER);
            }
        });
        btndia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Openfeedback(Gravity.BOTTOM);
            }
        });
    }
    private void  Openfeedback(int gavity){
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.layout_dialog_feedback);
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
        Button btnNo = dialog.findViewById(R.id.btnNo);
        Button btnSend = dialog.findViewById(R.id.btnSend);
        EditText edtTen;
        edtTen = dialog.findViewById(R.id.edtTen);
        btnNo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, edtTen.getText().toString(), Toast.LENGTH_SHORT).show();
            }
        });
        dialog.show();
    }

}