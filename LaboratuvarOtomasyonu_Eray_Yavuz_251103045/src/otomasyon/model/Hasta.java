package otomasyon.model;

public class Hasta {

    private int id;
    private String tcKimlikNo;
    private String adSoyad;
    private int yas;

    public Hasta(int id, String tcKimlikNo, String adSoyad, int yas) {
        this.id = id;
        this.tcKimlikNo = tcKimlikNo;
        this.adSoyad = adSoyad;
        this.yas = yas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTcKimlikNo() {
        return tcKimlikNo;
    }

    public void setTcKimlikNo(String tcKimlikNo) {
        this.tcKimlikNo = tcKimlikNo;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        this.yas = yas;
    }
}
