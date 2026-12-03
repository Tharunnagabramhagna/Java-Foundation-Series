import java.awt.*;
import java.awt.event.*;

public class mouseMotionDemo extends Frame implements MouseMotionListener {
    Label l;

    mouseMotionDemo() {
        l = new Label("Place your Mouse here");
        setLayout(new FlowLayout());
        add(l);
        addMouseMotionListener(this);
        setTitle("Mouse Motion Listener");
        setSize(400, 300);
        setVisible(true);
    }

    public void mouseMoved(MouseEvent e) {
        l.setText("Mouse Position : "+e.getX() + ", "+e.getY());
    }

    public void mouseDragged(MouseEvent e) {
        l.setText("Mouse Dragging!");
    }

    public static void main(String[] args) {
        new mouseMotionDemo();
    }
}
