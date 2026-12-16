import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        //System.out.println("placement eligibility decision engine");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        System.out.println("Candidate : " + name);
        System.out.println("Percentage : " + percentage);
        System.err.println("Backlogs : " + backlogs);
        System.err.println("Graduation Year : " + graduationYear);
    }
}