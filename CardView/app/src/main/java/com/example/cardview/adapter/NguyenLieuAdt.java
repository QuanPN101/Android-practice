package com.example.cardview.adapter;

import static androidx.core.content.ContextCompat.startActivity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cardview.R;
import com.example.cardview.doituong.NguyenLieu;
import com.example.cardview.main.Activity_DanhSach;
import com.example.cardview.main.Activity_NguyenLieu;
import com.example.cardview.main.Activity_ThongTinKH;

import java.util.ArrayList;
import java.util.List;

public class NguyenLieuAdt extends RecyclerView.Adapter<NguyenLieuAdt.NlViewHolder>{
    private Context mContext;
    private ArrayList<NguyenLieu> listNl;
    SQLiteDatabase myDatabase_NguyenLieu;

    public NguyenLieuAdt(Context mContext){
        this.mContext = mContext;
    }
    public void setData(ArrayList<NguyenLieu> listNl){
        this.listNl = listNl;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NlViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_item_nguyenlieu, parent, false);
        return new NlViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NlViewHolder holder, int position) {
        NguyenLieu nguyenLieu = listNl.get(position);
        if(nguyenLieu == null){
            return;
        }
        holder.stt_nl.setText((position+1)+"");
        holder.nep_nl.setText(nguyenLieu.getNep_nl()+"kg");
        holder.thit_nl.setText(nguyenLieu.getThit_nl()+"kg");
        holder.la_nl.setText(nguyenLieu.getLa_nl()+"");
        holder.do_nl.setText(nguyenLieu.getDo_nl()+"kg");
        holder.khac_nl.setText(nguyenLieu.getKhac_nl()+"k");
    }
    @Override
    public int getItemCount() {
        if(listNl != null){
            return listNl.size();
        }
        return 0;
    }

    public class NlViewHolder extends RecyclerView.ViewHolder{
        private TextView stt_nl, do_nl, thit_nl, la_nl,nep_nl,khac_nl;
        LinearLayout layout_nl;
        public NlViewHolder(@NonNull View itemView) {
            super(itemView);
            stt_nl = itemView.findViewById(R.id.stt_nl);
            do_nl = itemView.findViewById(R.id.do_nl);
            thit_nl = itemView.findViewById(R.id.thit_nl);
            la_nl = itemView.findViewById(R.id.la_nl);
            nep_nl = itemView.findViewById(R.id.nep_nl);
            khac_nl = itemView.findViewById(R.id.khac_nl);
            layout_nl = itemView.findViewById(R.id.layout_nl);

        }
    }
}
