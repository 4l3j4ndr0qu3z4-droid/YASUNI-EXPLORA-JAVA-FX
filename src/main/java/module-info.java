module espoch.edu.ec.yasuniexplora {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens espoch.edu.ec.yasuniexplora.controlador.interfaz to javafx.fxml;
    exports espoch.edu.ec.yasuniexplora.controlador.interfaz;
    exports espoch.edu.ec.yasuniexplora;
}
