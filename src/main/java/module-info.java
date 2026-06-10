module com.example.formulario_principal_sin_login {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.formulario_principal_sin_login to javafx.fxml;
    exports com.example.formulario_principal_sin_login;
}