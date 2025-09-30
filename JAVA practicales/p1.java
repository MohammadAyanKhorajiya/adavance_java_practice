import java.applet.*;
import java.awt.*;

public class p1 extends Applet
{
    public void init()
    {
        setBackground(Color.white);
        setForeground(Color.black);
    }
    public void paint(Graphics g)
    {
        g.drawString("Hello world",100,100);
    }
}
/* 
<applet code="p1" width="400" height="500"></applet>
*/
