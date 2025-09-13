package com.example.list_view_custom;

public class Nguoi {
    private int Stt;
    private String Ten;
    private String Sdt;
    private String DiaChi;
    private int SoLuong;
    private int NgayLay;
    private String GhiChu;

    public String getSdt() {
        return Sdt;
    }

    public void setSdt(String sdt) {
        Sdt = sdt;
    }

    public int getStt() {
        return Stt;
    }

    public void setStt(int stt) {
        Stt = stt;
    }

    public String getTen() {
        return Ten;
    }

    public void setTen(String ten) {
        Ten = ten;
    }

    public String getDiaChi() {
        return DiaChi;
    }

    public void setDiaChi(String diaChi) {
        DiaChi = diaChi;
    }

    public int getSoLuong() {
        return SoLuong;
    }

    public void setSoLuong(int soLuong) {
        SoLuong = soLuong;
    }

    public int getNgayLay() {
        return NgayLay;
    }

    public void setNgayLay(int ngayLay) {
        NgayLay = ngayLay;
    }

    public String getGhiChu() {
        return GhiChu;
    }

    public void setGhiChu(String ghiChu) {
        GhiChu = ghiChu;
    }
    public Nguoi(int stt, String ten, String sdt,String diaChi, int soLuong, int ngayLay, String ghiChu) {
        this.Stt = stt;
        this.Ten = ten;
        this.Sdt = sdt;
        this.DiaChi = diaChi;
        this.SoLuong = soLuong;
        this.NgayLay = ngayLay;
        this.GhiChu = ghiChu;
    }
}
