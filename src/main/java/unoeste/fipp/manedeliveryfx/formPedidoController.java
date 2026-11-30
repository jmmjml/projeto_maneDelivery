package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import org.json.JSONObject;
import unoeste.fipp.manedeliveryfx.db.dals.PedidoDal;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.dals.StatusDal;
import unoeste.fipp.manedeliveryfx.db.dals.TipoPagamentoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;
import unoeste.fipp.manedeliveryfx.db.entidades.TipoPagamento;
import unoeste.fipp.manedeliveryfx.db.util.SingletonDB;
import unoeste.fipp.manedeliveryfx.relatorios.RelatorioPedidoForm;

import java.awt.*;
import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class FormPedidoController implements Initializable {
    //private List<Pedido.Item> listaItem;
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
    public TableColumn <Pedido.Item,Integer>coQuant;
    public TableColumn <Pedido.Item,Double>coPreco;
    public TableColumn <Pedido.Item,Double>coTotal;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        //quando o atributo é um objeto (não esqueça do toString para o objeto)
        coProduto.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().produto().toString()));
        //quando o atributo é um inteiro
        coQuant.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().quantidade()).asObject());
        //quando o atributo é um double
        coPreco.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().produto().getPreco()).asObject());
        //quando o atributo é um cálculo que resulta um double
        coTotal.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().quantidade() * cellData.getValue().produto().getPreco()).asObject());
        tfID.setText("0");
        tfID.setEditable(false);
        MaskFieldUtil.cepField(tfCEP);
        dpData.setValue(LocalDate.now());
        spQuant.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,120, 1));
        spQuant.setEditable(true);
        MaskFieldUtil.foneField(tfFone);
        MaskFieldUtil.numericField(tfNumero);
        Platform.runLater(()->{
            tfNome.requestFocus();
        });
        carregarComboBoxProduto();
        carregarComboBoxTipoPagamento();
        //listaItem = new ArrayList<>();
    }

    private void carregarComboBoxTipoPagamento() {
        cbTPagto.setItems(FXCollections.observableArrayList(new TipoPagamentoDal().get("")));
    }

    private void carregarComboBoxProduto() {
        cbProduto.setItems(FXCollections.observableArrayList(new ProdutoDal().get("")));
    }
    // forma que eu fiz
    /*public void onInserir(ActionEvent actionEvent) {
        if(cbProduto.getValue()!=null) {
            Pedido.Item item = new Pedido.Item(cbProduto.getValue(), spQuant.getValue(), cbProduto.getValue().getPreco());
            listaItem.add(item);
            carregaTabela();
            cbProduto.setValue(null);
            spQuant.getValueFactory().setValue(1);
       }*/
    public void onInserir(ActionEvent actionEvent) {
        spQuant.commitValue(); // pega o que foi digitado no spinner sem apertar Enter
        if(cbProduto.getValue()!=null) {
            Produto p = cbProduto.getValue();
            int achou=-1, quant =spQuant.getValue();
            double preco=0, valor =p.getPreco();
            List<Pedido.Item> lista = tableView.getItems();
            Pedido.Item aux;
            Pedido.Item item;
            for (int i = 0; i < lista.size()&& achou==-1; i++) {
                aux = lista.get(i);
                if (p.equals(aux.produto())) {
                    achou = i;
                    quant+=aux.quantidade();
                }
            }
            // limita ao estoque, sem interromper o fluxo
            if (quant > p.getEstoque()) {
                quant = p.getEstoque();
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setContentText("Estoque insuficiente de " + p.getNome()
                        + ". Quantidade ajustada para " + quant);
                alert.showAndWait();
            }
            item = new Pedido.Item(p, quant, valor);
            if(achou!=-1) {
                tableView.getItems().set(achou, item);
            }else{
                tableView.getItems().add(item);
            }
            //volta ao estado original
            cbProduto.getSelectionModel().clearSelection();
            spQuant.getValueFactory().setValue(1);
            //atualiza o valor do pedido
            for (int i=0;i<lista.size();i++) {
                aux = lista.get(i);
                preco += aux.quantidade()*aux.valor();
            }
            lbValorPedido.setText(""+preco);
        }
    }

    /*private void carregaTabela() {
        double total=0;
        tableView.setItems(FXCollections.observableArrayList(listaItem));
        for (Pedido.Item item : listaItem){
            total+=item.valor()*item.quantidade();
        }
        lbValorPedido.setText(String.format(Locale.US,"%.2f",total));
    }*/
    //eu fiz assim
    /*public void onConfirmar(ActionEvent actionEvent) {
        StatusDal statusdal = new StatusDal();
        Pedido pedido = new Pedido(Integer.parseInt(tfID.getText()), dpData.getValue(), tfNome.getText(),tfFone.getText(),Double.parseDouble(lbValorPedido.getText().replace(",",".")),tfLocal.getText(),tfNumero.getText(),cbTPagto.getValue(),statusdal.get(6));
        for (Pedido.Item item: listaItem){
            pedido.adicionarItem(item);
        }
        PedidoDal pedidoDal = new PedidoDal();
        if(pedidoDal.gravar(pedido))
            System.out.println(SingletonDB.getConexao().getMensagemErro());
        tfNome.getScene().getWindow().hide();
    }*/
    public void onConfirmar(ActionEvent actionEvent) {
        List<Pedido.Item> lista = tableView.getItems();

        String erros = "";
        if (tfNome.getText().trim().length() < 3)
            erros += "- Informe o nome do cliente (mínimo 3 letras)\n";
        if (MaskFieldUtil.onlyDigitsValue(tfFone).length() < 10)
            erros += "- Informe um telefone válido com DDD\n";
        if (dpData.getValue() == null)
            erros += "- Informe a data\n";
        if (tfLocal.getText().trim().isEmpty())
            erros += "- Informe um CEP válido para preencher o local\n";
        if (!tfNumero.getText().matches("\\d+"))
            erros += "- Número da residência deve conter apenas dígitos\n";
        if (cbTPagto.getValue() == null)
            erros += "- Escolha o tipo de pagamento\n";
        if (lista.isEmpty())
            erros += "- Adicione pelo menos um item ao pedido\n";

        if (!erros.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText(erros);
            alert.showAndWait();
        } else {
            double total = 0;
            for (Pedido.Item item : lista)
                total += item.quantidade() * item.valor();

            StatusDal statusdal = new StatusDal();
            Pedido pedido = new Pedido(Integer.parseInt(tfID.getText()), dpData.getValue(),
                    tfNome.getText().trim(), tfFone.getText(), total, tfLocal.getText(),
                    tfNumero.getText(), cbTPagto.getValue(), statusdal.get(6));
            for (Pedido.Item item : lista)
                pedido.adicionarItem(item);

            PedidoDal pedidoDal = new PedidoDal();
            if(!pedidoDal.gravar(pedido))
                System.out.println(SingletonDB.getConexao().getMensagemErro());
            tfNome.getScene().getWindow().hide();
        }
    }

    public void onCancelar(ActionEvent actionEvent) {
        tfNome.getScene().getWindow().hide();
    }

    public void onImprimir(ActionEvent actionEvent) {
        List<Pedido.Item> lista = tableView.getItems();
        try {
            if(RelatorioPedidoForm.gerar("lista_ItensPedido.pdf",lista)){
                Desktop.getDesktop().open(new File("lista_ItensPedido.pdf"));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }

    public void onApagar(ActionEvent actionEvent) {
        Pedido.Item item = tableView.getSelectionModel().getSelectedItem();
        if(item!=null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Deseja apagar o produto "+item.produto().getNome()+"?");
            if (alert.showAndWait().get() == ButtonType.OK){
                tableView.getItems().remove(item);
            }
        }
    }

    public void onBuscarCep(KeyEvent keyEvent) {
        String separados[] = tfCEP.getText().split("-");
        String CEP = separados[0]+separados[1];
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
