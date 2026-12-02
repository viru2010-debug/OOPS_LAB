import static java.lang.System.*;
import java.util.Scanner;
class student 
{
    String usn, name;

    student(Scanner sc)
    {
        out.println("Enter your USN: ");
        usn = sc.nextLine();
        out.println("Enter your name: ");
        name = sc.nextLine();
        
    }

    void display()
    {
        out.println("USN: "+usn);
        out.println("Name: "+name);
    }
}

class Main
{
    public static void main (String ar[])
    {
        out.println("Virupaksh | 1BM26CS487-T \n");
        Scanner sc = new Scanner (System.in);
        student s = new student (sc);
        student s1 = new student (sc);
        student s2 = new student (sc);

        out.println("Student details ->");

        s.display();
        s1.display();
        s2.display();        

    }
}