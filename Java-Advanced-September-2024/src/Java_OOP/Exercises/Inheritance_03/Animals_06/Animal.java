package JAVA_OOP.EXERCISE.Inheritance_03.Animals_06;

public class Animal {
    private String name;
    private int age;
    private String gender;

    public Animal(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid input!");
        }
        return name;
    }

    public int getAge() {
        if (age < 0) {
            throw new IllegalArgumentException("Invalid input!");
        }
        return age;
    }

    public String getGender() {
        if (gender == null || gender.isBlank()) {
            throw new IllegalArgumentException("Invalid input!");
        }
        return gender;
    }
    public String produceSound() {
        return null;
    }
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append(this.getClass().getSimpleName()).append(System.lineSeparator());
        sb.append(getName()).append(" ").append(getAge()).append(" ").append(getGender()).append(System.lineSeparator());
        sb.append(produceSound());

        return sb.toString();
    }
}
