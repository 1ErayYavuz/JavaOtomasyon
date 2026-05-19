package otomasyon.servis;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GirisSistemi {

    public static String aktifRol = "";

    private static final String SA_SIFRE = "Lab2024!";

    // SQL Server'ın erişebileceği güvenli ortak klasör yolu
    private static final String MDF_YOLU = "C:\\Program Files\\Microsoft SQL Server\\MSSQL17.SQLEXPRESS\\MSSQL\\DATA\\LaboratuvarDB.mdf";

    private static final String BAGLANTI_URL =
            "jdbc:sqlserver://localhost:1433;"
            + "AttachDbFilename=" + MDF_YOLU + ";"
            + "databaseName=LaboratuvarDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    public static Connection baglantiGetir() {
        Connection baglanti = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            baglanti = DriverManager.getConnection(BAGLANTI_URL, "sa", SA_SIFRE);
        } catch (ClassNotFoundException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "JDBC sürücüsü bulunamadı: " + e.getMessage());
        } catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Veritabanı bağlantı hatası: " + e.getMessage());
        }
        return baglanti;
    }
}
