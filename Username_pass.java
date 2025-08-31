package awt_swing_2023;
import java.awt.Color;
import javax.swing.*;
import java.awt.event.*;
public class Username_pass implements ActionListener {
JFrame f;
JLabel l1;
JLabel l2;
JLabel l3,l4;
JButton b;
JPasswordField p;
JTextField tf;
public Username_pass()
{
f =new JFrame("Login Form ");
l1=new JLabel("Enter Your Name");
l2=new JLabel("Enter Your Password");
l3=new JLabel();
l4=new JLabel();
p=new JPasswordField();
tf=new JTextField();
b=new JButton("Login");
tf.setBounds(200, 100, 200, 40);
l1.setBounds(30, 100, 300, 30);
l2.setBounds(30, 150, 300, 30);
l3.setBounds(70, 300, 300, 30);
l4.setBounds(70, 320, 300, 30);
p.setBounds(200, 150, 200, 40);
b.setBounds(150, 250, 110, 40);
b.addActionListener(this);
f.add(l1);
f.add(tf);
f.add(p);
f.add(l2);
f.add(b);f.add(l3);f.add(l4);
f.setSize(500, 500);
f.setLayout(null);
f.setVisible(true);
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
public void actionPerformed(ActionEvent e)
{
String user=tf.getText();
String pass=p.getText();
if(user.equals("") && pass.equals(""))
{
JOptionPane.showMessageDialog(b, "please enter username and
password","Alert",JOptionPane.WARNING_MESSAGE);
}
else if(!user.equals("") && pass.equals(""))
{
JOptionPane.showMessageDialog(b, "please enter
password","Alert",JOptionPane.WARNING_MESSAGE);
}
else if(user.equals("") && !pass.equals(""))
{
JOptionPane.showMessageDialog(b, "please enter
username","Alert",JOptionPane.WARNING_MESSAGE);
}
else
{
l3.setText("You user name is: "+ user);
l4.setText( "Your password is: "+new String(p.getPassword()));
}
}
public static void main(String[] args) {
new Username_pass();
}
}
