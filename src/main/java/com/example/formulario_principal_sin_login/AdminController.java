package com.example.formulario_principal_sin_login;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class AdminController {

    @FXML private Label lblBienvenida;

    @FXML
    private void handleSalir() {
        Platform.exit();
    }
}