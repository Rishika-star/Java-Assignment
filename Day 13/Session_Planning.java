import java.util.Scanner;

class Session {
    String topic;
    int duration; 
    String trainer;
    String room;

    Session(String topic, int duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

    Session(String topic, int duration) {

        this(topic, duration, "Not Assigned", "TBD"); 
    }

    Session(String topic) {
        this(topic, 1, "Not Assigned", "TBD"); 
    }

    void displaySessionDetails(String constructorType) {
        System.out.println("\n--- SESSION DETAILS (" + constructorType + ") ---");
        System.out.println("Topic         : " + this.topic);
        System.out.println("Duration      : " + this.duration + " Hours");
        System.out.println("Trainer Name  : " + this.trainer);
        System.out.println("Room Location : " + this.room);
        System.out.println("------------------------------------------------");
    }
}

public class Session_Manager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== TRAINING SESSION CREATOR ===");

        System.out.print("Enter Session Topic: ");
        String topic = sc.nextLine();

        System.out.print("Enter Duration (in hours): ");
        int duration = sc.nextInt();
        while (duration <= 0) {
            System.out.print("Invalid duration! Enter 1 or more hours: ");
            duration = sc.nextInt();
        }
        sc.nextLine(); 

        System.out.print("Enter Trainer Name: ");
        String trainer = sc.nextLine();

        System.out.print("Enter Room Name/Number: ");
        String room = sc.nextLine();

        Session session1 = new Session(topic, duration, trainer, room);

        Session session2 = new Session(topic, duration);

        Session session3 = new Session(topic);

        System.out.println("\n======= GENERATING REPORTS =======");
        session1.displaySessionDetails("Complete Details Constructor");
        session2.displaySessionDetails("Topic & Duration Constructor");
        session3.displaySessionDetails("Topic Only Constructor");

        sc.close();
    }
}
