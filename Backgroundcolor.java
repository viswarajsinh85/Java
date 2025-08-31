package awt_swing_2023;
import java.awt.*;
import java.awt.event.*;
public class Backgroundcolor extends Frame implements ActionListener
{
Button b1,b2,b3;
Backgroundcolor()
{
setLayout(new FlowLayout());
b1=new Button("Green");
b2=new Button("Blue");
b3=new Button("Yellow");
add(b1);
add(b2);
add(b3);
b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);
this.addWindowListener(new WindowAdapter() {
public void windowClosing(WindowEvent e)
{
System.exit(0);
}
});
}
public void actionPerformed(ActionEvent e)
{
if(e.getSource()==b1)
{
setBackground(Color.GREEN);
}
if(e.getSource()==b2)
{
setBackground(Color.blue);
}
if(e.getSource()==b3)
{
setBackground(Color.YELLOW);
}
}
public static void main(String[] args) {
Backgroundcolor bc=new Backgroundcolor();
bc.setSize(500,500);
bc.setVisible(true);
}}