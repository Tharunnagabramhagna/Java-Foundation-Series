import java.awt.*;
import java.awt.event.*;

public class eventObjDemo extends Frame implements ActionListener {
    Button b;
    Label l;

    eventObjDemo() {
        b = new Button("Click Me!");
        l = new Label("Waiting for Click...");

        setLayout(new FlowLayout());

        add(b);
        add(l);

        b.addActionListener(this);
        setTitle("Event Object Demo");
        setSize(400, 100);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        l.setText("Button is Clicked");

        // Object that generates the event
        System.out.println("Source : "+e.getSource()); // Output : Button
        // Displays the action command of event object
        System.out.println("Command : "+e.getActionCommand()); // Output : Click Me!
        // gives event identifier
        System.out.println("Event ID : "+e.getID()); // Output : 1001
    }

    public static void main(String[] args) {
        new eventObjDemo();
    }
}
