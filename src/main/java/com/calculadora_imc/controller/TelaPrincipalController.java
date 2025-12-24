package com.calculadora_imc.controller;

import com.calculadora_imc.model.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.TextField;

public class TelaPrincipalController {

    @FXML
    private TextField txtPeso;

    @FXML
    private TextField txtAltura;

    @FXML
    private void handleCalcular() {
        try{
            System.out.println("FUNCIONOU");
            double peso = Double.parseDouble(txtPeso.getText());
            double altura = Double.parseDouble(txtAltura.getText());

            IMC imc = new IMC(peso, altura);

            abrirTelaResultado(imc);
        } catch(NumberFormatException e){
            System.out.println("Peso ou altura inválidos");
        }
    }

    private void abrirTelaResultado(IMC imc) {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/calculadora_imc/view/telaResultado.fxml")
            );
            Parent root = loader.load();

            TelaResultadoController controller = loader.getController();
            controller.setResultado(imc);

            Stage stage = (Stage) txtPeso.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
