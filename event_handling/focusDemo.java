import java.awt.*;
import java.awt.event.*;

public class focusDemo extends Frame implements FocusListener{
    TextField t;
    Label l;
    Button b;

    focusDemo() {
        t = new TextField(20);
        b = new Button("Click to Lost Focus!"); // buttton to test lost focus
        l = new Label("Enter your name       "); // more space for good text display
        setLayout(new FlowLayout());
        add(b);
        add(t);
        add(l);
        t.addFocusListener(this);
        setSize(350, 150);
        setVisible(true);
    }

    public void focusGained(FocusEvent e) {
        l.setText("TextField Gain Focus");
    }

    public void focusLost(FocusEvent e) {
        l.setText("TextField Lost Focus");
    }

    public static void main(String[] args) {
        new focusDemo();
    }
}
