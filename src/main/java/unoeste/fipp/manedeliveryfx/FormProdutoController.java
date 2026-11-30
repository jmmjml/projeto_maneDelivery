package unoeste.fipp.manedeliveryfx;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.Border;
import unoeste.fipp.manedeliveryfx.db.dals.CategoriaDal;
import unoeste.fipp.manedeliveryfx.db.dals.MarcaDal;
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Categoria;
import unoeste.fipp.manedeliveryfx.db.entidades.Marca;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;
import unoeste.fipp.manedeliveryfx.db.util.SingletonDB;

import java.net.URL;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class FormProdutoController implements Initializable {
    public TextField tfPreco;
    public ComboBox <Categoria> cbCategoria;
    public ComboBox <Marca> cbMarca;
    public Spinner <Integer> spEstoque;
    @FXML
    private TextField tfId;

    @FXML
    private TextField tfNome;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tfId.setText("0");
        tfId.setEditable(false);
        MaskFieldUtil.monetaryField(tfPreco);
        spEstoque.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,250,1));
        spEstoque.setEditable(true);
        carregarComboBox();
        if(TabelaProdutoController.produtoSelecionado!=null){//alteração
            Produto p = TabelaProdutoController.produtoSelecionado;
            tfId.setText(""+p.getId());
            tfNome.setText(p.getNome());
            tfPreco.setText(String.format(Locale.US,"%.2f",p.getPreco()));
            cbCategoria.setValue(p.getCategoria());
            cbMarca.setValue(p.getMarca());
            spEstoque.getValueFactory().setValue(p.getEstoque());
        }
        Platform.runLater(()->{
            tfNome.requestFocus();
        });

    }

    private void carregarComboBox() {
        cbCategoria.setItems(FXCollections.observableArrayList(new CategoriaDal().get("")));
        cbMarca.setItems(FXCollections.observableArrayList(new MarcaDal().get("")));
    }

    @FXML
    void btCancelar(ActionEvent event) {
        // fecha a tela, pode usar qualquer componente para isso
        tfId.getScene().getWindow().hide();
    }

    @FXML
    void btConfirmar(ActionEvent event) {
        Produto produto= new Produto();
        produto.setNome(tfNome.getText());
        produto.setEstoque(spEstoque.getValue());
        produto.setPreco(Double.parseDouble(tfPreco.getText().replace(",",".")));
        produto.setCategoria(cbCategoria.getValue());
        produto.setMarca(cbMarca.getValue());
        ProdutoDal produtoDal = new ProdutoDal();
        if(!produto.getNome().isEmpty() && produto.getEstoque()>0 && produto.getMarca()!=null && produto.getCategoria()!=null && produto.getPreco() >0){
            List<Produto> produtos = produtoDal.get("UPPER(pro_nome) LIKE UPPER('"+produto.getNome()+"')");
            if(!produtos.isEmpty()){
                Produto p = produtos.getFirst();
                if (p.getNome().equals(produto.getNome())) {
                    p.setEstoque(p.getEstoque()+produto.getEstoque());
                    if(!produtoDal.alterar(p)) {
                        System.out.println(SingletonDB.getConexao().getMensagemErro());
                        TabelaProdutoController.produtoSelecionado = null;
                    }
                }
            } else if(TabelaProdutoController.produtoSelecionado!=null) {
                produto.setId(Integer.parseInt(tfId.getText()));
                if(!produtoDal.alterar(produto)) {
                    System.out.println(SingletonDB.getConexao().getMensagemErro());
                    TabelaProdutoController.produtoSelecionado = null;
                }
            }else {
                if(!produtoDal.gravar(produto))
                    System.out.println(SingletonDB.getConexao().getMensagemErro());
            }
            tfNome.getScene().getWindow().hide();
        }else {
            String erros ="Foram encontrados os seguintes problemas a serem resolvidos:\n";
            if (tfNome.getText().isEmpty()) {
                erros += "- Preencha o nome do produto\n";
            }
            if (produto.getEstoque()<=0) {
                erros += "- Estoque deve ser menor que zero\n";
            }
            if (produto.getPreco()<=0) {
                erros += "- Preço deve ser menor que zero\n";
            }
            if (produto.getMarca()==null) {
                erros += "- Marca deve ser escolhida\n";
            }
            if (produto.getCategoria()==null) {
                erros += "- Categoria deve ser escolhida\n";
            }
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText(erros);
            alert.showAndWait();
        }

    }


}
