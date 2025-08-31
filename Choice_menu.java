package awt_swing_2023;
import java.awt.*;
import java.awt.event.*;
public class Choice_menu extends Frame implements ItemListener
{
String msg;
Choice ch;
Choice_menu()
{
setLayout(new FlowLayout());
ch=new Choice();
ch.add("IIT Bomby");
ch.add("IIT Madras");
ch.add("IIT Indore");
ch.add("IIT Delhi");
add(ch);
ch.addItemListener(this);
this.addWindowListener(new WindowAdapter() {
public void windowClosing(WindowEvent e)
{
System.exit(0);
}
});
}
public void itemStateChanged(ItemEvent e)
{
repaint();
}
public void paint(Graphics g)
{
msg=ch.getSelectedItem();
g.drawString("Selected Institute:"+msg, 10, 140);
}
public static void main(String[] args) {
Choice_menu chm=new Choice_menu();
chm.setSize(500,500);
chm.setTitle("Choice menu");
chm.setVisible(true);
}
}