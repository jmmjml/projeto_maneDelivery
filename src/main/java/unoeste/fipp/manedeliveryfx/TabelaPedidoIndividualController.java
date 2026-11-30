package unoeste.fipp.manedeliveryfx;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TabelaPedidoIndividualController implements Initializable {
    public TableView <Pedido.Item>tableView;
    public TableColumn <Pedido.Item, String>coNome;
    public TableColumn <Pedido.Item, Integer>coQuantidade;
    public TableColumn <Pedido.Item, Double>coValorUni;
    public TableColumn <Pedido.Item, Double>coValTot;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        //quando o atributo é um inteiro
        coQuantidade.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().quantidade()).asObject());
        //quando o atributo é um double
        coValorUni.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().produto().getPreco()).asObject());
        //quando o atributo é um cálculo que resulta um double
        coValTot.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().quantidade() * cellData.getValue().produto().getPreco()).asObject());
        // quando o atributo é uma String
        coNome.setCellValueFactory(cellData->new SimpleStringProperty(cellData.getValue().produto().getNome()));
        if(TabelaPedidoController.pedidoUsado!=null){
            Pedido pedido = TabelaPedidoController.pedidoUsado;
            List<Pedido.Item> lista = pedido.getItens();
            tableView.setItems(FXCollections.observableArrayList(lista));
            TabelaPedidoController.pedidoUsado = null;
        }

    }

    public void OnAlterar(ActionEvent actionEvent) {
    }

    public void OnApagar(ActionEvent actionEvent) {

    }
}
