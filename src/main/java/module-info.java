module espoch.edu.ec.yasuniexplora {
    requires javafx.controls;
    requires javafx.fxml;

    opens espoch.edu.ec.yasuniexplora to javafx.fxml;
    opens espoch.edu.ec.yasuniexplora.controlador.interfaz to javafx.fxml;

    exports espoch.edu.ec.yasuniexplora;
}
