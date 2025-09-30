import java.applet.*;
import java.awt.*;

public class p2 extends Applet
{
    public void init()
    {
        setSize(500,300);
    }
    public void paint(Graphics g)
    {
        g.drawOval(200,100, 100,100);
        g.drawString("Hello world",220,154);
    }
}
/* 
<applet code="p2" width="100" height="100"></applet>
*/
