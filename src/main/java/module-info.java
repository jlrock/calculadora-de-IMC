module com.calculadora_imc {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.calculadora_imc to javafx.fxml;
    opens com.calculadora_imc.controller to javafx.fxml;
    exports com.calculadora_imc;
}
