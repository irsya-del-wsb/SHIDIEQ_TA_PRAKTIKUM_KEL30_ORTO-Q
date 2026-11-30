package com.ta_orto_q.control;

import com.ta_orto_q.data.Antrian_Data;
import com.ta_orto_q.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.stage.Stage;

import java.time.LocalDate;

public class Control_Daftar_User {
    @FXML
    private TextField txtNama, txtNoHp, txtAlamat;
    @FXML
    private DatePicker dtpTanggal;
    @FXML
    private Button btnEdit, btnHapus, btnLogout, btnBatal;
    @FXML
    private TableView<User> tblUser;
    @FXML
    private TableColumn<User, String> colNama;
    @FXML
    private TableColumn<User, String> colNoHp;
    @FXML
    private TableColumn<User, String> colAlamat;
    @FXML
    private TableColumn<User, LocalDate> colTanggal;
    @FXML
    private TableColumn<User, String> colLayanan;
    @FXML
    private TableColumn<User, String> colStatus;
    private User pasienDipilih;

    void kosongkanForm(){

        txtNama.clear();
        txtNoHp.clear();
        txtAlamat.clear();

        dtpTanggal.setValue(null);

        tblUser.getSelectionModel().clearSelection();

        pasienDipilih = null;
    }

    void refreshTable(){
        tblUser.setItems(
                FXCollections.observableArrayList(
                        Antrian_Data.getSemuaBooking()
                )
        );
        tblUser.refresh();
    }

    @FXML
    void pilihData(){

        pasienDipilih = tblUser.getSelectionModel().getSelectedItem();

        if(pasienDipilih != null){
            txtNama.setText(pasienDipilih.getNama());
            txtNoHp.setText(pasienDipilih.getNoHp());
            txtAlamat.setText(pasienDipilih.getAlamat());
            dtpTanggal.setValue(pasienDipilih.getTanggal());
        }
    }

    @FXML
    void Edit(){

        if(pasienDipilih == null){

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Edit Gagal",
                    "Pilih data pasien terlebih dahulu!"
            );

            return;
        }

        String nama = txtNama.getText().trim();
        String noHp = txtNoHp.getText().trim();
        String alamat = txtAlamat.getText().trim();

        LocalDate tanggal = dtpTanggal.getValue();

        if(nama.isEmpty() || noHp.isEmpty() || alamat.isEmpty() || tanggal == null){
            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Edit Gagal",
                    "Data tidak boleh kosong!"
            );
            return;
        }

        String hasil = Antrian_Data.editBooking(
                pasienDipilih,
                nama,
                alamat,
                noHp,
                tanggal
        );

        if(hasil.equals("BERHASIL")){

            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Edit Berhasil",
                    "Data booking berhasil diperbarui!"
            );

            refreshTable();
            kosongkanForm();

        } else if(hasil.equals("DATA_DUPLIKAT")){

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Edit Gagal",
                    "Nama atau nomor HP sudah digunakan!"
            );

        } else if(hasil.equals("KUOTA_PENUH")){

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Edit Gagal",
                    "Kuota pada tanggal tersebut sudah penuh!"
            );

        } else if(hasil.equals("TANGGAL_TIDAK_VALID")){

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Edit Gagal",
                    "Tanggal booking tidak valid!"
            );

        } else if(hasil.equals("STATUS_TIDAK_VALID")){

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Edit Gagal",
                    "Booking yang sudah dikonfirmasi tidak dapat diedit!"
            );

        } else {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Edit Gagal",
                    "Data booking tidak ditemukan!"
            );
        }
        refreshTable();
    }

    @FXML
    void Hapus(){

        if(pasienDipilih == null){

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Hapus Gagal",
                    "Pilih data pasien terlebih dahulu!"
            );

            return;
        }

        Alert konfirmasi = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        konfirmasi.setTitle("Konfirmasi Penghapusan");

        konfirmasi.setHeaderText(null);

        konfirmasi.setContentText(
                "Apakah anda yakin ingin menghapus booking "
                        + pasienDipilih.getNama() + "?"
        );

        ButtonType pilihan = konfirmasi
                .showAndWait()
                .orElse(ButtonType.CANCEL);

        if(pilihan == ButtonType.OK){

            boolean berhasil = Antrian_Data
                    .hapusBooking(pasienDipilih);

            if(berhasil){

                tampilkanAlert(
                        Alert.AlertType.INFORMATION,
                        "Hapus Berhasil",
                        "Data booking berhasil dihapus!"
                );

                refreshTable();
                kosongkanForm();

            } else {

                tampilkanAlert(
                        Alert.AlertType.WARNING,
                        "Hapus Gagal",
                        "Data tidak ditemukan atau sudah dikonfirmasi!"
                );
            }
        }
    }

    @FXML
    void initialize(){

        colNama.setCellValueFactory(
                new PropertyValueFactory<>("nama"));

        colNoHp.setCellValueFactory(
                new PropertyValueFactory<>("noHp"));

        colAlamat.setCellValueFactory(
                new PropertyValueFactory<>("alamat"));

        colTanggal.setCellValueFactory(
                new PropertyValueFactory<>("tanggal"));

        colLayanan.setCellValueFactory(
                new PropertyValueFactory<>("layanan"));

        colStatus.setCellValueFactory(
                new PropertyValueFactory<>("status"));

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
    @FXML
    private void Logout(){
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/ta_orto_q/user_dashboard.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) btnLogout.getScene().getWindow();

            stage.setScene(scene);
            stage.setTitle("Ortho-Q - Dashboard User");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void Batal(){
        txtNama.setText(null);
        txtAlamat.setText(null);
        txtNoHp.setText(null);
        dtpTanggal.setValue(null);
        tblUser.getSelectionModel().clearSelection();
    }
}