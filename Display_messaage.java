package awt_swing_2023;
import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;
public class Display_messaage extends Applet {
public void init() {
setBackground(Color.green);
setForeground(Color.white);
// TODO start asynchronous download of heavy resources
}
public void paint(Graphics g)
{
g.drawString("Hello GUNI family", 50, 100);
}
}
