package javaFX;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class radioDemo extends Application {
    @Override 
    public void start(Stage stage) {
        Label label = new Label("Select an option : ");

        // Option kind of thing
        RadioButton r1 = new RadioButton("Male");
        RadioButton r2 = new RadioButton("Female");
        RadioButton r3 = new RadioButton("Other");

        ToggleGroup t = new ToggleGroup(); // contains multiple radio-buttons in it.

        r1.setToggleGroup(t);
        r2.setToggleGroup(t);
        r3.setToggleGroup(t);

        Button b = new Button("Submit");

        b.setOnAction(e -> {
            // Gets the selected toggle group info
            RadioButton selected = (RadioButton) t.getSelectedToggle();

            // if a option is selected, getText() --> returns the text of radioButton
            if(selected != null)
                label.setText("Selected : "+selected.getText()); 
        });

        VBox root = new VBox(15, label, r1, r2, r3, b);
        Scene scene = new Scene(root, 400, 250);
        stage.setTitle("Radio Demo");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}