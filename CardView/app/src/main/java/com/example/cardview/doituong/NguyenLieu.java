package com.example.cardview.doituong;

public class NguyenLieu {
    private int nep_nl;
    private int thit_nl;
    private int do_nl;
    private int la_nl;
    private int khac_nl;

    public NguyenLieu(int nep_nl, int thit_nl, int do_nl, int la_nl, int khac_nl) {
        this.nep_nl = nep_nl;
        this.thit_nl = thit_nl;
        this.do_nl = do_nl;
        this.la_nl = la_nl;
        this.khac_nl = khac_nl;
    }

    public int getNep_nl() {
        return nep_nl;
    }

    public void setNep_nl(int nep_nl) {
        this.nep_nl = nep_nl;
    }

    public int getThit_nl() {
        return thit_nl;
    }

    public void setThit_nl(int thit_nl) {
        this.thit_nl = thit_nl;
    }

    public int getDo_nl() {
        return do_nl;
    }

    public void setDo_nl(int do_nl) {
        this.do_nl = do_nl;
    }

    public int getLa_nl() {
        return la_nl;
    }

    public void setLa_nl(int la_nl) {
        this.la_nl = la_nl;
    }

    public int getKhac_nl() {
        return khac_nl;
    }

    public void setKhac_nl(int khac_nl) {
        this.khac_nl = khac_nl;
    }
}
