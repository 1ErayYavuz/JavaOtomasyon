package otomasyon.servis;

import java.util.ArrayList;
import otomasyon.model.Tahlil;

public interface ITahlilIslemleri {

    void ekle(Tahlil tahlil);

    ArrayList<Tahlil> listele();

    Tahlil ara(int id);

    ArrayList<Tahlil> ara(String tahlilAdi);

    void guncelle(Tahlil tahlil);

    void sil(int id);
}
