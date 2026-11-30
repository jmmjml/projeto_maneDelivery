package unoeste.fipp.manedeliveryfx;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import unoeste.fipp.manedeliveryfx.db.dals.PedidoDal;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TabelaPedidoController implements Initializable {
    public static Pedido pedidoUsado;
    public TableView tableView;
    public TableColumn coId;
    public TableColumn coNome;
    public TableColumn <Pedido, Integer>coQuantidade;
    public TableColumn coValTot;
    public TableColumn coData;
    public TableColumn coStatus;
    public TextField tfPesquisar;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        coId.setCellValueFactory(new PropertyValueFactory<>("id"));
        coNome.setCellValueFactory(new PropertyValueFactory<>("clienteNome"));
        coQuantidade.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getItens().stream().mapToInt(Pedido.Item::quantidade).sum()).asObject());
        coValTot.setCellValueFactory(new PropertyValueFactory<>("total"));
        coData.setCellValueFactory(new PropertyValueFactory<>("data"));
        coStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        carregarTabela("");
    }

    private void carregarTabela(String filtro) {
        PedidoDal pedidoDal = new PedidoDal();
        List<Pedido> pedidoList = pedidoDal.get(filtro);
        tableView.setItems(FXCollections.observableArrayList(pedidoList));
    }

    public void onPesquisar(ActionEvent actionEvent) {
        carregarTabela("UPPER(ped_clinome) LIKE '%"+tfPesquisar.getText().toUpperCase()+"%'");
    }

    public void onNovo(ActionEvent actionEvent) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-pedido-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Novo Pedido");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void OnAlterar(ActionEvent actionEvent) throws Exception {
        pedidoUsado = (Pedido) tableView.getSelectionModel().getSelectedItem();
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-status-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Alterar Status do Pedido");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        carregarTabela("");
    }

    public void OnApagar(ActionEvent actionEvent) {
        Pedido pedido = (Pedido) tableView.getSelectionModel().getSelectedItem();
        if(pedido!=null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Deseja apagar o pedido de "+pedido.getClienteNome()+"?");
            if (alert.showAndWait().get() == ButtonType.OK){
                PedidoDal pedidoDal= new PedidoDal();
                if(pedidoDal.apagar(pedido)){
                    carregarTabela("");
                    tfPesquisar.setText("");
                }else{
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao apagar o pedido\n");
                    alert.showAndWait();
                }
            }
        }
    }

    public void OnVerItens(ActionEvent actionEvent) throws Exception {
        pedidoUsado = (Pedido) tableView.getSelectionModel().getSelectedItem();
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("tabela-pedido-individual-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Visualizar Itens do Pedido");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }
}
