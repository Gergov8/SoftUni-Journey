package NORMAL_ADVANCED.EXERCISES.DefiningClasses_06.Google_07;

public class Company {
    private String name;
    private String department;
    private double salary;

    public Company(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {

        return String.format("%s %s %.2f", this.name, this.department, this.salary);
    }
}
