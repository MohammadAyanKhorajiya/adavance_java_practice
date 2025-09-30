import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class p5 extends Applet implements MouseMotionListener {
    int x, y;

    public void init() {
        setSize(800, 600);
        addMouseMotionListener(this);
    }

    public void paint(Graphics g) {
        g.drawString("x"+x + "|Y" + y, 10, 10);
        g.fillRect(x, y, 10, 10);
    }

    public void mouseMoved(MouseEvent m) {
        x = m.getX();
        y = m.getY();
        repaint();
    }

    public void mouseDragged(MouseEvent m) {
        x = m.getX();
        y = m.getY();
        repaint();
    }
}
// <applet code="p5" width="10" height="10"></applet>