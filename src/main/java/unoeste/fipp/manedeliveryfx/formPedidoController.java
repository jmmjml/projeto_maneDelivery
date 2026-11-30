package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import org.json.JSONObject;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.dals.TipoPagamentoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;
import unoeste.fipp.manedeliveryfx.db.entidades.TipoPagamento;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.time.LocalDate;
import java.util.Locale;
import java.util.ResourceBundle;

public class FormPedidoController implements Initializable {
    public TextField tfID;
    public TextField tfNome;
    public DatePicker dpData;
    public TextField tfFone;
    public TextField tfCEP;
    public TextField tfNumero;
    public TextField tfLocal;
    public ComboBox <TipoPagamento>cbTPagto;
    public Label lbValorPedido;
    public ComboBox <Produto> cbProduto;
    public Spinner<Integer> spQuant;
    public TableView <Pedido.Item>tableView;
    public TableColumn <Pedido.Item,String>coProduto;
    public TableColumn <Pedido.Item,String>coQuant;
    public TableColumn <Pedido.Item,String>coPreco;
    public TableColumn <Pedido.Item,String>coTotal;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        coProduto.setCellValueFactory(cellData->new SimpleStringProperty(cellData.getValue().produto().getNome()));
        coQuant.setCellValueFactory(cellData->new SimpleStringProperty(""+cellData.getValue().quantidade()));
        coPreco.setCellValueFactory(cellData->new SimpleStringProperty(String.format(Locale.US,"%.2f",cellData.getValue().produto().getPreco())));
        coPreco.setCellValueFactory(cellData->new SimpleStringProperty(""+(cellData.getValue().quantidade()*cellData.getValue().produto().getPreco())));
        tfID.setText("0");
        tfID.setEditable(false);
        dpData.setValue(LocalDate.now());
        spQuant.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,120, 1));
        spQuant.setEditable(true);
        Platform.runLater(()->{
            tfNome.requestFocus();
        });
        carregarComboBoxProduto();
        carregarComboBoxTipoPagamento();
    }

    private void carregarComboBoxTipoPagamento() {
        cbTPagto.setItems(FXCollections.observableArrayList(new TipoPagamentoDal().get("")));
    }

    private void carregarComboBoxProduto() {
        cbProduto.setItems(FXCollections.observableArrayList(new ProdutoDal().get("")));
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
