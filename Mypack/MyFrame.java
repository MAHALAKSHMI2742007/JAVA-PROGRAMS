import java.awt.*;
class MyFrame extends Frame{
MyFrame(){
  Button b=new Button("Click Me");
  add(b);
  setSize(300,200);
  setVisible(true);
}
public static void main(String[] args){
  new MyFrame();
}
}
