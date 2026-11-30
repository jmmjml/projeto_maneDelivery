package unoeste.fipp.manedeliveryfx;

import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class formPedidoController implements Initializable {
    public TextField tfID;
    public TextField tfNome;
    public DatePicker dpData;
    public TextField tfFone;
    public TextField tfCEP;
    public TextField tfNumero;
    public TextField tfLocal;
    public ComboBox cbTPagto;
    public Label lbValorPedido;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }
}
