package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import unoeste.fipp.manedeliveryfx.db.dals.CategoriaDal;
import unoeste.fipp.manedeliveryfx.db.dals.MarcaDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Categoria;
import unoeste.fipp.manedeliveryfx.db.util.SingletonDB;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class FormCategoriaController implements Initializable {
    @FXML
    private TextField tfId;

    @FXML
    private TextField tfNome;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfId.setText("0");
        tfId.setEditable(false);
        if(TabelaCategoriaController.categoriaSelecionada!=null){//alteração
            Categoria c = TabelaCategoriaController.categoriaSelecionada;
            tfId.setText(""+c.getId());
            tfNome.setText(c.getNome());
        }
        Platform.runLater(()->{
            tfNome.requestFocus();
        });

    }

    @FXML
    void btCancelar(ActionEvent event) {
        // fecha a tela, pode usar qualquer componente para isso
        tfId.getScene().getWindow().hide();
    }

    @FXML
    void btConfirmar(ActionEvent event) {
        Categoria categoria= new Categoria();
        categoria.setNome(tfNome.getText());
        CategoriaDal categoriaDal = new CategoriaDal();
        if(!categoria.getNome().isEmpty()){
            List<Categoria> c = categoriaDal.get("UPPER(cat_nome) LIKE UPPER('"+categoria.getNome()+"')");
            if (c.isEmpty()) {
                if (TabelaCategoriaController.categoriaSelecionada == null) {
                    if (!categoriaDal.gravar(categoria)) {
                        System.out.println(SingletonDB.getConexao().getMensagemErro());
                    }
                } else {
                    categoria.setId(Integer.parseInt(tfId.getText()));
                    TabelaCategoriaController.categoriaSelecionada = null;
                    if (!categoriaDal.alterar(categoria))
                        System.out.println(SingletonDB.getConexao().getMensagemErro());
                }
            }else {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setContentText("Essa categoria já existe!");
                alert.showAndWait();
            }
            tfNome.getScene().getWindow().hide();
        }else {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Um nome deve ser dado a categoria!");
            alert.showAndWait();
        }
    }


}
