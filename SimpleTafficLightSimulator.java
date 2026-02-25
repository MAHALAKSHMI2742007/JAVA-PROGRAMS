import javax.swing.*;
import java.awt.*;
import java.awt.event.AcionListener;
import java.awt.event.EventListener;
public class SimpleTafficLightSimulator extends JFrame{
  private JLabel SimpleTafficLightSimulator(){
    setTitle("traffic light simulator");
    setSize(300,200);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new FlowLayout());

    messageLabel = new JLabel(""); // Initial empty message 
    messageLabel.setFont(new Font("Arial", Font.BOLD, 24)); 
    add(messageLabel); 
    JRadioButton redButton = new JRadioButton("Red"); 
    JRadioButton yellowButton = new JRadioButton("Yellow"); 
    JRadioButton greenButton = new JRadioButton("Green");   
     ButtonGroup group = new ButtonGroup(); 
     group.add(redButton); 
     group.add(yellowButton); 
     group.add(greenButton); 
     add(redButton); 
     add(yellowButton); 
     add(greenButton);
     redButton.addActionListener(e -> updateMessage("Stop", Color.RED)); 
     yellowButton.addActionListener(e -> updateMessage("Ready", Color.YELLOW)); 
     greenButton.addActionListener(e -> updateMessage("Go", Color.GREEN)); 
     setVisible(true);
   
}
private void updateMessage(String message,Color color){
  messageLabel.setText(mesage);
  messageLabel.setForeground(color);
}
public static vod main(String[] args){  
   new  SimpleTrafficLightSimulator();
}
}