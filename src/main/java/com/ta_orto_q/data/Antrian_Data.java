
package com.ta_orto_q.data;

import com.ta_orto_q.model.User;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class Antrian_Data {
    private static final int maksPasien = 50;
    private static Map<LocalDate, List<User>> daftarBooking = new HashMap<>();
    private static Map<LocalDate, Queue<User>> antrianKontrol = new HashMap<>();
    private static Map<LocalDate, Queue<User>> antrianPasang = new HashMap<>();
    private static User pasienAktif = null;

    public static boolean booking(User pasien) {
        LocalDate tanggal = pasien.getTanggal();

        if (cekDuplikat(pasien)) {
            return false;
        }

        if (!daftarBooking.containsKey(tanggal)) {
            daftarBooking.put(tanggal, new ArrayList<>());
        }
        List<User> daftar = daftarBooking.get(tanggal);

        if (daftar.size() >= maksPasien) {
            return false;
        }
        daftar.add(pasien);

        return true;
    }

    public static User getPasienAktif(){

        return pasienAktif;
    }

    public static int getJumlahBooking(LocalDate tanggal) {
        if (!daftarBooking.containsKey(tanggal)) {
            return 0;
        }

        return daftarBooking.get(tanggal).size();
    }

    public static int getSisaSlot(LocalDate tanggal) {
        return maksPasien - getJumlahBooking(tanggal);
    }

    public static List<User> getDaftarBooking(LocalDate tanggal) {
        if (!daftarBooking.containsKey(tanggal)) {
            return new ArrayList<>();
        }
        return new ArrayList<>(daftarBooking.get(tanggal));
    }

    public static String konfirmasiKehadiran(User pasien){

        LocalDate tanggal = pasien.getTanggal();

        if(!daftarBooking.containsKey(tanggal) || !daftarBooking.get(tanggal).contains(pasien)){
            return "DATA_TIDAK_DITEMUKAN";
        }

        if(!tanggal.equals(LocalDate.now())){

            return "TANGGAL_TIDAK_VALID";
        }

        if(!pasien.getStatus().equals("Menunggu Kehadiran")){

            return "SUDAH_DIKONFIRMASI";
        }

        int nomor = 0;
        String kode;

        for(User data : daftarBooking.get(tanggal)){

            if(data.getLayanan().equals(pasien.getLayanan())
                    && data.getNomorAntrian() != null){

                nomor++;
            }
        }

        nomor++;

        if(pasien.getLayanan().equals("Kontrol")){

            kode = String.format("K%03d", nomor);

            if(!antrianKontrol.containsKey(tanggal)){

                antrianKontrol.put(tanggal, new LinkedList<>());
            }

            antrianKontrol.get(tanggal).offer(pasien);

        } else if(pasien.getLayanan().equals("Pasang")){

            kode = String.format("P%03d", nomor);

            if(!antrianPasang.containsKey(tanggal)){

                antrianPasang.put(tanggal, new LinkedList<>());
            }

            antrianPasang.get(tanggal).offer(pasien);

        } else {

            return "LAYANAN_TIDAK_VALID";
        }

        pasien.setNomorAntrian(kode);
        pasien.setStatus("Menunggu Panggilan");
        pasien.setWaktuKehadiran(LocalDateTime.now());

        return kode;
    }

    public static Queue<User> getAntrianKontrol(LocalDate tanggal) {

        if (!antrianKontrol.containsKey(tanggal)) {
            return new LinkedList<>();
        }

        return new LinkedList<>(antrianKontrol.get(tanggal));
    }

    public static Queue<User> getAntrianPasang(LocalDate tanggal) {

        if (!antrianPasang.containsKey(tanggal)) {
            return new LinkedList<>();
        }

        return new LinkedList<>(antrianPasang.get(tanggal));
    }

    public static List<User> getSemuaBooking(){

        List<User> semuaData = new ArrayList<>();

        for(List<User> daftar : daftarBooking.values()){

            semuaData.addAll(daftar);
        }

        return semuaData;
    }

    public static String editBooking(
            User pasien,
            String nama,
            String alamat,
            String noHp,
            LocalDate tanggalBaru){

        LocalDate tanggalLama = pasien.getTanggal();


        if(!daftarBooking.containsKey(tanggalLama)
                || !daftarBooking.get(tanggalLama).contains(pasien)){

            return "DATA_TIDAK_DITEMUKAN";
        }


        if(!pasien.getStatus().equals("Menunggu Kehadiran")){

            return "STATUS_TIDAK_VALID";
        }

        if(tanggalBaru == null
                || tanggalBaru.isBefore(LocalDate.now())){

            return "TANGGAL_TIDAK_VALID";
        }

        // Validasi duplikasi data
        for(List<User> daftar : daftarBooking.values()){

            for(User data : daftar){

                if(data != pasien
                        && !data.getStatus().equals("Selesai")){

                    if(data.getNama().equalsIgnoreCase(nama)
                            || data.getNoHp().equals(noHp)){

                        return "DATA_DUPLIKAT";
                    }
                }
            }
        }

        if(!tanggalLama.equals(tanggalBaru)){

            if(getJumlahBooking(tanggalBaru) >= maksPasien){

                return "KUOTA_PENUH";
            }

            daftarBooking.get(tanggalLama).remove(pasien);

            if(!daftarBooking.containsKey(tanggalBaru)){

                daftarBooking.put(tanggalBaru, new ArrayList<>());
            }

            daftarBooking.get(tanggalBaru).add(pasien);
        }

        pasien.setNama(nama);
        pasien.setAlamat(alamat);
        pasien.setNoHp(noHp);
        pasien.setTanggal(tanggalBaru);

        return "BERHASIL";
    }

    public static boolean hapusBooking(User pasien){

        LocalDate tanggal = pasien.getTanggal();

        if(!pasien.getStatus().equals("Menunggu Kehadiran")){

            return false;
        }

        if(!daftarBooking.containsKey(tanggal)){

            return false;
        }

        return daftarBooking.get(tanggal).remove(pasien);
    }

    public static boolean cekDuplikat(User pasien) {
        for (List<User> daftar : daftarBooking.values()) {
            for (User data : daftar) {
                if (data.getNama().equalsIgnoreCase(pasien.getNama()) || data.getNoHp().equals(pasien.getNoHp()))
                {
                    if (!data.getStatus().equals("Selesai")) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static User panggilKontrol(){

        LocalDate tanggal = LocalDate.now();

        if(pasienAktif != null){

            return null;
        }

        if(!antrianKontrol.containsKey(tanggal)){

            return null;
        }

        if(antrianKontrol.get(tanggal).isEmpty()){

            return null;
        }

        pasienAktif = antrianKontrol.get(tanggal).peek();

        pasienAktif.setStatus("Sedang Dilayani");

        return pasienAktif;
    }

    public static User panggilPasang(){

        LocalDate tanggal = LocalDate.now();

        if(pasienAktif != null){

            return null;
        }

        if(antrianKontrol.containsKey(tanggal)
                && !antrianKontrol.get(tanggal).isEmpty()){

            return null;
        }

        if(!antrianPasang.containsKey(tanggal)){

            return null;
        }

        if(antrianPasang.get(tanggal).isEmpty()){

            return null;
        }

        pasienAktif = antrianPasang.get(tanggal).peek();

        pasienAktif.setStatus("Sedang Dilayani");

        return pasienAktif;
    }

    public static boolean selesaiPelayanan(){

        if(pasienAktif == null){

            return false;
        }

        LocalDate tanggal = pasienAktif.getTanggal();

        Queue<User> antrian;

        if(pasienAktif.getLayanan().equals("Kontrol")){

            antrian = antrianKontrol.get(tanggal);

        } else if(pasienAktif.getLayanan().equals("Pasang")){

            antrian = antrianPasang.get(tanggal);

        } else {

            return false;
        }

        if(antrian == null || antrian.peek() != pasienAktif){

            return false;
        }

        antrian.poll();

        pasienAktif.setStatus("Selesai");

        pasienAktif = null;

        return true;
    }
}