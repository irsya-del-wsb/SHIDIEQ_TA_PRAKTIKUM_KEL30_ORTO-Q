
package com.ta_orto_q.control;

import com.ta_orto_q.model.User;
import com.ta_orto_q.data.Antrian_Data;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;

public class Control_User {

    @FXML
    private TextField txtNama, txtNoHp, txtAlamat;

    @FXML
    private DatePicker dtpTanggal;

    @FXML
    private ComboBox<String> cbxLayanan;

    @FXML
    private Button btnBooking, btnBatal, btnLihatDaftar;

    @FXML
    public void initialize() {
        cbxLayanan.getItems().setAll(
                "Kontrol",
                "Pasang"
        );
    }
    @FXML
    void Batal() {
        txtNama.setText(null);
        txtNoHp.setText(null);
        txtAlamat.setText(null);
        dtpTanggal.setValue(null);
        cbxLayanan.getSelectionModel().clearSelection();
    }
    @FXML
    void Booking() {
        String nama = txtNama.getText().trim();
        String noHp = txtNoHp.getText().trim();
        String alamat = txtAlamat.getText().trim();
        int batasMaxNoHp = 14;
        int batasMinNoHp = 10;

        LocalDate tanggal = dtpTanggal.getValue();
        String layanan = cbxLayanan.getValue();

        if (nama.isEmpty() || noHp.isEmpty() ||
                alamat.isEmpty() || tanggal == null ||
                layanan == null) {

            tampilkanAlert(Alert.AlertType.WARNING,
                    "Peringatan",
                    "Lengkapi seluruh data!"
            );
            return;
        }
        if (tanggal.isBefore(LocalDate.now())) {
            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Peringatan",
                    "Tanggal tidak boleh sebelum hari ini!"
            );
            return;
        }
        if(noHp != null && noHp.length() <= batasMinNoHp){
            tampilkanAlert(Alert.AlertType.WARNING,
                    "Peringatan",
                    "Nomor Hp Kurang!, Isi dengan benar!!"
            );
            return;
        }

        if (noHp != null && noHp.length() >= batasMaxNoHp ){
            tampilkanAlert(Alert.AlertType.WARNING,
                    "Peringatan",
                    "Nomor Hp melebihi batas!"
            );
            return;
        }

        User pasien = new User(nama, alamat, noHp, layanan, tanggal);

        if(Antrian_Data.cekDuplikat(pasien)){
            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Booking Gagal",
                    "Anda sudah melakukan booking pada tanggal tersebut!"
            );
            return;
        }

        boolean berhasil = Antrian_Data.booking(pasien);

        if (berhasil) {
            int sisa = Antrian_Data.getSisaSlot(tanggal);
            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Booking Berhasil",
                            "==== DATA PASIEN ==="+
                            "\nNama: " + nama +
                            "\nTanggal: " + tanggal +
                            "\nLayanan: " + layanan +
                            "\nAntrean belum diberikan." +
                            "\nSisa slot: " + sisa
            );
            Batal();
        } else {
            tampilkanAlert(Alert.AlertType.WARNING,
                    "Booking Gagal",
                    "Kuota pasien sudah penuh!"
            );
        }
    }
    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
    @FXML
    public void lihatDaftarUser() {
        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ta_orto_q/user_edit.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) btnLihatDaftar.getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle("Ortho-Q - Dashboard User");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void logout(){
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ta_orto_q/login.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) btnLihatDaftar.getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle("Ortho-Q - Dashboard User");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}