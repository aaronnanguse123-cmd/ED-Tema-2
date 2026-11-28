package com.nangusesystems.recursividadfx.controller;

import com.nangusesystems.recursividadfx.funciones.Fibonacci;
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

public class FibonacciController {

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

            Fibonacci.reiniciarContador();
            long resultado = Fibonacci.calcular(n);
            long llamadas = Fibonacci.llamadas;

            mostrar("Recursión simple", n, resultado, llamadas);

        } catch (NumberFormatException e) {
            lblResultado.setText("Escribe un número entero válido");
            txtPasos.clear();
        } catch (IllegalArgumentException e) {
            lblResultado.setText(e.getMessage());
            txtPasos.clear();
        }
    }

    @FXML
    public void onCalcularMemo(ActionEvent event) {
        try {
            int n = Integer.parseInt(txtNumero.getText().trim());

            Fibonacci.reiniciarContador();
            long resultado = Fibonacci.calcularMemo(n);
            long llamadas = Fibonacci.llamadas;

            mostrar("Con memoización", n, resultado, llamadas);

        } catch (NumberFormatException e) {
            lblResultado.setText("Escribe un número entero válido");
            txtPasos.clear();
        } catch (IllegalArgumentException e) {
            lblResultado.setText(e.getMessage());
            txtPasos.clear();
        }
    }

    private void mostrar(String metodo, int n, long resultado, long llamadas) {
        lblResultado.setText("fib(" + n + ") = " + resultado);

        StringBuilder sb = new StringBuilder();
        sb.append("Método: ").append(metodo).append("\n");
        sb.append("Llamadas recursivas: ").append(llamadas).append("\n\n");
        sb.append("Serie:\n");
        for (int i = 0; i <= n; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(Fibonacci.calcularMemo(i));
        }
        txtPasos.setText(sb.toString());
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