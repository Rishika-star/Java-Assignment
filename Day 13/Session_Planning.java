import java.util.Scanner;

class TrainerSession {
    String trainerName;
    String topic;
    int durationMonths;

    TrainerSession(String trainerName, String topic) {

        this(trainerName, topic, 1); 
    }

    TrainerSession(String trainerName, String topic, int durationMonths) {
        this.trainerName = trainerName;
        this.topic = topic;
        this.durationMonths = durationMonths;
    }

    void displaySession() {
        System.out.println("\n--- SESSION PLANNER ---");
        System.out.println("Trainer Name: " + this.trainerName);
        System.out.println("Topic       : " + this.topic);
        System.out.println("Duration    : " + this.durationMonths + " Month(s)");
        System.out.println("-----------------------");
    }
}

public class Session_Planning {
    public static void main(String[] args) {
        System.out.println("=== TRAINER SESSION PLANNER ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Trainer Name: ");
        String trainer = sc.nextLine();

        System.out.print("Enter Topic: ");
        String topic = sc.nextLine();

        System.out.print("Enter Duration (Enter 0 for Default): ");
        int duration = sc.nextInt();

        TrainerSession session;
        if (duration == 0) {
            session = new TrainerSession(trainer, topic); 
        } else {
            session = new TrainerSession(trainer, topic, duration); 
        }

        session.displaySession();
        sc.close();
    }
}
