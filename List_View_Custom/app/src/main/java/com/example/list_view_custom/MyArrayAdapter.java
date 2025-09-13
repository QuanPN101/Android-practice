package com.example.list_view_custom;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MyArrayAdapter extends ArrayAdapter<Nguoi> {
    Context context;
    int id_layout;
    ArrayList<Nguoi> myarr;
    //tao contructer
    public MyArrayAdapter( Context context, int resource, ArrayList<Nguoi> objects) {
        super(context, resource, objects);
        this.context = context;
        this.id_layout = resource;
        this.myarr = objects;

    }
    @NonNull
    @Override
    public View getView(int position,@NonNull View convertView,@NonNull ViewGroup parent) {
        convertView = LayoutInflater.from(context).inflate(R.layout.layout, parent, false);
        Nguoi nguoi =myarr.get(position);

        TextView stt = convertView.findViewById(R.id.stt);
        String tt = String.valueOf(nguoi.getStt());
        stt.setText(tt);

        TextView ten = convertView.findViewById(R.id.ten);
        ten.setText(nguoi.getTen());

        TextView sdt = convertView.findViewById(R.id.sdt);
        sdt.setText(nguoi.getSdt());

        TextView sl = convertView.findViewById(R.id.sl);
        String SL = String.valueOf(nguoi.getSoLuong());
        sl.setText(SL);

        TextView ngaylay = convertView.findViewById(R.id.ngaylay);
        String nl = String.valueOf(nguoi.getNgayLay());
        ngaylay.setText(nl);

        TextView diachi = convertView.findViewById(R.id.diachi);
        diachi.setText(nguoi.getDiaChi());

        TextView ghichu = convertView.findViewById(R.id.ghichu);
        ghichu.setText(nguoi.getGhiChu());

        return  convertView;

    }
}
