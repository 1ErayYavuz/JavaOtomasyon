package otomasyon.servis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import otomasyon.model.Personel;

public class PersonelYonetimi implements IPersonelIslemleri {

    @Override
    public void ekle(Personel personel, String kullaniciAdi, String sifre, String rol) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            // 0. Kullanıcı adının benzersiz olup olmadığını kontrol et
            String sorguKontrol = "SELECT COUNT(*) FROM kullanicilar WHERE kullanici_adi = ?";
            PreparedStatement psKontrol = baglanti.prepareStatement(sorguKontrol);
            psKontrol.setString(1, kullaniciAdi);
            ResultSet rsKontrol = psKontrol.executeQuery();
            if (rsKontrol.next() && rsKontrol.getInt(1) > 0) {
                javax.swing.JOptionPane.showMessageDialog(null, 
                        "Bu kullanıcı adı ('" + kullaniciAdi + "') zaten sistemde kayıtlı!\nLütfen farklı bir kullanıcı adı seçin.", 
                        "Kullanıcı Adı Çakışması", 
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                rsKontrol.close();
                psKontrol.close();
                baglanti.close();
                return;
            }
            rsKontrol.close();
            psKontrol.close();

            // 1. Personeli ekle
            String sorguPersonel = "INSERT INTO personeller (ad_soyad, gorev) VALUES (?, ?)";
            PreparedStatement ps1 = baglanti.prepareStatement(sorguPersonel);
            ps1.setString(1, personel.getAdSoyad());
            ps1.setString(2, personel.getGorev());
            ps1.executeUpdate();
            ps1.close();

            // 2. Giriş bilgilerini kullanicilar tablosuna ekle
            String sorguKullanici = "INSERT INTO kullanicilar (kullanici_adi, sifre, rol) VALUES (?, ?, ?)";
            PreparedStatement ps2 = baglanti.prepareStatement(sorguKullanici);
            ps2.setString(1, kullaniciAdi);
            ps2.setString(2, sifre);
            ps2.setString(3, rol);
            ps2.executeUpdate();
            ps2.close();

            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Personel ve Giriş Kaydı eklenemedi: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Personel> listele() {
        ArrayList<Personel> liste = new ArrayList<Personel>();
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return liste;
        }
        try {
            String sorgu = "SELECT * FROM personeller";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String adSoyad = rs.getString("ad_soyad");
                String gorev = rs.getString("gorev");
                Personel p = new Personel(id, adSoyad, gorev);
                liste.add(p);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Personel listelenemedi: " + e.getMessage());
        }
        return liste;
    }

    @Override
    public Personel ara(int id) {
        Personel bulunan = null;
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return bulunan;
        }
        try {
            String sorgu = "SELECT * FROM personeller WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String adSoyad = rs.getString("ad_soyad");
                String gorev = rs.getString("gorev");
                bulunan = new Personel(id, adSoyad, gorev);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Personel aranamadı: " + e.getMessage());
        }
        return bulunan;
    }

    @Override
    public ArrayList<Personel> ara(String ad) {
        ArrayList<Personel> liste = new ArrayList<Personel>();
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return liste;
        }
        try {
            String sorgu = "SELECT * FROM personeller WHERE ad_soyad LIKE ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, "%" + ad + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String adSoyad = rs.getString("ad_soyad");
                String gorev = rs.getString("gorev");
                Personel p = new Personel(id, adSoyad, gorev);
                liste.add(p);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Personel aranamadı: " + e.getMessage());
        }
        return liste;
    }

    @Override
    public void guncelle(Personel personel) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "UPDATE personeller SET ad_soyad = ?, gorev = ? WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, personel.getAdSoyad());
            ps.setString(2, personel.getGorev());
            ps.setInt(3, personel.getId());
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Personel güncellenemedi: " + e.getMessage());
        }
    }

    @Override
    public void sil(int id) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "DELETE FROM personeller WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Personel silinemedi: " + e.getMessage());
        }
    }
}
