import java.awt.*;

// AWT --> Abstract Window ToolKit

public class Creating_a_window_AWT {
    public static void main(String[] args) {
        Frame f = new Frame("My First Window"); // syntax --> Frame(DISPLAY_TEXT)
        Button b = new Button("Click me!"); // syntax --> Button(DISPLAY_TEXT)

        // FlowLayout() => arranges components from left to right
        f.setLayout(new FlowLayout());

        f.add(b); // add the button to frame

        f.setSize(500, 200); // width, height

        f.setVisible(true); // make it visible
    }
}
