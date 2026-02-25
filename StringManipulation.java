import java.util.Scanner;
public class StringManipulation
{
   	public static void main(String args[])
	{
   		Scanner sc=new Scanner(System.in);
   		System.out.println("Enter the first string:");
   		String firstString=sc.nextLine();
   		char[] firstCharArray=firstString.toCharArray();
   		int length=firstCharArray.length;

	   	System.out.println("Length of the first string:"+length);
   		System.out.println("Enter a position to find the character(0 to"+(length-1) +"):");

	     	int position=sc.nextInt();
     
     		if(position>=0 && position<length)
     		{
 			System.out.println("Character at position:"+position+": "+firstCharArray[position]);
   		} 
            	sc.nextLine(); //buffer clear

             	System.out.println("Enter the second string:");
             	String secondString=sc.nextLine();
     
             	String concatString=firstString + " " + secondString;
             	System.out.println("Concatenated String:"+concatString);
            	sc.close();
	}
}
   
