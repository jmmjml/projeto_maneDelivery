module unoeste.fipp.manedeliveryfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens unoeste.fipp.manedeliveryfx to javafx.fxml;
    exports unoeste.fipp.manedeliveryfx;
}