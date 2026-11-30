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
import unoeste.fipp.manedeliveryfx.db.dals.CategoriaDal;
import unoeste.fipp.manedeliveryfx.db.dals.TipoPagamentoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Categoria;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TabelaCategoriaController implements Initializable {
    public static Categoria categoriaSelecionada;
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
        CategoriaDal categoriaDal = new CategoriaDal();
        List<Categoria> marcaList = categoriaDal.get(filtro);
        tableView.setItems(FXCollections.observableArrayList(marcaList));
    }

    public void onPesquisar(ActionEvent actionEvent) {
        carregarTabela("UPPER(cat_nome) LIKE '%"+tfPesquisar.getText().toUpperCase()+"%'");
    }

    public void onNovo(ActionEvent actionEvent) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-categoria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Nova Categoria");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        carregarTabela("");
    }

    public void OnAlterar(ActionEvent actionEvent) throws Exception {
        categoriaSelecionada = (Categoria) tableView.getSelectionModel().getSelectedItem();
        if(categoriaSelecionada!=null) {
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-categoria-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Alterar Categoria");
            stage.setScene(scene);
            //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            carregarTabela("");
        }
    }

    public void OnApagar(ActionEvent actionEvent) {
        Categoria categoria = (Categoria) tableView.getSelectionModel().getSelectedItem();
        if (categoria != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Deseja apagar a categoria " + categoria.getNome() + "?");
            if (alert.showAndWait().get() == ButtonType.OK) {
                CategoriaDal categoriaDal = new CategoriaDal();
                if (categoriaDal.apagar(categoria)) {
                    carregarTabela("");
                    tfPesquisar.setText("");
                } else {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao apagar a Categoria\nPossivelmente deve fazer parte de um produto");
                    alert.showAndWait();
                }
            }
        }
    }
}
