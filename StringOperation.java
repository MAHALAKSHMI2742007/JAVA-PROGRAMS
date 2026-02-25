import java.util.Scanner;
public class StringOperation
{
   	public static void main(String args[])
	{
   		Scanner sc=new Scanner(System.in);
   		System.out.println("Enter the first string:");
   		String firstString=sc.nextLine();
               
                System.out.println("Enter the second string:");
                String secondString=sc.nextLine();
                String concatenated=firstString +  secondString;
             	System.out.println("Concatenated String:"+concatenated);
                System.out.print("Enter a substring to search:");
                if(concatenated.contains(substring))
                {
                System.out.println("Substring found!");
                }
                else
                {
                
                System.out.println("Enter start index:");
}
                int start=sc.nextInt();
                System.out.println("Enter end index:");
                int end=sc.nextInt();
                if(start>=0 && end<=concatenated.length())
{
                String extracted=concatenated. substring(start, end);
                System.out.println("Extracted Substring:"+extracted);
              }else{
               			
	
                System.out.println("Invalid indices.");
           }
        }
   
          
       }

