package unoeste.fipp.manedeliveryfx;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TabelaProdutoController {
    public TextField tfPesquisar;
    public TableView tableView;
    public TableColumn coId;
    public TableColumn coNome;
    public TableColumn coCategoria;
    public TableColumn coPreco;
    public TableColumn coVolume;
    public TableColumn coMarca;
    public TableColumn coEstoque;

    public void onPesquisar(ActionEvent actionEvent) {
    }

    public void onNovo(ActionEvent actionEvent) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-produto-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Nova Categorias");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void OnAlterar(ActionEvent actionEvent) {
    }

    public void OnApagar(ActionEvent actionEvent) {
    }
}
