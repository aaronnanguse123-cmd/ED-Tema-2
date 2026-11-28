module com.nangusesystems.recursividadfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.nangusesystems.recursividadfx to javafx.fxml;
    exports com.nangusesystems.recursividadfx;

    opens com.nangusesystems.recursividadfx.controller to javafx.fxml;
    exports com.nangusesystems.recursividadfx.controller;

    opens com.nangusesystems.recursividadfx.funciones to javafx.fxml;
    exports com.nangusesystems.recursividadfx.funciones;
}