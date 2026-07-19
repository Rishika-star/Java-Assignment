import java.util.Scanner;
public class Training_Feedback{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Attendee Name:");
        String name=sc.next();
        System.out.println("Training Topic:");
        String topic=sc.next();
        System.out.println("Infrastructure Rating:");
        int infra_rating=sc.nextInt();
        System.out.println("Trainer Rating:");
        int trainer_rate=sc.nextInt();
        System.out.println("Material Rating:");
        int material_rate=sc.nextInt();
        System.out.println("Comments:");
        String comment=sc.next();

        System.out.println("***********FEEDBACK SUMMARY***********");
        System.out.println("Attendee Name:      "+name);
        System.out.println("Training Topic:     "+topic);
        System.out.println("Trainer Rating:     "+infra_rating);
        System.out.println("Trainer Rating:     "+trainer_rate);
        System.out.println("Material Rating:    "+material_rate);
        System.out.println("Comments:           "+comment);
    }
}