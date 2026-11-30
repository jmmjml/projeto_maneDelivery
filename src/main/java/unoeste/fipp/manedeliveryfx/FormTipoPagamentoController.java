package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import unoeste.fipp.manedeliveryfx.db.dals.MarcaDal;
import unoeste.fipp.manedeliveryfx.db.dals.TipoPagamentoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.TipoPagamento;
import unoeste.fipp.manedeliveryfx.db.util.SingletonDB;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class FormTipoPagamentoController  implements Initializable {
    public TextField tfId;
    public TextField tfNome;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfId.setText("0");
        tfId.setEditable(false);
        if(TabelaTipoPagamentoController.tpPagSelecionada!=null){//alteração
            TipoPagamento p = TabelaTipoPagamentoController.tpPagSelecionada;
            tfId.setText(""+p.getId());
            tfNome.setText(p.getNome());
        }
        Platform.runLater(()->{
            tfNome.requestFocus();
        });

    }

    public void btConfirmar(ActionEvent actionEvent) {
        TipoPagamento tipoPagamento = new TipoPagamento();
        tipoPagamento.setNome(tfNome.getText());
        TipoPagamentoDal tipoPagamentoDal = new TipoPagamentoDal();
        if (!tipoPagamento.getNome().isEmpty()) {
            List<TipoPagamento> tp = tipoPagamentoDal.get("UPPER(tpg_nome) LIKE UPPER('"+tipoPagamento.getNome()+"')");
            if (tp.isEmpty()) {
                if (TabelaTipoPagamentoController.tpPagSelecionada == null) {
                    if (!tipoPagamentoDal.gravar(tipoPagamento)) {
                        System.out.println(SingletonDB.getConexao().getMensagemErro());
                    }
                } else {
                    tipoPagamento.setId(Integer.parseInt(tfId.getText()));
                    TabelaTipoPagamentoController.tpPagSelecionada = null;
                    if (!tipoPagamentoDal.alterar(tipoPagamento))
                        System.out.println(SingletonDB.getConexao().getMensagemErro());
                }
            }else {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setContentText("Esse tipo de pagamento já existe!");
                alert.showAndWait();
            }
            tfNome.getScene().getWindow().hide();
        }else {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Um nome deve ser dado a o tipo de pagamento!");
            alert.showAndWait();

        }
    }

    public void btCancelar(ActionEvent actionEvent) {
        tfId.getScene().getWindow().hide();
    }
}
