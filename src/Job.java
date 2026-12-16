public class Job {
    private String name;
    private String role;
    private double minimumPercentage;
    private int maximumBacklogs;
    private int graduationYear;

    public Job(String name, String role, double minimumPercentage, int maximumBacklogs, int graduationYear) {
        this.name = name;
        this.role = role;
        this.minimumPercentage = minimumPercentage;
        this.maximumBacklogs = maximumBacklogs;
        this.graduationYear = graduationYear;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public double getMinimumPercentage() {
        return minimumPercentage;
    }

    public int getMaximumBacklogs() {
        return maximumBacklogs;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    

    
}
