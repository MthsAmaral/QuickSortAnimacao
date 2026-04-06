module org.example.quicksortanimacao {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens org.example.quicksortanimacao to javafx.fxml;
    exports org.example.quicksortanimacao;
}