package javaFX;

import javafx.application.Application; // import application
import javafx.scene.Scene; // import scene --> create and holds the window
import javafx.scene.control.Label; // import Label --> Display Text
import javafx.scene.layout.StackPane; // import StackPane --> Layout That holds text
import javafx.stage.Stage; // import stage --> display on window

public class MyApplication extends Application {
    @Override // JavaFX runtime calls this method to start building the GUI.
    public void start(Stage stage) {
        // Text inside the window
        Label label = new Label("My First JavaFX Application!");
        // Layout That stores the text inside the window
        // Default : cenetered
        StackPane root = new StackPane(label);
        // Inputs the layout into scene of window
        Scene scene = new Scene(root, 400, 200); // (root_node, width, height)
        // Stage controls the window
        stage.setTitle("My First JavaFX");
        stage.setScene(scene); // inputs scene into stage
        stage.show(); // Displays the Application
    }

    public static void main(String[] args) {
        // Starts the JavaFX Application LifeCycle
        launch(args);
    }
}