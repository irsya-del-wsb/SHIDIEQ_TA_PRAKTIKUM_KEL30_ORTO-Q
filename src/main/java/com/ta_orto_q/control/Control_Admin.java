package com.ta_orto_q.control;

import com.ta_orto_q.data.Antrian_Data;
import com.ta_orto_q.model.User;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Control_Admin {
    @FXML
    private TextField txtNama, txtAlamat, txtNoHp, txtNoAntri, txtLayanan, txtCari, txtStatus;
    @FXML
    private Label lblTotal, lblHadir, lblTidakHadir;
    @FXML
    private Button btnCari, btnBatal, btnKonfirmasi, btnLogout;
    @FXML
    private DatePicker dtpTanggal;
    @FXML
    private TableView<User> tblUser;
    @FXML
    private TableColumn<User, String> colNama, colNoHp, colAlamat, colLayanan, colStatus, colNoAntrian;
    @FXML
    private TableColumn<User, LocalDate> colTanggal;
    private User pasienDipilih;

    @FXML
    void initialize(){

        dtpTanggal.setValue(LocalDate.now());

        txtNama.setEditable(false);
        txtNoHp.setEditable(false);
        txtAlamat.setEditable(false);
        txtLayanan.setEditable(false);
        txtStatus.setEditable(false);
        txtNoAntri.setEditable(false);

        tampilTabel();
        refreshTable();
    }

    private void tampilkanAlert(
            Alert.AlertType tipe,
            String judul,
            String pesan){

        Alert alert = new Alert(tipe);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    private void tampilTabel(){

        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        colNoHp.setCellValueFactory(new PropertyValueFactory<>("noHp"));

        colAlamat.setCellValueFactory(new PropertyValueFactory<>("alamat"));

        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        colLayanan.setCellValueFactory(new PropertyValueFactory<>("layanan"));

        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        colNoAntrian.setCellValueFactory(new PropertyValueFactory<>("nomorAntrian"));
    }

    private void refreshTable(){
        LocalDate tanggal = dtpTanggal.getValue();
        if(tanggal == null){
            tblUser.getItems().clear();
            hitungPasien();
            return;
        }
        tblUser.setItems(
                FXCollections.observableArrayList(
                        Antrian_Data.getDaftarBooking(tanggal)
                )
        );
        tblUser.refresh();
        hitungPasien();
    }

    @FXML
    void filterTanggal(){
        Reset();
    }
    @FXML
    void Reset(){
        txtStatus.setText(null);
        txtAlamat.setText(null);
        txtCari.setText(null);
        txtLayanan.setText(null);
        txtNama.setText(null);
        txtNoAntri.setText(null);
        txtNoHp.setText(null);

        tblUser.getSelectionModel().clearSelection();
        pasienDipilih = null;
        refreshTable();
    }

    @FXML
    void pilihData() {
        pasienDipilih = tblUser.getSelectionModel().getSelectedItem();

        if (pasienDipilih != null) {
            txtNama.setText(pasienDipilih.getNama());
            txtNoHp.setText(pasienDipilih.getNoHp());
            txtAlamat.setText(pasienDipilih.getAlamat());
            txtLayanan.setText(pasienDipilih.getLayanan());
            txtStatus.setText(pasienDipilih.getStatus());
            txtNoAntri.setText(pasienDipilih.getNomorAntrian());
        }
    }
        @FXML
        void Konfirmasi(){
            pasienDipilih = tblUser.getSelectionModel().getSelectedItem();
            if(pasienDipilih == null){
                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Konfirmasi Gagal",
                        "Pilih data pasien terlebih dahulu!"
                );

                return;
            }

            String hasil = Antrian_Data.konfirmasiKehadiran(pasienDipilih);
            if(hasil.equals("DATA_TIDAK_DITEMUKAN")){

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Konfirmasi Gagal",
                        "Data pasien tidak ditemukan!"
                );

            } else if(hasil.equals("TANGGAL_TIDAK_VALID")){

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Konfirmasi Gagal",
                        "Konfirmasi hanya dapat dilakukan pada hari H!"
                );

            } else if(hasil.equals("SUDAH_DIKONFIRMASI")){

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Konfirmasi Gagal",
                        "Pasien sudah dikonfirmasi sebelumnya!"
                );

            } else if(hasil.equals("LAYANAN_TIDAK_VALID")){

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Konfirmasi Gagal",
                        "Jenis layanan tidak valid!"
                );

            } else {

                txtNoAntri.setText(hasil);
                txtStatus.setText(pasienDipilih.getStatus());
                refreshTable();

                tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Konfirmasi Berhasil",
                        "Kehadiran pasien berhasil dikonfirmasi!\n"
                                + "Nomor antrean : " + hasil
                );
            }
            Reset();
        }

    private void hitungPasien(){

        LocalDate tanggal = dtpTanggal.getValue();

        int total = 0;
        int hadir = 0;
        int tidakHadir = 0;

        if(tanggal != null){

            for(User pasien :
                    Antrian_Data.getDaftarBooking(tanggal)){

                total++;

                if(pasien.getWaktuKehadiran() != null){

                    hadir++;

                } else {

                    tidakHadir++;
                }
            }
        }

        lblTotal.setText(String.valueOf(total));
        lblHadir.setText(String.valueOf(hadir));
        lblTidakHadir.setText(String.valueOf(tidakHadir));
    }

    @FXML
    void Cari(){

        LocalDate tanggal = dtpTanggal.getValue();

        if(tanggal == null){

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Pencarian Gagal",
                    "Pilih tanggal terlebih dahulu!"
            );

            return;
        }

        String namaCari = txtCari.getText().trim().toLowerCase();

        List<User> hasilCari = new ArrayList<>();

        for(User pasien : Antrian_Data.getDaftarBooking(tanggal)){

            if(pasien.getNama().toLowerCase().contains(namaCari)){

                hasilCari.add(pasien);
            }
        }

        txtNama.setText(null);
        txtNoHp.setText(null);
        txtAlamat.setText(null);
        txtLayanan.setText(null);
        txtStatus.setText(null);
        txtNoAntri.setText(null);

        tblUser.getSelectionModel().clearSelection();

        pasienDipilih = null;

        tblUser.setItems(
                FXCollections.observableArrayList(hasilCari)
        );

        tblUser.refresh();

        if(hasilCari.isEmpty()){

            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Hasil Pencarian",
                    "Data pasien tidak ditemukan!"
            );
        }
    }

    @FXML
    private void logout(){
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ta_orto_q/login.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) btnLogout.getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle("Ortho-Q - Dashboard User");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    }
