package com.example.cardview.adapter;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cardview.R;
import com.example.cardview.doituong.KhachHang;
import com.example.cardview.main.Activity_NguyenLieu;
import com.example.cardview.main.Activity_ThongTinKH;

import java.util.ArrayList;

public class KhachHangAdt extends RecyclerView.Adapter<KhachHangAdt.KhViewHolder>{
    private Context mContext;
    private ArrayList<KhachHang> listKh;
    public KhachHangAdt(Context mContext){
        this.mContext = mContext;
    }
    public void setData(ArrayList<KhachHang> listKh){
        this.listKh = listKh;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public KhViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_list, parent, false);
        return new KhViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KhViewHolder holder, int position) {
        KhachHang khachHang = listKh.get(position);
        if(khachHang == null){
            return;
        }
        holder.txt_stt.setText((position+1)+"");
        holder.txt_ten.setText(khachHang.getTen_kh()+"");
        holder.txt_sl.setText(khachHang.getSoluong_kh()+"");
        holder.layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mContext, Activity_ThongTinKH.class);
                intent.putExtra("ten_kh", khachHang.getTen_kh());
                intent.putExtra("sdt_kh", khachHang.getSdt_kh());
                intent.putExtra("diachi_kh", khachHang.getDiachi_kh());
                intent.putExtra("ghichu_kh", khachHang.getGhichu_kh());
                intent.putExtra("soluong_kh", khachHang.getSoluong_kh()+"");
                mContext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        if (listKh != null){
            return listKh.size();
        }
        return 0;
    }

    public class KhViewHolder extends RecyclerView.ViewHolder{
        private TextView txt_stt,txt_ten,txt_sl;
        private LinearLayout layout;
        public KhViewHolder(@NonNull View itemView) {
            super(itemView);
            txt_sl = itemView.findViewById(R.id.txt_sl);
            txt_stt = itemView.findViewById(R.id.txt_stt);
            txt_ten = itemView.findViewById(R.id.txt_ten);
            layout = itemView.findViewById(R.id.layout_KH);
        }
    }
}
