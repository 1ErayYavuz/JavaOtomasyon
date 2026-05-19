package otomasyon.servis;

import java.util.ArrayList;
import otomasyon.model.Tahlil;

public interface IGelisimselIslemler extends ITahlilIslemleri {

    ArrayList<Tahlil> hastaYaGoreListele(String hastaTC);
}
