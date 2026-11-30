package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class FormPedidoController implements Initializable {
    public TextField tfID;
    public TextField tfNome;
    public DatePicker dpData;
    public TextField tfFone;
    public TextField tfCEP;
    public TextField tfNumero;
    public TextField tfLocal;
    public ComboBox cbTPagto;
    public Label lbValorPedido;
    public ComboBox cbProduto;
    public Spinner<Integer> spQuant;
    public TableView tableView;
    public TableColumn coProduto;
    public TableColumn coQuant;
    public TableColumn coPreco;
    public TableColumn coTotal;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfID.setText("0");
        tfID.setEditable(false);
        dpData.setValue(LocalDate.now());
        spQuant.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,120, 1));
        spQuant.setEditable(true);
        Platform.runLater(()->{
            tfNome.requestFocus();
        });
    }

    public void onInserir(ActionEvent actionEvent) {
    }

    public void onConfirmar(ActionEvent actionEvent) {

    }

    public void onCancelar(ActionEvent actionEvent) {
    }

    public void onImprimir(ActionEvent actionEvent) {
    }

    public void onApagar(ActionEvent actionEvent) {
    }

    public void onBuscarCep(KeyEvent keyEvent) {
        String CEP = tfCEP.getText();
        if (CEP.length()==8) {
            String dadosJson = carregarCep(CEP);
            JSONObject json = new JSONObject(dadosJson);
            tfLocal.setText(json.getString("logradouro")+", "+json.getString("localidade")+"/"+json.getString("uf"));
        }
    }

    private String carregarCep(String cep) {
        StringBuffer dados = new StringBuffer();
        try {
            URL url = new URL("https://viacep.com.br/ws/"+ cep + "/json/");
            URLConnection con = url.openConnection();
            con.setDoInput(true);
            con.setDoOutput(true);
            con.setAllowUserInteraction(false);
            InputStream in = con.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            String s = "";
            while (null != (s = br.readLine()))
                dados.append(s);
            br.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
        return dados.toString();
    }
}
