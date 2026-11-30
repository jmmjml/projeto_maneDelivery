package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import unoeste.fipp.manedeliveryfx.db.dals.MarcaDal;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Marca;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;
import unoeste.fipp.manedeliveryfx.db.util.SingletonDB;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class FormMarcaController implements Initializable {
    public TextField tfNome;

    public TextField tfId;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfId.setText("0");
        tfId.setEditable(false);
        if(TabelaMarcaController.marcaSelecionada!=null){//alteração
            Marca m = TabelaMarcaController.marcaSelecionada;
            tfId.setText(""+m.getId());
            tfNome.setText(m.getNome());
        }
        Platform.runLater(()->{
            tfNome.requestFocus();
        });

    }

    public void btConfirmar(ActionEvent actionEvent) {
        Marca marca= new Marca();
        marca.setNome(tfNome.getText());
        MarcaDal marcaDal = new MarcaDal();
        if (!marca.getNome().isEmpty()){
            List<Marca> m = marcaDal.get("UPPER(mar_nome) LIKE UPPER('"+marca.getNome()+"')");
            if (m.isEmpty()) {
                if(TabelaMarcaController.marcaSelecionada==null) {
                    if(!marcaDal.gravar(marca)) {
                        System.out.println(SingletonDB.getConexao().getMensagemErro());
                    }
                }else {
                    marca.setId(Integer.parseInt(tfId.getText()));
                    TabelaMarcaController.marcaSelecionada = null;
                    if(!marcaDal.alterar(marca))
                        System.out.println(SingletonDB.getConexao().getMensagemErro());
                }
            }else {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setContentText("Essa marca já existe!");
                alert.showAndWait();
            }
            tfNome.getScene().getWindow().hide();
        }else {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Um nome deve ser dado a marca!");
            alert.showAndWait();
        }
    }

    public void btCancelar(ActionEvent actionEvent) {
        tfId.getScene().getWindow().hide();
    }
}
