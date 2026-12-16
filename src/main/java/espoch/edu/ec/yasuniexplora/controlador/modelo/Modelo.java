package espoch.edu.ec.yasuniexplora.controlador.modelo;

import espoch.edu.ec.yasuniexplora.controlador.interfaz.PrimeraController;
import java.time.LocalDate;
import java.util.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;

public class Modelo {

    // TODO: ajustar los campos a las clases de modelo.objeto
    private static final Map<String, List<String>> CAMPOS = Map.of(
            "Tours", List.of("Código", "Modalidad", "Sendero", "Fecha (AAAA-MM-DD)", "Cupo"),
            "Senderos", List.of("Código", "Nombre", "Longitud (km)", "Dificultad"),
            "Guías", List.of("Código", "Nombre", "Idiomas", "Teléfono"),
            "Dispositivos", List.of("Código", "Tipo", "Estado"),
            "Asignaciones", List.of("Código", "Tour", "Guía", "Dispositivo"));

    // Campos que eligen un código registrado en otra sección
    private static final Map<String, String> ORIGEN = Map.of(
            "Sendero", "Senderos", "Tour", "Tours",
            "Guía", "Guías", "Dispositivo", "Dispositivos");

    // TODO: reemplazar por modelo.data / modelo.acceso (hoy se guarda en memoria)
    private final Map<String, Map<String, List<String>>> datos = new HashMap<>();

    private PrimeraController vista;
    private String seccion;

    public void controlarOperaciones(PrimeraController primeraController) {
        try {
            vista = primeraController;

            // Menú lateral
            vista.getMenu().selectedToggleProperty().addListener((o, antes, actual) -> {
                if (actual == null) {
                    antes.setSelected(true);
                } else {
                    mostrar(((ToggleButton) actual).getText());
                }
            });
            // Selección en la tabla y búsqueda
            vista.getTabla().getSelectionModel().selectedItemProperty()
                    .addListener((o, antes, fila) -> cargar(fila));
            vista.getBuscar().textProperty().addListener((o, antes, texto) -> refrescar());
            // Botones
            vista.getBtnNuevo().setOnAction(e -> limpiar());
            vista.getBtnGuardar().setOnAction(e -> guardar());
            vista.getBtnEliminar().setOnAction(e -> eliminar());

            mostrar("Tours");
        } catch (Exception e) {
            vista.getEstado().setText("No se pudo iniciar: " + e.getMessage());
        }
    }

    private Map<String, List<String>> registros(String nombre) {
        return datos.computeIfAbsent(nombre, k -> new LinkedHashMap<>());
    }

    private void mostrar(String nombre) {
        seccion = nombre;
        vista.getTitulo().setText(nombre);
        vista.getEstado().setText("");
        vista.getTabla().getColumns().clear();
        List<String> campos = CAMPOS.get(nombre);

        for (int i = 0; i < 5; i++) {
            boolean usado = i < campos.size();
            Label etiqueta = vista.getEtiquetas().get(i);
            ComboBox<String> caja = vista.getCampos().get(i);
            etiqueta.setVisible(usado);
            etiqueta.setManaged(usado);
            caja.setVisible(usado);
            caja.setManaged(usado);
            if (!usado) {
                continue;
            }
            String campo = campos.get(i);
            etiqueta.setText(campo);

            List<String> opciones;
            if (campo.equals("Modalidad")) {
                opciones = List.of("Regular", "Interpretativo");
            } else if (campo.equals("Dificultad")) {
                opciones = List.of("Baja", "Media", "Alta");
            } else if (campo.equals("Estado")) {
                opciones = List.of("Disponible", "En uso", "Mantenimiento");
            } else if (ORIGEN.containsKey(campo)) {
                opciones = List.copyOf(registros(ORIGEN.get(campo)).keySet());
            } else {
                opciones = List.of();
            }

            int columna = i;
            TableColumn<List<String>, String> col = new TableColumn<>(campo);
            col.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().get(columna)));
            col.setPrefWidth(130);
            vista.getTabla().getColumns().add(col);
        }
        vista.getBuscar().clear();
        refrescar();
        limpiar();
    }

     private void refrescar() {
        String texto = vista.getBuscar().getText().trim().toLowerCase();
        vista.getTabla().getItems().setAll(registros(seccion).values().stream()
                .filter(f -> String.join(" ", f).toLowerCase().contains(texto))
                .collect(java.util.stream.Collectors.toList()));
    }

    private void limpiar() {
        vista.getTabla().getSelectionModel().clearSelection();
        cargar(null);
    }

    private void cargar(List<String> fila) {
        for (int i = 0; i < 5; i++) {
            ComboBox<String> caja = vista.getCampos().get(i);
            String valor = fila != null && i < fila.size() ? fila.get(i) : null;
            caja.setValue(valor);
            if (caja.isEditable()) {
                caja.getEditor().setText(valor == null ? "" : valor);
            }
        }
        vista.getCampos().get(0).setDisable(fila != null); // el código no cambia
        vista.getBtnEliminar().setDisable(fila == null);
    }

    private void guardar() {
        List<String> campos = CAMPOS.get(seccion);
        List<String> fila = new ArrayList<>();
        for (int i = 0; i < campos.size(); i++) {
            ComboBox<String> caja = vista.getCampos().get(i);
            String v = caja.isEditable() ? caja.getEditor().getText() : caja.getValue();
            String campo = campos.get(i);
            if (v == null || v.isBlank()) {
                vista.getEstado().setText("Completa el campo " + campo + ".");
                return;
            }
            v = v.trim();
            if (!valido(campo, v)) {
                vista.getEstado().setText("Revisa el valor de " + campo + ".");
                return;
            }
            fila.add(v);
        }
        boolean nuevo = !vista.getCampos().get(0).isDisabled();
        if (nuevo && registros(seccion).containsKey(fila.get(0))) {
            vista.getEstado().setText("Ese código ya existe.");
            return;
        }
        registros(seccion).put(fila.get(0), fila);
        refrescar();
        limpiar();
        vista.getEstado().setText("Registro guardado.");
    }

    private boolean valido(String campo, String v) {
        if (campo.startsWith("Fecha")) {
            try {
                LocalDate.parse(v);
                return true;
            } catch (java.time.format.DateTimeParseException e) {
                return false;
            }
        }
        if (campo.equals("Cupo")) {
            return v.matches("[1-9]\\d{0,4}");
        }
        if (campo.startsWith("Longitud")) {
            return v.matches("\\d+(\\.\\d+)?") && Double.parseDouble(v) > 0;
        }
        return true;
    }

    private void eliminar() {
        List<String> fila = vista.getTabla().getSelectionModel().getSelectedItem();
        if (fila == null) {
            return;
        }
        for (var otra : CAMPOS.entrySet()) {
            for (int i = 0; i < otra.getValue().size(); i++) {
                int columna = i;
                if (seccion.equals(ORIGEN.get(otra.getValue().get(i))) && registros(otra.getKey())
                        .values().stream().anyMatch(f -> f.get(columna).equals(fila.get(0)))) {
                    vista.getEstado().setText("No se puede eliminar: se usa en " + otra.getKey() + ".");
                    return;
                }
            }
        }
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar " + fila.get(0) + "?");
        if (alerta.showAndWait().filter(ButtonType.OK::equals).isPresent()) {
            registros(seccion).remove(fila.get(0));
            refrescar();
            limpiar();
            vista.getEstado().setText("Registro eliminado.");
        }
    }
}
