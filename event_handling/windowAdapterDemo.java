import java.awt.*;
import java.awt.event.*;

public class windowAdapterDemo extends Frame {
    windowAdapterDemo() {
        setTitle("Window Adapter Demo");
        setSize(350, 200);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            // Event Method with Adapter Class as Object
            public void windowClosing(WindowEvent e) {
                System.out.println("Window Closing.");
                dispose(); // closes the window
            }
        });
    }

    public static void main(String[] args) {
        new windowAdapterDemo();
    }
}