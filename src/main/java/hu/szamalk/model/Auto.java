package hu.szamalk.model;

public class Auto {
    private String marka, rsz;
    private int gyartev, ar;
    private String tulaj;

    public Auto(String marka, String rsz, int gyartev, int ar, String tulaj) {
        this.marka = marka;
        this.rsz = rsz;
        this.gyartev = gyartev;
        this.ar = ar;
        this.tulaj = tulaj;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getRsz() {
        return rsz;
    }

    public void setRsz(String rsz) {
        this.rsz = rsz;
    }

    public int getGyartev() {
        return gyartev;
    }

    public void setGyartev(int gyartev) {
        this.gyartev = gyartev;
    }

    public int getAr() {
        return ar;
    }

    public void setAr(int ar) {
        this.ar = ar;
    }

    public String getTulaj() {
        return tulaj;
    }

    public void setTulaj(String tulaj) {
        this.tulaj = tulaj;
    }
}
