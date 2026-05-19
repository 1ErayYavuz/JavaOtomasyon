package otomasyon.servis;

import java.util.ArrayList;
import otomasyon.model.Personel;

public interface IPersonelIslemleri {

    void ekle(Personel personel, String kullaniciAdi, String sifre, String rol);

    ArrayList<Personel> listele();

    Personel ara(int id);

    ArrayList<Personel> ara(String ad);

    void guncelle(Personel personel);

    void sil(int id);
}
