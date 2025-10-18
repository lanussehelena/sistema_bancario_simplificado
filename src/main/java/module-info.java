module com.example.sistema_bancario_simplificado {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sistema_bancario_simplificado to javafx.fxml;
    exports com.example.sistema_bancario_simplificado;
}