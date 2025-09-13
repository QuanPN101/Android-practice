package com.example.customlistview;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class MyArrayAdapter extends ArrayAdapter<Phone> {
    Activity context;
    int id_layout;
    ArrayList<Phone> mylist;
    //tao contructer de Main goi den va truyen vao

    public MyArrayAdapter(Activity context, int id_layout, ArrayList<Phone> mylist) {
        super(context, id_layout, mylist);
        this.context = context;
        this.id_layout = id_layout;
        this.mylist = mylist;
    }
    //goi ham get view tien hanh sap xep

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // tao de chua layout
        LayoutInflater myflater = context.getLayoutInflater();
        //dat id layout
        convertView = myflater.inflate(id_layout, null);
        //lay ptu trong mang
        Phone myphone = mylist.get(position);
        //khai bao tham chieu id va hien thi lenimg view
        ImageView imgPhone = convertView.findViewById(R.id.imgPhone);
        imgPhone.setImageResource(myphone.getImg());
        //khai bao tham chieu id ten dien thoai len text view
        TextView txtPhone = convertView.findViewById(R.id.txtPhone);
        txtPhone.setText(myphone.getName());
        return convertView;
    }
}
