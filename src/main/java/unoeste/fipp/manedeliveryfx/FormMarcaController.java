package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.net.URL;
import java.util.ResourceBundle;

public class FormMarcaController implements Initializable {
    public TextField tfNome;

    public TextField tfId;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfId.setText("0");
        tfId.setEditable(false);
        Platform.runLater(()->{
            tfNome.requestFocus();
        });

    }

    public void btConfirmar(ActionEvent actionEvent) {
        tfNome.getScene().getWindow().hide();
    }

    public void btCancelar(ActionEvent actionEvent) {
        tfId.getScene().getWindow().hide();
    }
}
