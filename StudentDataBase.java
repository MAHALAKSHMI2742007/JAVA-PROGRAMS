import java.util.Scanner;

class StudentDataBase
{
    public static void main(String[] args)
    {
        String name;
        int marks[] = new int[5];
        int total = 0;
        int i;
        double average;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        name = sc.nextLine();

        System.out.println("Enter 5 subject marks:");
        for(i = 0; i < 5; i++)
        {
            System.out.print("Subject " + (i + 1) + " : ");
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }

        average = total / 5.0;

        System.out.println("-----STUDENT RESULT-----");
        System.out.println("Name = " + name);
        System.out.println("Total = " + total);
        System.out.println("Student Average = " + average);

        if(average >= 75)
            System.out.println("Student Grade = A");
        else if(average >= 60)
            System.out.println("Student Grade = C");
        else
            System.out.println("Student Grade = D");

        if(average >= 40)
            System.out.println("PASS");
        else
            System.out.println("FAIL");
    }
}