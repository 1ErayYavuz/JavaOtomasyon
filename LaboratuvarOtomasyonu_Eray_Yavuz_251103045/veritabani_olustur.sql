-- LaboratuvarDB veritabani tablolari
-- Bu scripti SQL Server Management Studio (SSMS) ile calistirin

USE LaboratuvarDB;
GO

-- Kullanicilar tablosu
CREATE TABLE kullanicilar (
    id INT IDENTITY(1,1) PRIMARY KEY,
    kullanici_adi NVARCHAR(50) NOT NULL,
    sifre NVARCHAR(50) NOT NULL,
    rol NVARCHAR(20) NOT NULL  -- 'admin' veya 'doktor'
);
GO

-- Personeller tablosu
CREATE TABLE personeller (
    id INT IDENTITY(1,1) PRIMARY KEY,
    ad_soyad NVARCHAR(100) NOT NULL,
    gorev NVARCHAR(100) NOT NULL
);
GO

-- Hastalar tablosu
CREATE TABLE hastalar (
    id INT IDENTITY(1,1) PRIMARY KEY,
    tc_kimlik_no NVARCHAR(11) NOT NULL,
    ad_soyad NVARCHAR(100) NOT NULL,
    yas INT NOT NULL
);
GO

-- Tahliller tablosu
CREATE TABLE tahliller (
    id INT IDENTITY(1,1) PRIMARY KEY,
    hasta_tc NVARCHAR(11) NOT NULL,
    barkod_no NVARCHAR(50) NOT NULL,
    tahlil_adi NVARCHAR(100) NOT NULL,
    sonuc NVARCHAR(200) NOT NULL
);
GO

-- Ornek kullanici verileri
INSERT INTO kullanicilar (kullanici_adi, sifre, rol) VALUES ('admin', '1234', 'admin');
INSERT INTO kullanicilar (kullanici_adi, sifre, rol) VALUES ('doktor1', '1234', 'doktor');
GO
