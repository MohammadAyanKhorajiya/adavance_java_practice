import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class p6 extends Applet implements ActionListener
 {
    Button b;
    public void init() 
    {
        setSize(400, 500);
        b = new Button("Start");
        add(b);
        b.addActionListener(this);
    }

    public void actionPerformed(ActionEvent a)
    {
        if (b.getLabel() == "Start")
        {
            b.setLabel("stop");
        } 
        else
        {
            b.setLabel("start");
        }
    }

}
// <applet code="p6" width="100"
// height="100"></applet>
