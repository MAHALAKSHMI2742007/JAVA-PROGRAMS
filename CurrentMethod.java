class Demo{
  
   void m1(){
    
     System.out.println("m1");
}
 void m2(){
   this.m1();
   System.out.println("m2");
}
}
public class CurrentMethod
{
public static void main(String[]args)
{
     Demo dm=new Demo();
     dm.m2();
}
}
