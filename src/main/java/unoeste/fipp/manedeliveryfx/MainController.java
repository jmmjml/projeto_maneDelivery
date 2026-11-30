package unoeste.fipp.manedeliveryfx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;
import unoeste.fipp.manedeliveryfx.db.dals.PedidoDal;
import unoeste.fipp.manedeliveryfx.db.entidades.Pedido;
import unoeste.fipp.manedeliveryfx.relatorios.RelatorioPedidos;
import unoeste.fipp.manedeliveryfx.relatorios.RelatorioPedidosData;
import unoeste.fipp.manedeliveryfx.relatorios.RelatorioPrecos;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;


public class MainController  implements Initializable {
    public Label lbEntregar;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        atualizaLabel();
    }

    private void atualizaLabel(){
        PedidoDal pedidoDal = new PedidoDal();
        List<Pedido> listaPed = pedidoDal.get("");
        int quant = 0;
        for (Pedido pedido : listaPed) {
            if(pedido.getStatus().getId()==6){
                quant++;
            }
        }
        lbEntregar.setText("Há " + quant + " pedidos ainda não entregues");
    }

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
        lbEntregar.getScene().getWindow().hide();
    }

    @FXML
    void onGerenciarPedido(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("tabela-pedido-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Gerenciamento de Pedidos");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        atualizaLabel();
    }

    @FXML
    void onListaPreco(ActionEvent event) {
        try {
            if(RelatorioPrecos.gerar("lista_precos.pdf")){
                Desktop.getDesktop().open(new File("lista_precos.pdf"));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void onMarca(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("tabela-marca-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Gerenciamento de Marcas");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    @FXML
    void onNovoPedido(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-pedido-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Novo Pedido");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
        atualizaLabel();
    }

    @FXML
    void onProduto(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("tabela-produto-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Gerenciamento de Produtos");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    @FXML
    void onSobre(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("sobre-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Sobre");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    @FXML
    void onTipoPagamento(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("tabela-tipo-pagamento-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Gerenciamento de Tipos de Pagamento");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    @FXML
    void onTopicos(ActionEvent event) {
        try {
            Desktop.getDesktop().open(new File("topicos/topicos.html"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void onPedidoData(ActionEvent actionEvent) throws Exception {
        Stage stage = new Stage();
        FXMLLoader fxmlLoader = new FXMLLoader(ManeDeliveryFX.class.getResource("form-relatorio-data-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Montar Relatório de Pedido por Data");
        stage.setScene(scene);
        //config obrigatoria para janelas secundárias que não pode ficar atrás (como a de escolha de arquivos do chorme)
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

    public void onRelPedido(ActionEvent actionEvent) {
        try {
            if(RelatorioPedidos.gerar("lista_totdo_pedidos.pdf")){
                Desktop.getDesktop().open(new File("lista_totdo_pedidos.pdf"));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
