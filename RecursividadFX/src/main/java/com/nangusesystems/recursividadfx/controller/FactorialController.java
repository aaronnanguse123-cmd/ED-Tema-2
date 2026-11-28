package com.nangusesystems.recursividadfx.controller;

import com.nangusesystems.recursividadfx.funciones.Factorial;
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

public class FactorialController {

    @FXML
    private TextField txtNumero;

    @FXML
    private Label lblResultado;

    @FXML
    private TextArea txtPasos;

    @FXML
    public void onCalcular(ActionEvent event) {
        try {
            int n = Integer.parseInt(txtNumero.getText().trim());

            long resultado = Factorial.calcular(n);
            lblResultado.setText(n + "! = " + resultado);

            StringBuilder pasos = new StringBuilder();
            trazar(n, 0, pasos);
            txtPasos.setText(pasos.toString());

        } catch (NumberFormatException e) {
            lblResultado.setText("Escribe un número entero válido");
            txtPasos.clear();
        } catch (IllegalArgumentException e) {
            lblResultado.setText(e.getMessage());
            txtPasos.clear();
        }
    }

    // Muestra cada llamada recursiva con sangría para ver cómo se apilan
    private void trazar(int n, int nivel, StringBuilder sb) {
        String sangria = "    ".repeat(nivel);
        if (n <= 1) {
            sb.append(sangria).append("factorial(").append(n)
                    .append(") = 1   <- CASO BASE\n");
            return;
        }
        sb.append(sangria).append("factorial(").append(n)
                .append(") = ").append(n)
                .append(" * factorial(").append(n - 1).append(")\n");
        trazar(n - 1, nivel + 1, sb);
    }

    @FXML
    public void onLimpiar(ActionEvent event) {
        txtNumero.clear();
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