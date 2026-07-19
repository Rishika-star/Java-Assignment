import java.util.Scanner;
public class Emp_Salary{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Employee Name: ");
        String name=sc.next();
        System.out.println("Enter Basic Salary:  ");
        int basic=sc.nextInt();
        //HRA AND DA
        double HRA=basic*0.20;
        double DA=basic*0.10;

        //GROSS
        double gross=HRA+DA+basic;

        //DEDUCTION(TAX-5%)
        double tax=gross*0.05;

        //NET SALARY
        double net_salary=gross-tax;

      System.out.println("-------EMPLOYEMENT SALARY SLIP-------");
      System.out.println("Employee Name:     "+name);
      System.out.println("Basic Salary:      "+basic);
      System.out.printf("HRA:               %.2f\n",HRA);
      System.out.printf("DA:                %.2f\n",DA);
      System.out.printf("Gross Salary:      %.2f:\n", gross);
      System.out.printf("Tax Applied:       %.2f:\n",tax);
      System.out.printf("Net Salary:        %.2f:\n",net_salary);
      
      

    }
}