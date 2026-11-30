package unoeste.fipp.manedeliveryfx;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;

public class SobreController {
    public Button btFechar;

    public void onFechar(ActionEvent actionEvent) {
        btFechar.getScene().getWindow().hide();
    }
}
