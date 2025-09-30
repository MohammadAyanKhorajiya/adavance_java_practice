import java.applet.*;
import java.awt.*;

public class p4 extends Applet 
{
    int width=14;
    int height=399;
    public void init()
    {
        setSize(1100,900);
    }
    public void paint(Graphics g)
    {
        g.drawRect(200, 250, 700, 400);
        g.setColor(Color.green);

        for(int i=0; i<=49; i++)
        {
            try
            {
                Thread.sleep(100); //in milisecond
                g.fillRect(201, 251, width, height);
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
            width=width+14;
        }
    }
}
/*<applet code="p4" width="100" height="100"></applet> */
