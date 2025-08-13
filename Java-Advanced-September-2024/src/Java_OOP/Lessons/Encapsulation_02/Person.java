package JAVA_OOP.LESSONS.Encapsulation_02;

public class Person {

    // 1. Полета - private
    private String firstName;
    private String lastName;
    private int age;
    private double salary;

    // Names must be at least 3 symbols
    // Age must not be zero or negative
    // Salary can't be less than 460.0
    // 2. Конструктор
    public Person(String firstName, String lastName, int age, double salary) {


        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.salary = salary;
    }

    // 3. Методи

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 460.0) {
            throw new IllegalArgumentException("Salary cannot be less than 460 leva");
        }
        this.salary = salary;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public void setFirstName(String firstName) {
        if (firstName.length() < 3) {
            throw new IllegalArgumentException("First name cannot be less than 3 symbols");
        }
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName.length() < 3) {
            throw new IllegalArgumentException("Last name cannot be less than 3 symbols");
        }
        this.lastName = lastName;
    }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("Age cannot be zero or negative integer");
        }
        this.age = age;
    }

    // increaseSalary(double bonus)
    public void increaseSalary(double bonus) {
        if (this.age < 30) {
            this.salary += this.salary * (bonus / 200);
        } else {
            this.salary += this.salary * (bonus / 100);
        }
    }

    // toString() - override

    @Override
    public String toString() {
        return String.format("%s %s gets %f leva.", this.firstName, this.lastName, this.age);
    }
}
