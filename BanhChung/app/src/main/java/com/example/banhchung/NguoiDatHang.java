package com.example.banhchung;

public class NguoiDatHang {
    private String Ten;
    private String Sdt;
    private String Diachi;
    private int Soluong;
    private int Ngaylay;
    private String Ghichu;

    public String getTen() {
        return Ten;
    }

    public void setTen(String ten) {
        Ten = ten;
    }

    public String getSdt() {
        return Sdt;
    }

    public void setSdt(String sdt) {
        Sdt = sdt;
    }

    public String getDiachi() {
        return Diachi;
    }

    public void setDiachi(String diachi) {
        Diachi = diachi;
    }

    public int getSoluong() {
        return Soluong;
    }

    public void setSoluong(int soluong) {
        Soluong = soluong;
    }

    public int getNgaylay() {
        return Ngaylay;
    }

    public void setNgaylay(int ngaylay) {
        Ngaylay = ngaylay;
    }

    public String getGhichu() {
        return Ghichu;
    }

    public void setGhichu(String ghichu) {
        Ghichu = ghichu;
    }

    public NguoiDatHang(String ten, String sdt, String diachi, int soluong, int ngaylay, String ghichu) {
        Ten = ten;
        Sdt = sdt;
        Diachi = diachi;
        Soluong = soluong;
        Ngaylay = ngaylay;
        Ghichu = ghichu;
    }
}
