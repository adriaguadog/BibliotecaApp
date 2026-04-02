module org.example.proyectoss_javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires org.json;
    requires java.net.http;
    requires com.google.gson;


    opens org.example.proyectoss_javafx to javafx.fxml;
    exports org.example.proyectoss_javafx;

    exports org.example.proyectoss_javafx.model;
    opens org.example.proyectoss_javafx.model to javafx.fxml,com.google.gson, lombok;

    exports org.example.proyectoss_javafx.controller;
    opens org.example.proyectoss_javafx.controller to javafx.fxml,com.google.gson, lombok;
    exports org.example.proyectoss_javafx.utils;
    opens org.example.proyectoss_javafx.utils to com.google.gson, javafx.fxml, lombok;
}