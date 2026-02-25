class ATMTransaction extends Thread{
  public void run(){
      System.out.println("Transaction started by:"+Thread.currentThread().getName());
   for(int i=1;i<=3;i++){
   System.out.println(Thread.currentThread().getName()+"processing step"+i);
     try{
        Thread.sleep(1000);
     }catch(InterruptedException e){
       System.out.println(e);
   }
}
System.out.println("Transaction completed by:"+Thread.currentThread().getName());
}
}
public class ThreadClassExample{
  public static void main(String[] args){
       ATMTransaction t1=new ATMTransaction();
       ATMTransaction t2=new ATMTransaction();
 t1.setName("ATM-User-1");
 t2.setName("ATM-User-2");
 t1.start();
 t2.start();
}
}




































9