package otomasyon.servis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import otomasyon.model.Hasta;

public class HastaYonetimi implements IHastaIslemleri {

    @Override
    public void ekle(Hasta hasta) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "INSERT INTO hastalar (tc_kimlik_no, ad_soyad, yas) VALUES (?, ?, ?)";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, hasta.getTcKimlikNo());
            ps.setString(2, hasta.getAdSoyad());
            ps.setInt(3, hasta.getYas());
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Hasta eklenemedi: " + e.getMessage());
        }
    }

    public Hasta tcNoIleBul(String tcNo) {
        Hasta bulunan = null;
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return bulunan;
        }
        try {
            String sorgu = "SELECT * FROM hastalar WHERE tc_kimlik_no = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, tcNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int id = rs.getInt("id");
                String tc = rs.getString("tc_kimlik_no");
                String ad = rs.getString("ad_soyad");
                int yas = rs.getInt("yas");
                bulunan = new Hasta(id, tc, ad, yas);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Hasta sorgulama hatası: " + e.getMessage());
        }
        return bulunan;
    }

    @Override
    public ArrayList<Hasta> listele() {
        ArrayList<Hasta> liste = new ArrayList<Hasta>();
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return liste;
        }
        try {
            String sorgu = "SELECT * FROM hastalar";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String tc = rs.getString("tc_kimlik_no");
                String adSoyad = rs.getString("ad_soyad");
                int yas = rs.getInt("yas");
                Hasta h = new Hasta(id, tc, adSoyad, yas);
                liste.add(h);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Hastalar listelenemedi: " + e.getMessage());
        }
        return liste;
    }

    @Override
    public Hasta ara(int id) {
        Hasta bulunan = null;
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return bulunan;
        }
        try {
            String sorgu = "SELECT * FROM hastalar WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String tc = rs.getString("tc_kimlik_no");
                String adSoyad = rs.getString("ad_soyad");
                int yas = rs.getInt("yas");
                bulunan = new Hasta(id, tc, adSoyad, yas);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Hasta aranamadı: " + e.getMessage());
        }
        return bulunan;
    }

    @Override
    public ArrayList<Hasta> ara(String adSoyad) {
        ArrayList<Hasta> liste = new ArrayList<Hasta>();
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return liste;
        }
        try {
            String sorgu = "SELECT * FROM hastalar WHERE ad_soyad LIKE ? OR tc_kimlik_no LIKE ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, "%" + adSoyad + "%");
            ps.setString(2, "%" + adSoyad + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String tc = rs.getString("tc_kimlik_no");
                String ad = rs.getString("ad_soyad");
                int yas = rs.getInt("yas");
                Hasta h = new Hasta(id, tc, ad, yas);
                liste.add(h);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Hasta aranamadı: " + e.getMessage());
        }
        return liste;
    }

    @Override
    public void guncelle(Hasta hasta) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "UPDATE hastalar SET tc_kimlik_no = ?, ad_soyad = ?, yas = ? WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, hasta.getTcKimlikNo());
            ps.setString(2, hasta.getAdSoyad());
            ps.setInt(3, hasta.getYas());
            ps.setInt(4, hasta.getId());
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Hasta güncellenemedi: " + e.getMessage());
        }
    }

    @Override
    public void sil(int id) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "DELETE FROM hastalar WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Hasta silinemedi: " + e.getMessage());
        }
    }
}
