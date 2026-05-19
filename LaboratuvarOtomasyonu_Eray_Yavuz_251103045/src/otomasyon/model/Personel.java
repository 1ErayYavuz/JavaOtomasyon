package otomasyon.model;

public class Personel {

    private int id;
    private String adSoyad;
    private String gorev;

    public Personel(int id, String adSoyad, String gorev) {
        this.id = id;
        this.adSoyad = adSoyad;
        this.gorev = gorev;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public String getGorev() {
        return gorev;
    }

    public void setGorev(String gorev) {
        this.gorev = gorev;
    }
}
