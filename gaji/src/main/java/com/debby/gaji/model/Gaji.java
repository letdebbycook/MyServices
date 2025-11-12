package com.debby.gaji.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Gaji {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String namaKaryawan;
    private String golongan;
    private Double jumlahGaji;
    private Double gajiPokok;
    private Double tunjangan;

    public String getNamaKaryawan() {
        return namaKaryawan;
    }

    public String getGolongan() {
        return golongan;
    }

    public Double getJumlahGaji() {
        return jumlahGaji;
    }

    public void setNamaKaryawan(String namaKaryawan) {
        this.namaKaryawan = namaKaryawan;
    }

    public void setGolongan(String golongan) {
        this.golongan = golongan;
    }

    public void setJumlahGaji(Double jumlahGaji) {
        this.jumlahGaji = jumlahGaji;
    }

    public Double getGajiPokok() {
        return gajiPokok;
    }

    public Double getTunjangan() {
        return tunjangan;
    }

    public void setGajiPokok(Double gajiPokok) {
        this.gajiPokok = gajiPokok;
    }

    public void setTunjangan(Double tunjangan) {
        this.tunjangan = tunjangan;
    }
}
