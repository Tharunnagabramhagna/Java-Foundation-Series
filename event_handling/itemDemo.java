import java.awt.*;
import java.awt.event.*;

public class itemDemo extends Frame implements ItemListener {
    Checkbox c;
    Label l;

    itemDemo() {
        c = new Checkbox("Machine Learning");
        l = new Label("Item Not Selected!");
        setLayout(new FlowLayout());
        add(c);
        add(l);
        c.addItemListener(this);
        setTitle("Item Listener Demo");
        setSize(300, 250);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent e) {
        // check if the checkbox is selected
        if (e.getStateChange() == ItemEvent.SELECTED)
            l.setText("Item Selected!");
        else
            l.setText("Item DeSelected."); // ItemEvent.DESELECTED --> curr state
    }

    public static void main(String[] args) {
        new itemDemo();
    }
}
