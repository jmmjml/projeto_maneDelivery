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
import unoeste.fipp.manedeliveryfx.db.dals.ProdutoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Categoria;
import unoeste.fipp.manedeliveryfx.db.entidades.Marca;
import unoeste.fipp.manedeliveryfx.db.entidades.Produto;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TabelaProdutoController implements Initializable {
    //atributo de apoio estático / visível em todas as classes do projeto
    public static Produto produtoSelecionado;
    public TextField tfPesquisar;
    public TableView <Produto>tableView;
    public TableColumn <Produto,Integer>coId;
    public TableColumn <Produto,String>coNome;
    public TableColumn <Produto,Categoria>coCategoria;
    public TableColumn <Produto,Double>coPreco;
    public TableColumn <Produto,Marca>coMarca;
    public TableColumn <Produto,Integer>coEstoque;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        coId.setCellValueFactory(new PropertyValueFactory<>("id"));
        coNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        coEstoque.setCellValueFactory(new PropertyValueFactory<>("estoque"));
        coPreco.setCellValueFactory(new PropertyValueFactory<>("preco"));
        coMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        coCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        carregarTabela("");
    }

    private void carregarTabela(String filtro) {
        ProdutoDal produtoDal = new ProdutoDal();
        List<Produto> produtoList = produtoDal.get(filtro);
        tableView.setItems(FXCollections.observableArrayList(produtoList));
    }

    public void onPesquisar(ActionEvent actionEvent) {
        carregarTabela("UPPER(pro_nome) LIKE '%"+tfPesquisar.getText().toUpperCase()+"%'");
    }

    public void onNovo(ActionEvent actionEvent) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-produto-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Nova Produto");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        carregarTabela("");
    }

    public void OnAlterar(ActionEvent actionEvent) throws Exception {
        produtoSelecionado = tableView.getSelectionModel().getSelectedItem();
        if(produtoSelecionado!=null) {
            Stage stage = new Stage();
            FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-produto-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Alterar Produto");
            stage.setScene(scene);
            //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            carregarTabela("");
        }

    }

    public void OnApagar(ActionEvent actionEvent) {
        Produto produto = tableView.getSelectionModel().getSelectedItem();
        if(produto!=null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Deseja apagar o produto "+produto.getNome()+"?");
            if (alert.showAndWait().get() == ButtonType.OK){
                ProdutoDal produtoDal= new ProdutoDal();
                if(produtoDal.apagar(produto)){

                    carregarTabela("");
                    tfPesquisar.setText("");
                }else{
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setContentText("Erro ao apagar o produto\nPossivelmente deve fazer parte de um pedido");
                    alert.showAndWait();
                }
            }
        }
    }
}
