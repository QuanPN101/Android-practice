package com.example.banhchung;

public class DonHang {
    private String TenKh;
    private int DonGia;
    private int Sl;
    private int ThanhTien;

    public DonHang(String tenKh, int donGia, int sl, int thanhTien) {
        TenKh = tenKh;
        DonGia = donGia;
        Sl = sl;
        ThanhTien = thanhTien;
    }

    public String getTenKh() {
        return TenKh;
    }

    public void setTenKh(String tenKh) {
        TenKh = tenKh;
    }

    public int getDonGia() {
        return DonGia;
    }

    public void setDonGia(int donGia) {
        DonGia = donGia;
    }

    public int getSl() {
        return Sl;
    }

    public void setSl(int sl) {
        Sl = sl;
    }

    public int getThanhTien() {
        return ThanhTien;
    }

    public void setThanhTien(int thanhTien) {
        ThanhTien = thanhTien;
    }

    @Override
    public String toString() {
        return "DonHang{" +
                "TenKh='" + TenKh + '\'' +
                ", DonGia=" + DonGia +
                ", Sl=" + Sl +
                ", ThanhTien=" + ThanhTien +
                '}';
    }
}
