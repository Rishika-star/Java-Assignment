import java.util.Scanner;
public class Scholarship_decision{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Student Name:");
        String name=sc.next();
        System.out.println("Enter Marks:");
        int marks=sc.nextInt();
        System.out.println("-------STUDENT GRADE AND SCHOLARSHIP DECISION-------");
        System.out.println("Student Name:"+name);
        System.out.println("Marks:"+marks);
        
        if(marks>=90){
            System.out.println("Grade : A");
            System.out.println("Scholarship Granted");
        }
        else if(marks<90 && marks>=75){
            System.out.println("Grade : B");
            System.out.println("Scholarship Not Granted");

        }
        else if(marks<75){
            System.out.println("Grade : C");
            System.out.println("Scholarship Not Granted");


        }

        
        
    }
}