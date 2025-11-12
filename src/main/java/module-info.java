module Scramble {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;
    requires javafx.graphics;
    requires java.datatransfer;
    requires java.desktop;
    requires java.sql;
    requires jdk.compiler;


    opens com.example.scramble to javafx.fxml;
    exports com.example.scramble;

}
