package com.nangusesystems.recursividadfx.controller;

import com.nangusesystems.recursividadfx.funciones.Hanoi;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class HanoiController {

    @FXML
    private TextField txtDiscos;

    @FXML
    private Label lblResultado;

    @FXML
    private TextArea txtPasos;

    @FXML
    public void onResolver(ActionEvent event) {
        try {
            int n = Integer.parseInt(txtDiscos.getText().trim());

            List<String> movimientos = Hanoi.resolver(n);
            lblResultado.setText("Movimientos: " + movimientos.size());

            StringBuilder sb = new StringBuilder();
            sb.append("Mover ").append(n).append(" discos de A a C (auxiliar B)\n");
            sb.append("Total: 2^").append(n).append(" - 1 = ")
                    .append(movimientos.size()).append("\n\n");
            for (int i = 0; i < movimientos.size(); i++) {
                sb.append(i + 1).append(". ").append(movimientos.get(i)).append("\n");
            }
            txtPasos.setText(sb.toString());

        } catch (NumberFormatException e) {
            lblResultado.setText("Escribe un número entero válido");
            txtPasos.clear();
        } catch (IllegalArgumentException e) {
            lblResultado.setText(e.getMessage());
            txtPasos.clear();
        }
    }

    @FXML
    public void onLimpiar(ActionEvent event) {
        txtDiscos.clear();
        lblResultado.setText("Resultado");
        txtPasos.clear();
    }

    @FXML
    public void onVentanaPrincipal(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/nangusesystems/recursividadfx/main-view.fxml"));
        Parent root = loader.load();

        stage.setScene(new Scene(root));
        stage.show();
    }
}