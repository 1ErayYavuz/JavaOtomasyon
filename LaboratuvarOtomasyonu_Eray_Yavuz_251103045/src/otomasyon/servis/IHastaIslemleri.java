package otomasyon.servis;

import java.util.ArrayList;
import otomasyon.model.Hasta;

public interface IHastaIslemleri {

    void ekle(Hasta hasta);

    ArrayList<Hasta> listele();

    Hasta ara(int id);

    ArrayList<Hasta> ara(String adSoyad);

    void guncelle(Hasta hasta);

    void sil(int id);
}
