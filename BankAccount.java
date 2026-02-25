import java.util.Scanner;
class BankAccount
{
     int accountNo;
     String accountholder;
     double balance;
     Scanner sc=new Scanner(System.in);
     void createAccount()
     {
          System.out.println("enter account number:");
          accountNo=sc.nextInt();
          sc.nextLine();
          System.out.println("enter account holder name:");
          accountholder=sc.nextline();
          System.out.println("enter initial balance:");
          balance=sc.nextDouble();
          
          System.out.println("accounts created successfully!!");
     }
        
    void deposit()
    {
          System.out.println("enter deposit amount:");
          double amount=sc.nextDouble();
          if(amount>0)
          {
               balance+=amount;
               System.out.println("deposit successful");
               System.out.println("updated balance:"+balance);
           }
           else
           {
               System.out.println("invalid deposit");
           }
    } 
    void withdrawl()
    {
          System.out.println("enter withdrawl amount:");
          double amount=sc.nextDouble();
          if(amount>0 && amount<=balance)
          {
               balance-=amount;
               System.out.println("withdrawl successful");
               System.out.println("updated balance:"+balance);
           }
           else
           {
               System.out.println("insufficient balance");
           }
     }
     void checkBalance()
     {
          System.out.println("current balance:"+balance);
     }
     void displayDetails()
     {
           System.out.println("-----deposit details------");
           System.out.println("account number:"+accountname);
           System.out.println("account holder name:"+accountName);
           Sytsem.out.println("balance:"+balance);
     }
      
     public static void main(String args[])
     {
           Scanner sc=new Scanner(System.in);
           BankAccount account=new BankAccount();
           int choice;
           System.out.println("---BANK ACCOUNT MANAGEMENT SYSTEM");
           System.out.println("---1.CREATE AN ACCOUNT---");
           System.out.println("---2.Deposit the amount---");
           System.out.println("---3.withdrawl the amount---");
           System.out.println("---4.check the balance---");
           System.out.println("---5.display the account details---");
           System.out.println("---6.EXIT---");
           choice=sc.nextInt();
           switch(choice)
{
  case 1:
        account.createAccount();
        break;
 case 2:
        account.deposit();
        break;
 case 3:
        account.withdrawal();
        break;
 case 4:
        account.checkbalance();
        break;
 case 5:
        account.displayDetails();
        break;
 case 6:
        System.out.println("thankyou for using bank account system");
        break;
default:
       System.out.println("Invalid choice try again with the choice(1-6)");
}
}while(choice !=6);


}

}

       






     
           

           


           
             
      
}