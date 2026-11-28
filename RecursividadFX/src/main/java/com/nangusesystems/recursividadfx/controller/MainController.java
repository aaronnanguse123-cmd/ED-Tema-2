package com.nangusesystems.recursividadfx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    public void onVentanaFactorial(ActionEvent event) throws IOException {
        cambiarVentana(event, "factorial-view.fxml");
    }

    public void onVentanaFibonacci(ActionEvent event) throws IOException {
        cambiarVentana(event, "fibonacci-view.fxml");
    }

    public void onVentanaHanoi(ActionEvent event) throws IOException {
        cambiarVentana(event, "hanoi-view.fxml");
    }

    // Abre cualquier FXML de la carpeta resources en la misma ventana
    private void cambiarVentana(ActionEvent event, String archivoFxml) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/nangusesystems/recursividadfx/" + archivoFxml)
        );
        Parent root = loader.load();

        stage.setScene(new Scene(root));
        stage.show();
    }
}