package com.example.cardview.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cardview.main.Activity_DanhSach;
import com.example.cardview.main.Activity_DoanhThu;
import com.example.cardview.main.Activity_NguyenLieu;
import com.example.cardview.R;
import com.example.cardview.doituong.User;

import java.util.ArrayList;

public class UserAdt extends RecyclerView.Adapter<UserAdt.UserViewHolder>{
    private Context mContext;
    private ArrayList<User> listUser;

    public UserAdt(Context mContext) {
        this.mContext = mContext;
    }
    public void setData(ArrayList<User> list){
        this.listUser = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_id, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = listUser.get(position);
        if(user == null){
            return;
        }
        holder.img.setImageResource(user.getImg());
        holder.tv_img.setText(user.getName());

        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onClickGoToDetail(user);
            }
        });
    }
    private void onClickGoToDetail(User user){
        if(user.getName().equals("Danh sách")){
            Intent intent = new Intent(mContext, Activity_DanhSach.class);
            mContext.startActivity(intent);
        }
        if(user.getName().equals("Nguyên liệu")){
            Intent intent = new Intent(mContext, Activity_NguyenLieu.class);
            mContext.startActivity(intent);
        }
        if(user.getName().equals("Doanh thu")){
            Intent intent = new Intent(mContext, Activity_DoanhThu.class);
            mContext.startActivity(intent);
        }
    }

    @Override
    public int getItemCount() {
        if(listUser != null){
            return listUser.size();
        }
        return 0;
    }

    public class UserViewHolder extends RecyclerView.ViewHolder{
        private ImageView img;
        private TextView tv_img;
        private CardView cardView;
        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.img);
            tv_img = itemView.findViewById(R.id.tv_img);
            cardView = itemView.findViewById(R.id.layout_item);
        }
    }
}
