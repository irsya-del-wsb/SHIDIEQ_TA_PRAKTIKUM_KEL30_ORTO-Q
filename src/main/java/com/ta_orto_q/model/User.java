package com.ta_orto_q.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class User {

    private String Nama;
    private String Alamat;
    private String NoHp;
    private String Layanan;
    private String NomorAntrian;
    private String Status;

    private LocalDate Tanggal;
    private LocalDateTime WaktuKehadiran;

    public User(String nama, String alamat, String noHp, String layanan, LocalDate tanggal) {
        this.Nama = nama;
        this.Alamat = alamat;
        this.NoHp = noHp;
        this.Layanan = layanan;
        this.Tanggal = tanggal;
        this.NomorAntrian = null;
        this.Status = "Menunggu Kehadiran";
        this.WaktuKehadiran = null;
    }

    public String getNama() {
        return Nama;
    }

    public void setNama(String nama) {
        Nama = nama;
    }

    public String getAlamat() {
        return Alamat;
    }

    public void setAlamat(String alamat) {
        Alamat = alamat;
    }

    public String getNoHp() {
        return NoHp;
    }

    public void setNoHp(String noHp) {
        NoHp = noHp;
    }

    public String getLayanan() {
        return Layanan;
    }

    public void setLayanan(String layanan) {
        Layanan = layanan;
    }

    public LocalDate getTanggal() {
        return Tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        Tanggal = tanggal;
    }

    public String getNomorAntrian() {
        return NomorAntrian;
    }

    public void setNomorAntrian(String nomorAntrian) {
        NomorAntrian = nomorAntrian;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public LocalDateTime getWaktuKehadiran() {
        return WaktuKehadiran;
    }

    public void setWaktuKehadiran(LocalDateTime waktuKehadiran) {
        WaktuKehadiran = waktuKehadiran;
    }
}
