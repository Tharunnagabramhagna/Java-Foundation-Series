import java.awt.*;
import java.awt.event.*;

public class mouseDemo extends Frame implements MouseListener {
    Label l;
    mouseDemo() {
      l = new Label("Enter your mouse");
      setLayout(new FlowLayout());
      add(l);
      addMouseListener(this);
      setTitle("Mouse Event Demo");
      setSize(500, 250);
      setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
      l.setText("Mouse Clicked!");
    }

    public void mousePressed(MouseEvent e) {
      l.setText("Mouse Pressed!");
    }

    public void mouseReleased(MouseEvent e) {
      l.setText("Mouse Released!");
    }

    public void mouseEntered(MouseEvent e) {
      l.setText("Mouse Entered!");
    }

    public void mouseExited(MouseEvent e) {
      l.setText("Mouse Exitted!");
    }

    public static void main(String[] args) {
      new mouseDemo();
    }
}