import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class p7 extends Applet implements MouseListener {
    String str = " ";

    public void init() {
        setSize(500, 500);
        addMouseListener(this);
    }
    public void paint(Graphics g) {
        g.drawString(str, 20, 100);
    }
    public void mousePressed(MouseEvent e) {
        str = "Mouse Pressed";
        repaint();
    }
    public void mouseReleased(MouseEvent e) {
        str = "Mouse released";
        repaint();
    }
    public void mouseExited(MouseEvent e) {
    }
    public void mouseEntered(MouseEvent e) {
    }
    public void mouseClicked(MouseEvent e) {
    }
}

// <applet code="p7.class" width=500 height=500> </applet>


