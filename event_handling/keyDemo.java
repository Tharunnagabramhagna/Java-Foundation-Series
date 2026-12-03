// Q) Write a Java program to demonstrate keyboard events using KeyEvent and KeyListener.

import java.awt.*;
import java.awt.event.*;

class keyDemo extends Frame implements KeyListener {
    TextField t;
    Label l;

    keyDemo() {
        t = new TextField(20);
        l = new Label("Press any key in the keyboard");

        setLayout(new FlowLayout());

        add(t);
        add(l);

        t.addKeyListener(this);
        setTitle("Key Demo");
        setSize(500, 200);
        setVisible(true);
    }

    public void keyPressed(KeyEvent k) {
        // keyEvent.getKeyText() --> converts id to text
        // k.getKeyCode() --> returns key id
        l.setText("Key Pressed : "+KeyEvent.getKeyText(k.getKeyCode()));
    }

    public void keyReleased(KeyEvent k) {
        System.out.println("Key Released!");
    }

    public void keyTyped(KeyEvent k) {
        System.out.println("Character Typed : "+k.getKeyChar());
    }
    public static void main(String[] args) {
        new keyDemo();
    }
}
