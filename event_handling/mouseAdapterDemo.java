import java.awt.*;
import java.awt.event.*;

public class mouseAdapterDemo extends Frame {
    Label l;

    mouseAdapterDemo() {
        l = new Label("Click AnyWhere!");
        setLayout(new FlowLayout());
        add(l);
        // implement the adapter as a sub-class in the event listener
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                l.setText("Mouse Clicked!");
            }
        });
        setTitle("Mouse Adapter Demo");
        setSize(300, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new mouseAdapterDemo();
    }
}
