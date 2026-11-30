package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class FormCategoriaController implements Initializable {
    @FXML
    private TextField tfId;

    @FXML
    private TextField tfNome;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfId.setText("0");
        tfId.setEditable(false);
        Platform.runLater(()->{
            tfNome.requestFocus();
        });

    }

    @FXML
    void btCancelar(ActionEvent event) {
        // fecha a tela, pode usar qualquer componente para isso
        tfId.getScene().getWindow().hide();
    }

    @FXML
    void btConfirmar(ActionEvent event) {
        tfNome.getScene().getWindow().hide();
    }


}
