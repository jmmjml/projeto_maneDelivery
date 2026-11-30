package unoeste.fipp.manedeliveryfx;

import javafx.event.ActionEvent;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import unoeste.fipp.manedeliveryfx.relatorios.RelatorioPedidosData;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class FormRelatorioDataController {
    public DatePicker dpDtFin;
    public DatePicker dpDtIni;

    public void btConfirmar(ActionEvent actionEvent) {
        if (dpDtFin.getValue().isAfter(dpDtIni.getValue())||dpDtFin.getValue().isEqual(dpDtIni.getValue())) {
            try {
                if (RelatorioPedidosData.gerar("lista_pedidos_data.pdf", dpDtIni.getValue(), dpDtFin.getValue())) {
                    Desktop.getDesktop().open(new File("lista_pedidos_data.pdf"));
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            dpDtFin.getScene().getWindow().hide();
        }else  {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("A data de fim deve ser maior ou igual a de início!");
            alert.showAndWait();
        }
    }

    public void btCancelar(ActionEvent actionEvent) {
        dpDtFin.getScene().getWindow().hide();
    }
}
