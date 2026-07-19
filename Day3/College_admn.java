import java.util.Scanner;
public class College_admn{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Student Name:");
        String name=sc.nextLine();
        System.out.println("Enter Age:");
        int age=sc.nextInt();
        System.out.println("Enter Stream:");
        String stream=sc.next();
        System.out.printf("Enter percentage:");
        double percentage=sc.nextDouble();

        System.out.println("========COLLEGE ADMISSION PROFILE========");
        System.out.println("Name of student:          \t"+name);
        System.out.println("Age of student:           \t"+age);
        System.out.println("Stream of student:        \t"+stream);
        System.out.printf("Percentage in class 12th:\t%.2f\n",percentage);

    }
}