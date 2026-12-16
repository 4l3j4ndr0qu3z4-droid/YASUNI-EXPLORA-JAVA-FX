package espoch.edu.ec.yasuniexplora.controlador.interfaz;

import espoch.edu.ec.yasuniexplora.controlador.modelo.Modelo;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class PrimeraController {

    @FXML
    private ToggleGroup menu;
    @FXML
    private Label titulo, estado, lbl1, lbl2, lbl3, lbl4, lbl5;
    @FXML
    private TextField buscar;
    @FXML
    private TableView<List<String>> tabla;
    @FXML
    private ComboBox<String> campo1, campo2, campo3, campo4, campo5;
    @FXML
    private Button btnNuevo, btnGuardar, btnEliminar;

    @FXML
    private void initialize() {
        new Modelo().controlarOperaciones(this);
    }

    public ToggleGroup getMenu() {
        return menu;
    }

    public Label getTitulo() {
        return titulo;
    }

    public Label getEstado() {
        return estado;
    }

    public TextField getBuscar() {
        return buscar;
    }

    public TableView<List<String>> getTabla() {
        return tabla;
    }

    public List<Label> getEtiquetas() {
        return List.of(lbl1, lbl2, lbl3, lbl4, lbl5);
    }

    public List<ComboBox<String>> getCampos() {
        return List.of(campo1, campo2, campo3, campo4, campo5);
    }

    public Button getBtnNuevo() {
        return btnNuevo;
    }

    public Button getBtnGuardar() {
        return btnGuardar;
    }

    public Button getBtnEliminar() {
        return btnEliminar;
    }
}