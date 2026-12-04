package javaFX;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button; // imports the button from javafx
import javafx.scene.control.Label;
import javafx.scene.layout.VBox; // imports vbox from scene (top --> bottom order)
import javafx.stage.Stage;

public class buttonDemo extends Application {
    @Override 
    public void start(Stage stage) {
        Label label = new Label("Welcome to the GUI!");
        Button b = new Button("Click Me!");

        // Performs the event handler in JavaFX
        b.setOnAction( e -> {
            label.setText("Button Clicked!");
        });

        VBox root = new VBox(15, label, b); // (vertical_gap, input1, intput2)
        Scene scene = new Scene(root, 200, 100);

        stage.setTitle("Button Demo");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
