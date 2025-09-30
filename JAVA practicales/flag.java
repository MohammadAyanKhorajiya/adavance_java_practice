import java.applet.*;
import java.awt.*;

public class flag extends Applet {
    public void init() {
        setSize(1000, 1000);
    }
    public void paint(Graphics g) {

        g.drawRect(101,100,8,600);

        g.setColor(Color.orange);
        g.fillRect(110,100,160,50);

        g.setColor(Color.blue); 
        g.drawOval(170, 155, 30, 30);

        g.setColor(Color.green);
        g.fillRect(110,190,160,50);

        g.setColor(Color.black);
        g.drawRect(80, 700, 50, 20);
        g.drawRect(60, 720, 90, 20);
        g.drawRect(40, 740, 130, 20);
    }
}
/*
  <applet code="flag" width="600" height="600"></applet>
*/