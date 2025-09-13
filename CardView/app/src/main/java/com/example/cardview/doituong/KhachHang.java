package com.example.cardview.doituong;

public class KhachHang {
    private String ten_kh;
    private int soluong_kh;
    private String diachi_kh;
    private String sdt_kh;
    private String ghichu_kh;

    public KhachHang(String ten_kh, int soluong_kh, String diachi_kh, String sdt_kh, String ghichu_kh) {
        this.ten_kh = ten_kh;
        this.soluong_kh = soluong_kh;
        this.diachi_kh = diachi_kh;
        this.sdt_kh = sdt_kh;
        this.ghichu_kh = ghichu_kh;
    }

    public String getTen_kh() {
        return ten_kh;
    }

    public void setTen_kh(String ten_kh) {
        this.ten_kh = ten_kh;
    }

    public int getSoluong_kh() {
        return soluong_kh;
    }

    public void setSoluong_kh(int soluong_kh) {
        this.soluong_kh = soluong_kh;
    }

    public String getDiachi_kh() {
        return diachi_kh;
    }

    public void setDiachi_kh(String diachi_kh) {
        this.diachi_kh = diachi_kh;
    }

    public String getSdt_kh() {
        return sdt_kh;
    }

    public void setSdt_kh(String sdt_kh) {
        this.sdt_kh = sdt_kh;
    }

    public String getGhichu_kh() {
        return ghichu_kh;
    }

    public void setGhichu_kh(String ghichu_kh) {
        this.ghichu_kh = ghichu_kh;
    }
}
