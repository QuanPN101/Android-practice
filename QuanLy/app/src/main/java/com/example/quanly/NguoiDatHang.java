package com.example.quanly;

public class NguoiDatHang {
        private String Ten;
        private String Sdt;
        private String DiaChi;
        private int SoLuong;
        private String GhiChu;
        private int NgayLay;

        public NguoiDatHang(String ten, String sdt, String diaChi, int soLuong, String ghiChu, int ngayLay) {
            Ten = ten;
            Sdt = sdt;
            DiaChi = diaChi;
            SoLuong = soLuong;
            GhiChu = ghiChu;
            NgayLay = ngayLay;
        }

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

        public String getGhiChu() {
            return GhiChu;
        }

        public void setGhiChu(String ghiChu) {
            GhiChu = ghiChu;
        }

        public int getNgayLay() {
            return NgayLay;
        }

        public void setNgayLay(int ngayLay) {
            NgayLay = ngayLay;
        }

        @Override
        public String toString() {
            return "NguoiDatHang{" +
                    "Ten='" + Ten + '\'' +
                    ", Sdt='" + Sdt + '\'' +
                    ", DiaChi='" + DiaChi + '\'' +
                    ", SoLuong=" + SoLuong +
                    ", GhiChu='" + GhiChu + '\'' +
                    ", NgayLay=" + NgayLay +
                    '}';
        }
}
