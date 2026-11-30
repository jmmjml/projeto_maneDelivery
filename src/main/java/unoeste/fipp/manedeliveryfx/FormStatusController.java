package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import unoeste.fipp.manedeliveryfx.db.dals.PedidoDal;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.dals.StatusDal;
import unoeste.fipp.manedeliveryfx.db.dals.TipoPagamentoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Marca;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;
import unoeste.fipp.manedeliveryfx.db.entidades.Status;

import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class FormStatusController implements Initializable {
    public TextField tfId;
    public TextField tfTotal;
    public DatePicker dpData;
    public TextField tfEndereco;
    public TextField tfNome;
    public ComboBox <Status> cbStatus;
    public TextField tfTelefone;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (TabelaPedidoController.pedidoUsado!=null) {
            Pedido p = TabelaPedidoController.pedidoUsado;
            tfId.setText(""+p.getId());
            tfNome.setText(p.getClienteNome());
            tfTelefone.setText(p.getClienteTelefone());
            tfEndereco.setText(p.getLocal()+" Numero "+p.getNumero());
            tfTotal.setText("R$ "+String.format(Locale.US,"%.2f",p.getTotal()));
            dpData.setValue(p.getData());
            tfId.setEditable(false);
            tfNome.setEditable(false);
            tfTelefone.setEditable(false);
            tfEndereco.setEditable(false);
            tfTotal.setEditable(false);
            dpData.setEditable(false);
            carregarComboBoxStatus();
            cbStatus.setValue(p.getStatus());
        }
    }
    private void carregarComboBoxStatus() {
        cbStatus.setItems(FXCollections.observableArrayList(new StatusDal().get("")));
    }

    public void btConfirmar(ActionEvent actionEvent) {
        Pedido p = TabelaPedidoController.pedidoUsado;
        Status s = p.getStatus();
        p.setStatus(cbStatus.getValue());
        PedidoDal ped = new PedidoDal();
        if(ped.alterar(p)) {
            if ((p.getStatus().getId()==1 && s.getId()!=2 && s.getId()!=1) || (p.getStatus().getId()==2 && s.getId()!=1 && s.getId()!=2)) {
                List<Pedido.Item> listaItens = p.getItens();
                for (Pedido.Item item : listaItens) {
                    ProdutoDal prod = new ProdutoDal();
                    Produto produto = prod.get(item.produto().getId());
                    produto.setEstoque(produto.getEstoque() - item.quantidade());
                    prod.alterar(produto);
                }
            }else {
                if((s.getId()==1|| s.getId()==2)&& (p.getStatus().getId()!=1&&p.getStatus().getId()!=2)) {
                    List<Pedido.Item> listaItens = p.getItens();
                    for (Pedido.Item item : listaItens) {
                        ProdutoDal prod = new ProdutoDal();
                        Produto produto = prod.get(item.produto().getId());
                        produto.setEstoque(produto.getEstoque() + item.quantidade());
                        prod.alterar(produto);
                    }
                }
            }
            TabelaPedidoController.pedidoUsado = null;
        }else {
            System.out.println("Erro ao alterar");
        }
        tfId.getScene().getWindow().hide();
    }

    public void btCancelar(ActionEvent actionEvent) {
        tfId.getScene().getWindow().hide();
    }
}
