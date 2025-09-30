import java.applet.*;
import java.awt.*;

public class p3 extends Applet {
    public void init() {
        setSize(500, 900);
    }

    public void paint(Graphics g) {
        g.setColor(Color.red);
        for(int i=0;i<=9;i++)
        {
            g.fillOval(210,(i*80)+(50-i), 80, 80);
        }
    }
}
/*
  <applet code="p3" width="100" height="100"></applet>
 */
