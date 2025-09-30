import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class eventdemo extends Applet implements ActionListener {
    Button b;
    Label l;

    public void init()

    {
        setSize(400, 300);
        b = new Button("submit");
        l = new Label(" ");
        add(b);
        add(l);
        b.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        l.setText("submitted");
    }
}
// <applet code="eventdemo" width="150" height="200"></applet>