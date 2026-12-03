import java.awt.*;
import java.awt.event.*;

public class keyAdapterDemo extends Frame {
    TextField t;
    Label l;

    keyAdapterDemo() {
        t = new TextField(20);
        l = new Label("Press any key         ");
        setLayout(new FlowLayout());
        add(t);
        add(l);
        t.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                l.setText("Pressed : "+KeyEvent.getKeyText(e.getKeyCode()));
            }
        });
        setSize(350, 200);
        setVisible(true);
    }

    public static void main(String[] args) {
        new keyAdapterDemo();
    }
}
