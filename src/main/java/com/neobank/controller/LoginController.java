package com.neobank.controller;

import com.neobank.ApplicationContextProvider;
import com.neobank.model.Usuario;
import com.neobank.service.UsuarioService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.File;
import java.util.Optional;

public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;
    @FXML private TextField txtPasswordVisible;
    @FXML private javafx.scene.control.Button btnTogglePassword;
    @FXML private Label lblError;
    @FXML private javafx.scene.control.Button btnLogin;
    @FXML private Label btnTogglePasword;


    private UsuarioService usuarioService;

    @FXML
    public void initialize() {
        usuarioService = ApplicationContextProvider
                .getBean(UsuarioService.class);
       // System.out.println(
         //       getClass().getClassLoader().getResource("images/fondologin.png")
       // );
btnLogin.setStyle(estiloNormal);
    }

    @FXML
    private void handleLogin() {
        limpiarErrores();

        String username = txtUsuario.getText().trim();

        String password = txtPassword.isVisible()
                ? txtPassword.getText().trim()
                : txtPasswordVisible.getText().trim();

        if (username.isEmpty()) {

            txtUsuario.getStyleClass().add("error-field");
            txtUsuario.requestFocus();

            mostrarError("⚠ INGRESE SU USUARIO");
            return;
        }

        if (password.isEmpty()) {

            txtPassword.getStyleClass().add("error-field");
            txtPasswordVisible.getStyleClass().add("error-field");

            txtPassword.requestFocus();

            mostrarError("⚠ INGRESE SU CONTRASEÑA");
            return;
        }

        Optional<Usuario> usuario = usuarioService
                .login(username, password);

        if (usuario.isPresent()) {

            irAlDashboard(usuario.get());

        } else {

            txtUsuario.getStyleClass().add("error-field");
            txtPassword.getStyleClass().add("error-field");
            txtPasswordVisible.getStyleClass().add("error-field");

            mostrarError("✖ USUARIO O CONTRASEÑA INCORRECTOS");
        }
    }

    private void irAlDashboard(Usuario usuario) {
        try {
            String fxml;

            if (usuario.getRol() == com.neobank.model.enums.RolUsuario.CLIENTE) {
                fxml = "/fxml/DashboardCliente.fxml";
            } else {
                fxml = "/fxml/Dashboard.fxml";
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            DashboardController controller = loader.getController();
            controller.setUsuario(usuario);

            Stage stage = (Stage) txtUsuario.getScene().getWindow();
            stage.setScene(new Scene(root, 1280, 720));
            stage.setResizable(true);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void mostrarError(String mensaje) {
        lblError.setStyle("-fx-text-fill: #ef5350;");
        lblError.setText(mensaje);
    }
    private void limpiarErrores() {
        txtUsuario.getStyleClass().remove("error-field");
        txtPassword.getStyleClass().remove("error-field");
        txtPasswordVisible.getStyleClass().remove("error-field");
    }
    @FXML
    private void onMouseEntered() {
        btnLogin.setStyle(
                "-fx-background-color: #FFD966;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-background-radius: 12;" +
                        "-fx-cursor: hand;"
        );
    }

    @FXML
    private void onMouseExited() {
        btnLogin.setStyle(
                "-fx-background-color: #D4AF37;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 14px;" +
                        "-fx-background-radius: 12;" +
                        "-fx-cursor: hand;"
        );
    }
    private final String estiloNormal =
            "-fx-background-color: #B8942E;" +
                    "-fx-text-fill: black;" +
                    "-fx-font-weight: bold;" +
                    "-fx-font-size: 14px;" +
                    "-fx-background-radius: 12;" +
                    "-fx-cursor: hand;";

    @FXML
    private void togglePasswordVisibility() {

        if (txtPassword.isVisible()) {
            txtPasswordVisible.setText(txtPassword.getText());

            txtPassword.setVisible(false);
            txtPassword.setManaged(false);

            txtPasswordVisible.setVisible(true);
            txtPasswordVisible.setManaged(true);

            btnTogglePassword.setText("🙈");

        } else {
            txtPassword.setText(txtPasswordVisible.getText());

            txtPassword.setVisible(true);
            txtPassword.setManaged(true);

            txtPasswordVisible.setVisible(false);
            txtPasswordVisible.setManaged(false);

            btnTogglePassword.setText("👁");
        }
    }
}

