package com.example.banhchung;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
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
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyArrayAdapter extends RecyclerView.Adapter<MyArrayAdapter.NguoiViewHolder> implements Filterable {

    TextView edtTen1, edtSdt1, edtDiaChi1, edtSoLuong1,edtThanhTien, edtDonGia;
    Context context;
    ArrayList<NguoiDatHang> listNguoi;
    ArrayList<NguoiDatHang> listNguoiOld;
    SQLiteDatabase database;
    ArrayList<DonHang> listDonHang;

    @Override
    public int getItemCount() {
        if(listNguoi != null){
            return listNguoi.size();
        }
        return 0;
    }
    public class NguoiViewHolder extends RecyclerView.ViewHolder{

        private TextView stt, ten_sdt, sl_nl_dc, gc;
        private CardView layout_item;
        public NguoiViewHolder(@NonNull View itemView) {
            super(itemView);

            stt = itemView.findViewById(R.id.stt);
            ten_sdt = itemView.findViewById(R.id.ten_sdt);
            sl_nl_dc = itemView.findViewById(R.id.sl_nl_dc);
            gc = itemView.findViewById(R.id.gc);
            layout_item = itemView.findViewById(R.id.layout_item);
        }
    }
    public MyArrayAdapter(Context context) {
        this.context = context;
    }

    public void setData(ArrayList<NguoiDatHang> list){
        this.listNguoi = list;
        this.listNguoiOld = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NguoiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_list_view, parent, false);

        return new NguoiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NguoiViewHolder holder, int position) {
        NguoiDatHang nguoi = listNguoi.get(position);

        if(nguoi == null){
            return;
        }

        holder.stt.setText(position+1+"");
        holder.ten_sdt.setText(nguoi.getTen()+" - "+nguoi.getSdt());
        holder.sl_nl_dc.setText(nguoi.getSoluong()+" cái"+" - "+nguoi.getNgaylay()+" lấy"+" - "+nguoi.getDiachi());
        holder.gc.setText(nguoi.getGhichu());

        holder.layout_item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Openfeedback(Gravity.BOTTOM, nguoi);
            }
        });
    }

    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override
            protected FilterResults performFiltering(CharSequence constraint) {
                String search = constraint.toString();
                if(search.isEmpty()){
                    listNguoi = listNguoiOld;
                } else {
                    ArrayList<NguoiDatHang> list = new ArrayList<>();
                    for (NguoiDatHang nguoi : listNguoiOld){
                        if(nguoi.getTen().toLowerCase().contains(search.toLowerCase())){
                            list.add(nguoi);
                        }
                    }

                    listNguoi = list;
                }

                FilterResults filterResults = new FilterResults();
                filterResults.values = listNguoi;

                return filterResults;
            }

            @Override
            protected void publishResults(CharSequence constraint, FilterResults results) {
                listNguoi = (ArrayList<NguoiDatHang>) results.values;
                notifyDataSetChanged();
            }
        };
    }

    private void  Openfeedback(int gavity, NguoiDatHang nguoiDatHang){
        final Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_list);

        Window window = dialog.getWindow();
        if(window == null){
            return;
        }
        window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

        WindowManager.LayoutParams wLayoutParams = window.getAttributes();
        wLayoutParams.gravity = wLayoutParams.gravity;
        window.setAttributes(wLayoutParams);

        Button btnSua = dialog.findViewById(R.id.btnSua);
        Button btnXoa = dialog.findViewById(R.id.btnXoa);
        Button btnThoi = dialog.findViewById(R.id.btnThoi);
        Button btnTinhtien = dialog.findViewById(R.id.btnTinhtien);

        edtTen1 = dialog.findViewById(R.id.edtTen1);
        edtSdt1 = dialog.findViewById(R.id.edtSdt1);
        edtDiaChi1 = dialog.findViewById(R.id.edtDiachi1);
        edtSoLuong1 = dialog.findViewById(R.id.edtSoluong1);

        edtThanhTien = dialog.findViewById(R.id.edtThanhTien);
        edtDonGia = dialog.findViewById(R.id.edtDonGia);

        edtTen1.setText(nguoiDatHang.getTen());
        edtSdt1.setText(nguoiDatHang.getSdt());
        edtDiaChi1.setText(nguoiDatHang.getDiachi());
        edtSoLuong1.setText(nguoiDatHang.getSoluong()+"");

        if(Gravity.BOTTOM == gavity){
            dialog.setCancelable(true);
        }else {
            dialog.setCancelable(false);
        }

        database = dialog.getContext().openOrCreateDatabase("h.db", Context.MODE_PRIVATE, null);

        btnSua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Ten = edtTen1.getText().toString();
                String Sdt = edtSdt1.getText().toString();
                String DiaChi = edtDiaChi1.getText().toString();
                int SoLuong = Integer.parseInt(edtSoLuong1.getText().toString());

                ContentValues values = new ContentValues();

                values.put("Sdt", Sdt);
                values.put("DiaChi", DiaChi);
                values.put("SoLuong", SoLuong);

                int n = database.update("tbl_banh", values, "Ten = ? ", new String[]{Ten} );
                String msg = "";
                if(n == 0){
                    msg = "Không có tên này";
                }else {
                    msg = "Sửa thành công";
                }
                Toast.makeText(context, msg , Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        btnXoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String Ten = edtTen1.getText().toString();
                int n = database.delete("tbl_banh", "Ten = ?", new String[]{Ten});
                String msg = "";
                if(n == 0){
                    msg = "Không có tên này";
                }else {
                    msg = "Xóa thành công";
                }
                Toast.makeText(context, msg , Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });
        listDonHang = new ArrayList<>();
        btnTinhtien.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String msg = "";
                int sl = Integer.parseInt((edtSoLuong1.getText().toString()));
                if(edtDonGia.getText().toString().equals("")){
                    msg = "Vui lòng nhập đơn giá!";
                    Toast.makeText(context, msg , Toast.LENGTH_SHORT).show();
                }else{
                    int dongia = Integer.parseInt(edtDonGia.getText().toString());
                    int tien = sl * dongia;
                    edtThanhTien.setText(tien+"");
                    listDonHang.add(new DonHang(edtTen1.getText().toString(), dongia, sl, tien));
                }
            }
        });
        btnThoi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        notifyDataSetChanged();
        dialog.show();
    }
}















