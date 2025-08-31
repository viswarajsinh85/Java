package awt_swing_2023;

import java.applet.Applet;
import java.awt.*;

public class Animation extends Applet {
    Image img;

    public void init() {
        img = getImage(getDocumentBase(), "car.gif");
    }

public void paint(Graphics g)
{
for(int x=0;x<400;x++)
{
g.drawImage(img, x,20, this);
try
{
Thread.sleep(10);
}
catch(InterruptedException e)
{
}
}
}
