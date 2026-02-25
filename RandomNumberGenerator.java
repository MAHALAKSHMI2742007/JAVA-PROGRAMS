import java.util.Scanner;
import java.util.Random;

class RandomNumberGenerator
{      
       public static void main(String args[])
       {
            Scanner sc=new Scanner(System.in);
            Random random=new Random();
  

            System.out.println("Enter the lower limit:");
            int lowerlimit=sc.nextInt();
            System.out.println("Enter the upper  limit:");
            int upperlimit=sc.nextInt();
            if(lowerlimit > upperlimit)
      {
          System.out.println("Invalid limits!");
          return;
     }
     int randomnumber=random.nextInt(upperlimit-lowerlimit+1)+lowerlimit;
     System.out.println("Generated random number:"+randomnumber);
     if(randomnumber<0)
{
     System.out.println("Number is negative"); io
}
 else
{ 
   System.out.println("Number is greater than 50:");
}
    
     sc.close();
}

}
      