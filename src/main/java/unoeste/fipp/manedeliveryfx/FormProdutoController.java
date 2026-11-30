package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class FormProdutoController implements Initializable {
    public TextField tfPreco;
    public TextField tfVolume;
    public ComboBox cbCategoria;
    public ComboBox cbMarca;
    public Spinner spEstoque;
    @FXML
    private TextField tfId;

    @FXML
    private TextField tfNome;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfId.setText("0");
        tfId.setEditable(false);
        MaskFieldUtil.monetaryField(tfPreco);
        spEstoque.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0,250,1));
        spEstoque.setEditable(true);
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
