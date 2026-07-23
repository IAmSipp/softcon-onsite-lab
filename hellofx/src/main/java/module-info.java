module ku.cs.hellofx {
    requires javafx.controls;
    requires javafx.fxml;


    opens ku.cs.hellofx to javafx.fxml;
    exports ku.cs.hellofx;
    opens ku.cs.controllers to javafx.fxml;
    exports ku.cs.controllers;

    exports ku.cs.models;
    opens ku.cs.models to javafx.base;
}