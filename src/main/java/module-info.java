module com.example.pizzamaatti2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.pizzamaatti2 to javafx.fxml;
    exports com.example.pizzamaatti2;
}