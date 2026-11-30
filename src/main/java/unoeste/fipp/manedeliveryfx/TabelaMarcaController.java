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
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Marca;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TabelaMarcaController implements Initializable {
    public static Marca marcaSelecionada;
    public TextField tfPesquisar;
    public TableView tableView;
    public TableColumn coId;
    public TableColumn coNome;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        coId.setCellValueFactory(new PropertyValueFactory<>("id"));
        coNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        carregarTabela("");
    }
    private void carregarTabela(String filtro) {
        MarcaDal marcaDal = new MarcaDal();
        List<Marca> marcaList = marcaDal.get(filtro);
        tableView.setItems(FXCollections.observableArrayList(marcaList));
    }

    public void onPesquisar(ActionEvent actionEvent) {
        carregarTabela("UPPER(mar_nome) LIKE '%"+tfPesquisar.getText().toUpperCase()+"%'");
    }

    public void onNovo(ActionEvent actionEvent) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-marca-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Nova Marca");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        carregarTabela("");
    }

    public void OnAlterar(ActionEvent actionEvent) throws Exception {
        marcaSelecionada = (Marca) tableView.getSelectionModel().getSelectedItem();
        if(marcaSelecionada!=null) {
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-marca-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Alterar Marca");
            stage.setScene(scene);
            //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            carregarTabela("");
        }

    }

    public void OnApagar(ActionEvent actionEvent) {
        Marca marca = (Marca) tableView.getSelectionModel().getSelectedItem();
        if(marca!=null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Deseja apagar a marca "+marca.getNome()+"?");
            if (alert.showAndWait().get() == ButtonType.OK){
                MarcaDal marcaDal= new MarcaDal();
                if(marcaDal.apagar(marca)){
                    carregarTabela("");
                    tfPesquisar.setText("");
                }else{
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao apagar a marca\nPossivelmente deve fazer parte de um produto");
                    alert.showAndWait();
                }
            }
        }
    }
}
