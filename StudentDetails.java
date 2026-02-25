import java.util.Scanner;
class StudentDetails
{
   public static void main(String args[])
{
    String name;
    int marks[];
    int total=0;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enternyour name:");
    name=sc.nextLine();
System.out.println("Name="+name);
system.out.println("Enter 5 subject marks:");
for(int i=0;i<5;i++) 
{
   mark=sc.nextInt();
   total+=mark;
}
  double average=total/5;
   System.out.println("STUDENT RESULT");
   System.out.println("-----------------------");
   System.out.println("Student Name:"+name);
}
   System.out.println("Student Total:"+total);
   System.out.println("Student Average:"+average);
   System.out.println("Student Result:");

}
