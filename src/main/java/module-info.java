module org.example.zempheatcalculator02 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.zempheatcalculator02 to javafx.fxml;
    exports org.example.zempheatcalculator02;
}