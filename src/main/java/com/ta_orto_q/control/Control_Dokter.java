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
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Control_Dokter {
    @FXML
    private Label lblTanggal, lblKontrol, lblPasang, lblAntrian, lblNamaPasien;
    @FXML
    private TextField txtAlamat, txtLayanan, txtStatus;
    @FXML
    private Button btnPangPasang, btnPangKontrol, btnSelesai, btnLogout;
    @FXML
    private TableView<User> tblKontrol, tblPasang;
    @FXML
    private TableColumn<User, String> colNoKontrol, colNamaKontrol, colStatusKontrol;
    @FXML
    private TableColumn<User, String> colNoPasang, colNamaPasang, colStatusPasang;

    @FXML
    void initialize(){

        tampilTanggal();

        txtAlamat.setEditable(false);
        txtLayanan.setEditable(false);
        txtStatus.setEditable(false);

        tampilTabel();

        tampilPasien();

        refreshTable();
    }

    private void tampilTanggal(){

        DateTimeFormatter format =
                DateTimeFormatter.ofPattern(
                        "EEEE, dd MMMM yyyy",
                        Locale.forLanguageTag("id-ID")
                );

        lblTanggal.setText(LocalDate.now().format(format));
    }
    private void tampilTabel(){
        colNamaKontrol.setCellValueFactory(
                new PropertyValueFactory<>("nama"));

        colStatusKontrol.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        colNoKontrol.setCellValueFactory(
                new PropertyValueFactory<>("nomorAntrian"));


        colNamaPasang.setCellValueFactory(
                new PropertyValueFactory<>("nama"));

        colStatusPasang.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        colNoPasang.setCellValueFactory(
                new PropertyValueFactory<>("nomorAntrian"));

        colNamaKontrol.setSortable(false);
        colStatusKontrol.setSortable(false);
        colNoKontrol.setSortable(false);

        colNamaPasang.setSortable(false);
        colStatusPasang.setSortable(false);
        colNoPasang.setSortable(false);
    }

    private void tampilPasien(){

        User pasien = Antrian_Data.getPasienAktif();

        if(pasien != null){

            lblAntrian.setText(pasien.getNomorAntrian());

            lblNamaPasien.setText(pasien.getNama());

            txtAlamat.setText(pasien.getAlamat());

            txtLayanan.setText(pasien.getLayanan());

            txtStatus.setText(pasien.getStatus());

        } else {

            lblAntrian.setText("---");

            lblNamaPasien.setText("Belum ada pasien");

            txtAlamat.clear();

            txtLayanan.clear();

            txtStatus.clear();
        }
    }

    private void refreshTable(){
        LocalDate tanggal = LocalDate.now();

        tblKontrol.setItems(
                FXCollections.observableArrayList(
                        Antrian_Data.getAntrianKontrol(tanggal)
                )
        );

        tblPasang.setItems(
                FXCollections.observableArrayList(
                        Antrian_Data.getAntrianPasang(tanggal)
                )
        );

        tblKontrol.refresh();
        tblPasang.refresh();

        hitungAntrian();
        aturButton();
    }

    private void hitungAntrian(){

        LocalDate tanggal = LocalDate.now();

        int kontrol = Antrian_Data.getAntrianKontrol(tanggal).size();

        int pasang = Antrian_Data.getAntrianPasang(tanggal).size();

        lblKontrol.setText(String.valueOf(kontrol));

        lblPasang.setText(String.valueOf(pasang));
    }

    @FXML
    void panggilKontrol(){

        User pasien = Antrian_Data.panggilKontrol();

        if(pasien != null){

            tampilPasien();

            refreshTable();

        } else {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Panggilan Gagal",
                    "Tidak ada pasien Kontrol yang dapat dipanggil!"
            );
        }
    }

    @FXML
    void panggilPasang(){

        User pasien = Antrian_Data.panggilPasang();

        if(pasien != null){

            tampilPasien();

            refreshTable();

        } else {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Panggilan Gagal",
                    "Pastikan antrean Kontrol sudah kosong "
                            + "dan tidak ada pasien yang sedang dilayani!"
            );
        }
    }

    @FXML
    void selesai(){

        boolean berhasil = Antrian_Data.selesaiPelayanan();

        if(berhasil){

            tampilPasien();

            refreshTable();

            tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Pelayanan Selesai",
                    "Pelayanan pasien berhasil diselesaikan!"
            );

        } else {

            tampilkanAlert(
                    Alert.AlertType.WARNING,
                    "Gagal",
                    "Tidak ada pasien yang dapat diselesaikan!"
            );
        }
    }

    private void aturButton(){

        LocalDate tanggal = LocalDate.now();

        boolean sedangDilayani =
                Antrian_Data.getPasienAktif() != null;

        boolean kontrolKosong =
                Antrian_Data.getAntrianKontrol(tanggal).isEmpty();

        boolean pasangKosong =
                Antrian_Data.getAntrianPasang(tanggal).isEmpty();


        btnPangKontrol.setDisable(
                sedangDilayani || kontrolKosong
        );

        btnPangPasang.setDisable(
                sedangDilayani || !kontrolKosong || pasangKosong
        );

        btnSelesai.setDisable(
                !sedangDilayani
        );
    }

    @FXML
    private void logout(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ta_orto_q/login.fxml"));

            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) btnLogout.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Ortho-Q - Dashboard User");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void tampilkanAlert(Alert.AlertType tipe, String judul, String pesan){

        Alert alert = new Alert(tipe);
            alert.setTitle(judul);
            alert.setHeaderText(null);
            alert.setContentText(pesan);
            alert.showAndWait();
    }

}
