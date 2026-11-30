package com.ta_orto_q.control;

import com.ta_orto_q.model.Login;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class Control_Login {

    @FXML
    private TextField txtUsn;

    @FXML
    private PasswordField txtPwd;

    @FXML
    private Button btnLog;

    @FXML
    private void login() {
        try {
            String username = txtUsn.getText();
            String password = txtPwd.getText();

            Login user = new Login("User", "user123", "user");
            Login admin = new Login("Admin", "admin123", "admin");

            Login dokter = new Login("Dokter", "dokter123", "dokter");

            Login akunLogin = null;


            if (username.equals(user.getUsername()) && password.equals(user.getPassword())) {
                akunLogin = user;
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/ta_orto_q/user_dashboard.fxml")
                );

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) btnLog.getScene().getWindow();

                stage.setScene(scene);
                stage.setTitle("Ortho-Q - Dashboard User");


            } else if (username.equals(admin.getUsername()) && password.equals(admin.getPassword())) {
                akunLogin = admin;
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/ta_orto_q/admin_dashboard.fxml")
                );

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) btnLog.getScene().getWindow();

                stage.setScene(scene);
                stage.setTitle("Ortho-Q - Dashboard Admin");

            } else if (username.equals(dokter.getUsername()) && password.equals(dokter.getPassword())) {

                akunLogin = dokter;
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/ta_orto_q/dokter_dashboard.fxml")
                );

                Scene scene = new Scene(loader.load());

                Stage stage = (Stage) btnLog.getScene().getWindow();

                stage.setScene(scene);
                stage.setTitle("Ortho-Q - Dashboard Dokter");

            }

            if (akunLogin != null) {
                tampilkanPesan("Login Berhasil", "Selamat datang sebagai " + akunLogin.getLevel());

            } else {
                tampilkanPesan("Login Gagal", "Username atau password salah!");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    private void tampilkanPesan(String judul, String pesan) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
