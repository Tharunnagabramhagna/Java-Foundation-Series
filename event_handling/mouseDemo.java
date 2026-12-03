import java.awt.*;
import java.awt.event.*;

public class mouseDemo extends Frame implements MouseListener {
    Label l;

    mouseDemo() {
        l = new Label("Enter the component");
        setLayout(new FlowLayout());
        add(l);
        l.addMouseListener(this);
        setTitle("Mouse Event Demo");
        setSize(350, 200);
        setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
        l.setText("Mouse is Clicked!");
    }

    public void mousePressed(MouseEvent e) {
        l.setText("Mouse is Pressed!");
    }

    public void mouseReleased(MouseEvent e) {
        l.setText("Mouse is Released!");
    }

    public void mouseEntered(MouseEvent e) {
        l.setText("Mouse is Entered!");
    }

    public void mouseExited(MouseEvent e) {
        l.setText("Mouse is Exitted!");
    }

    public static void main(String[] args) {
        new mouseDemo();
    }
}
