package unoeste.fipp.manedeliveryfx;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import unoeste.fipp.manedeliveryfx.db.dals.MarcaDal;
import unoeste.fipp.manedeliveryfx.db.dals.TipoPagamentoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.TipoPagamento;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TabelaTipoPagamentoController implements Initializable {
    public static TipoPagamento tpPagSelecionada;
    public TextField tfPesquisar;
    public TableView tableView;
    public TableColumn coNome;
    public TableColumn coId;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        coId.setCellValueFactory(new PropertyValueFactory<>("id"));
        coNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        carregarTabela("");
    }
    private void carregarTabela(String filtro) {
        TipoPagamentoDal tipoPagamentoDalDal = new TipoPagamentoDal();
        List<TipoPagamento> marcaList = tipoPagamentoDalDal.get(filtro);
        tableView.setItems(FXCollections.observableArrayList(marcaList));
    }

    public void onPesquisar(ActionEvent actionEvent) {
        carregarTabela("UPPER(tpg_nome) LIKE '%"+tfPesquisar.getText().toUpperCase()+"%'");
    }

    public void onNovo(ActionEvent actionEvent) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-tipo-pagamento-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Nova Tipo de Pagamento");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        carregarTabela("");
    }

    public void OnAlterar(ActionEvent actionEvent) throws Exception {
        tpPagSelecionada = (TipoPagamento) tableView.getSelectionModel().getSelectedItem();
        if(tpPagSelecionada!=null) {
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-tipo-pagamento-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Alterar Tipo de Pagamento");
            stage.setScene(scene);
            //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            carregarTabela("");
        }
    }

    public void OnApagar(ActionEvent actionEvent) {
        TipoPagamento tipoPagamento = (TipoPagamento) tableView.getSelectionModel().getSelectedItem();
        if(tipoPagamento!=null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Deseja apagar o tipo de pagamento "+tipoPagamento.getNome()+"?");
            if (alert.showAndWait().get() == ButtonType.OK){
                TipoPagamentoDal tipoPagamentoDal = new TipoPagamentoDal();
                if(tipoPagamentoDal.apagar(tipoPagamento)){
                    carregarTabela("");
                    tfPesquisar.setText("");
                }else{
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao apagar o Tipo de Pagamento\nPossivelmente deve fazer parte de um produto");
                    alert.showAndWait();
                }
            }
        }
    }
}
