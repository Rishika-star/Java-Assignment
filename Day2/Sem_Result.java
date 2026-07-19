import java.util.Scanner;
public class Sem_Result{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Marks of subject1: ");
        int sub1=sc.nextInt();
        System.out.println("Enter Marks of subject2: ");
        int sub2=sc.nextInt();
        System.out.println("Enter Marks of subject3: ");
        int sub3=sc.nextInt();
        System.out.println("Enter Marks of subject4: ");
        int sub4=sc.nextInt();
        System.out.println("Enter Marks of subject5: ");
        int sub5=sc.nextInt();
        int total=sub1+sub2+sub3+sub4+sub5;
        double percentage=total/5.0;

        //CGPA CALCULATION
        double cgpa=percentage/9.5;
        if(cgpa>10.0){
            cgpa=10.0;
        }
     if(sub1>=33 && sub2>=33 && sub3>=33 && sub4>=33 && sub5>=33){
        System.out.println("Status:   PASSED");
     
     if(cgpa>=9.0){
        System.out.println("Grade:    O");
     }

     if(cgpa>=8.0){
        System.out.println("Grade     A+");
     }

     if(cgpa>=7.0){
        System.out.println("Grade     A");
     }
      if(cgpa>=6.0){
        System.out.println("Grade     B+");
     }
    
     if(cgpa>=5.0){
        System.out.println("Grade     B");
     }
    
    else{
        System.out.println("Grade     C");
    }
}
else{
    System.out.println("Grade     F(Fail)");    
}
        System.out.println("\n--- FINAL SEMESTER RESULT ---");
        System.out.println("Total Marks: " + total + " / 500");
        System.out.printf("Percentage:  %.2f%%\n",percentage);
        System.out.printf("CGPA:        %.2f/10.0\n", cgpa  );
        sc.close();
    }
}