package otomasyon.model;

public class Tahlil {

    private int id;
    private String hastaTC;
    private String barkodNo;
    private String tahlilAdi;
    private String sonuc;

    public Tahlil(int id, String hastaTC, String barkodNo, String tahlilAdi, String sonuc) {
        this.id = id;
        this.hastaTC = hastaTC;
        this.barkodNo = barkodNo;
        this.tahlilAdi = tahlilAdi;
        this.sonuc = sonuc;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHastaTC() {
        return hastaTC;
    }

    public void setHastaTC(String hastaTC) {
        this.hastaTC = hastaTC;
    }

    public String getBarkodNo() {
        return barkodNo;
    }

    public void setBarkodNo(String barkodNo) {
        this.barkodNo = barkodNo;
    }

    public String getTahlilAdi() {
        return tahlilAdi;
    }

    public void setTahlilAdi(String tahlilAdi) {
        this.tahlilAdi = tahlilAdi;
    }

    public String getSonuc() {
        return sonuc;
    }

    public void setSonuc(String sonuc) {
        this.sonuc = sonuc;
    }
}
