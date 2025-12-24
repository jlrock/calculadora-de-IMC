package com.calculadora_imc.controller;

import com.calculadora_imc.model.IMC;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class TelaResultadoController {

    @FXML
    private Label lblResultado;

    @FXML
    private Label lblCategoria;

    public void setResultado(IMC imc) {
        lblResultado.setText(String.format("%.2f", imc.calcularIMC()));
        lblCategoria.setText(imc.getCategoria());
    }

    @FXML
    private void handleVoltar() {
        try {
            System.out.println("FUNCIONOU");
            Parent root = FXMLLoader.load(
                getClass().getResource("/com/calculadora_imc/view/telaPrincipal.fxml")
            );

            Stage stage = (Stage) lblResultado.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
