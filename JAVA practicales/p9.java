import java.awt.*;
import java.awt.event.*;

public class p9 extends Frame implements ItemListener {
    Checkbox c1, c2, c3;
    Canvas canvas;
    int red = 0, green = 0, blue = 0;

    p9() {
        setSize(300, 300);
        setLayout(new FlowLayout());

        c1 = new Checkbox("Red");
        c2 = new Checkbox("Green");
        c3 = new Checkbox("Blue");

        add(c1);
        add(c2);
        add(c3);

        canvas = new Canvas();
        canvas.setSize(100, 100);
        canvas.setBackground(new Color(red, green, blue));
        add(canvas);

        c1.addItemListener(this);
        c2.addItemListener(this);
        c3.addItemListener(this);

        setVisible(true);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void itemStateChanged(ItemEvent a) {
        red = c1.getState() ? 255 : 0;
        green = c2.getState() ? 255 : 0;
        blue = c3.getState() ? 255 : 0;
        canvas.setBackground(new Color(red, green, blue));
    }

    public static void main(String[] args) {
        new p9();
    }
}
