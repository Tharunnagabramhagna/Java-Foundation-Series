// Q) Write a Java AWT program to demonstrate the Delegation Event Model using ActionListener.

// Delegation Event Model:
/* The Delegation Event Model is an event-handling mechanism in Java in which an
event source generates an event and delegates its handling to a registered event listener. */

import java.awt.*;
import java.awt.event.*;

// Workflow of the code:
// Button Click
//      |
//      v
//  ActionEvent
//      |
//      v
//  ActionListener
//      |
//      v
// actionPerformed()
//      |
//      v
// Label Updated

class ButtonDemo extends Frame implements ActionListener { // ActionListener -> Event Listener
    Button b;
    Label l;

    ButtonDemo() {
        b = new Button("Click Me!"); // Event Source
        l = new Label("\nWaiting for Click...");

        setLayout(new FlowLayout());

        add(b);
        add(l);

        // listener registration
        b.addActionListener(this); // this --> refers to current class obj

        setTitle("ButtonDemo");

        setSize(500, 200);
        setVisible(true);
    }

    // actionPerformed() -> Event Handler
    public void actionPerformed(ActionEvent e) { // ActionEvent --> Event Object
        l.setText("Button is Clicked!");
    }

    public static void main(String[] args) {
        new ButtonDemo(); // call the constructor in the main function
    }
}
