package NORMAL_ADVANCED.EXERCISES.DefiningClasses_06.OpinionPoll_01;

public class PeopleData {
    private String name;
    private int age;

    public PeopleData(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("%s - %d", this.name, this.age);
    }
}
