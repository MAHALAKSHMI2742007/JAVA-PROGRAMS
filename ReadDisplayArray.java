import java.util.Scanner;
class ReadDisplayArray
{
 public static void main(String args[])
{
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter the No.of limit:");
  int n=sc.nextInt();
  int[] arr=new int[n];
  System.out.println("Enter the No.of limit:");

 for(int i=0;i<n;i++)
{
 arr[i]=sc.nextInt();
}

System.out.println("Display the Array Elements:");
for(int i=0;i<n;i++)
{
 System.out.println("elements"+(i+1+arr[i]));
}
sc.close();
}
}