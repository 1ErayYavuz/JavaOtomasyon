package otomasyon.servis;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import otomasyon.model.Tahlil;

public class TahlilYonetimi implements IGelisimselIslemler {

    @Override
    public void ekle(Tahlil tahlil) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "INSERT INTO tahliller (hasta_tc, barkod_no, tahlil_adi, sonuc) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, tahlil.getHastaTC());
            ps.setString(2, tahlil.getBarkodNo());
            ps.setString(3, tahlil.getTahlilAdi());
            ps.setString(4, tahlil.getSonuc());
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Tahlil eklenemedi: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Tahlil> listele() {
        ArrayList<Tahlil> liste = new ArrayList<Tahlil>();
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return liste;
        }
        try {
            String sorgu = "SELECT * FROM tahliller";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String tc = rs.getString("hasta_tc");
                String barkod = rs.getString("barkod_no");
                String ad = rs.getString("tahlil_adi");
                String sonuc = rs.getString("sonuc");
                Tahlil t = new Tahlil(id, tc, barkod, ad, sonuc);
                liste.add(t);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Tahliller listelenemedi: " + e.getMessage());
        }
        return liste;
    }

    @Override
    public Tahlil ara(int id) {
        Tahlil bulunan = null;
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return bulunan;
        }
        try {
            String sorgu = "SELECT * FROM tahliller WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String tc = rs.getString("hasta_tc");
                String barkod = rs.getString("barkod_no");
                String ad = rs.getString("tahlil_adi");
                String sonuc = rs.getString("sonuc");
                bulunan = new Tahlil(id, tc, barkod, ad, sonuc);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Tahlil aranamadı: " + e.getMessage());
        }
        return bulunan;
    }

    @Override
    public ArrayList<Tahlil> ara(String tahlilAdi) {
        ArrayList<Tahlil> liste = new ArrayList<Tahlil>();
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return liste;
        }
        try {
            String sorgu = "SELECT * FROM tahliller WHERE tahlil_adi LIKE ? OR barkod_no LIKE ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, "%" + tahlilAdi + "%");
            ps.setString(2, "%" + tahlilAdi + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String tc = rs.getString("hasta_tc");
                String barkod = rs.getString("barkod_no");
                String ad = rs.getString("tahlil_adi");
                String sonuc = rs.getString("sonuc");
                Tahlil t = new Tahlil(id, tc, barkod, ad, sonuc);
                liste.add(t);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Tahlil aranamadı: " + e.getMessage());
        }
        return liste;
    }

    @Override
    public void guncelle(Tahlil tahlil) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "UPDATE tahliller SET hasta_tc = ?, barkod_no = ?, tahlil_adi = ?, sonuc = ? WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, tahlil.getHastaTC());
            ps.setString(2, tahlil.getBarkodNo());
            ps.setString(3, tahlil.getTahlilAdi());
            ps.setString(4, tahlil.getSonuc());
            ps.setInt(5, tahlil.getId());
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Tahlil güncellenemedi: " + e.getMessage());
        }
    }

    @Override
    public void sil(int id) {
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return;
        }
        try {
            String sorgu = "DELETE FROM tahliller WHERE id = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Tahlil silinemedi: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Tahlil> hastaYaGoreListele(String hastaTC) {
        ArrayList<Tahlil> liste = new ArrayList<Tahlil>();
        Connection baglanti = GirisSistemi.baglantiGetir();
        if (baglanti == null) {
            return liste;
        }
        try {
            String sorgu = "SELECT * FROM tahliller WHERE hasta_tc = ?";
            PreparedStatement ps = baglanti.prepareStatement(sorgu);
            ps.setString(1, hastaTC);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String tc = rs.getString("hasta_tc");
                String barkod = rs.getString("barkod_no");
                String ad = rs.getString("tahlil_adi");
                String sonuc = rs.getString("sonuc");
                Tahlil t = new Tahlil(id, tc, barkod, ad, sonuc);
                liste.add(t);
            }
            rs.close();
            ps.close();
            baglanti.close();
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Tahlil listelenemedi: " + e.getMessage());
        }
        return liste;
    }
}
