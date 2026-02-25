import javax.swing.*;
import java.awt.*;
class MySwingApp{
  public static void main(String[] args){
    JFrame frame=new JFrame("My Swing App");
    frame.setLayout(new FlowLayout());

    JLable label=new JLable("My Label");
    JButton button=new JButton("Click Me");

    frame.add(label);
    frame.add(button);
    frame.setSize(300,200);

   frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   frame.setVisible(true);
}
}
