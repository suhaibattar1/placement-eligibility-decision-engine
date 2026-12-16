import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        //System.out.println("placement eligibility decision engine");
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear);

        Job job = new Job("Infosys", "Java Developer", 65.0, 0, 2026); 

        boolean percentagePass = candidate.getPercentage() >= job.getMinimumPercentage();

        boolean backlogPass = candidate.getBacklogs() <= job.getMaximumBacklogs();

        boolean yearPass = candidate.getGraduationYear() == job.getGraduationYear();

        boolean eligible = percentagePass && backlogPass && yearPass;

        System.out.println("=============================");
        System.out.println("Placement Eligiblity Result");
        System.out.println("=============================");
        System.out.println();

        System.out.println("Candidate       : " + candidate.getName());
        System.out.println("Company         : " + job.getName());
        System.out.println("Role            : " + job.getRole());
        System.out.println();

        System.out.println("Percentage      : " + (percentagePass ? "PASS" : "FAIL"));
        System.out.println("Backlogs        : " + (backlogPass ? "PASS" : "FAIL"));
        System.out.println("Graduation Year : " + (yearPass ?  "PASS" : "FAIL"));
        System.out.println();

        System.out.println("Final Result    : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("===============================");

        sc.close();
    }
}