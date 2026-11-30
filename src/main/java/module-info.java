module unoeste.fipp.manedeliveryfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;


    opens unoeste.fipp.manedeliveryfx to javafx.fxml;
    exports unoeste.fipp.manedeliveryfx;
}