package unoeste.fipp.manedeliveryfx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class MainController {
    @FXML
    void onCategoria(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("tabela-categoria-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Gerenciamento de Categorias");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    @FXML
    void onFechar(ActionEvent event) {

    }

    @FXML
    void onGerenciarPedido(ActionEvent event) {

    }

    @FXML
    void onListaPreco(ActionEvent event) {

    }

    @FXML
    void onMarca(ActionEvent event) {

    }

    @FXML
    void onNovoPedido(ActionEvent event) {

    }

    @FXML
    void onProduto(ActionEvent event) {

    }

    @FXML
    void onSobre(ActionEvent event) {

    }

    @FXML
    void onTipoPagamento(ActionEvent event) {

    }

    @FXML
    void onTopicos(ActionEvent event) {

    }

}
