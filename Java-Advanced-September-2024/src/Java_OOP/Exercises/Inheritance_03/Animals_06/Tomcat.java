package JAVA_OOP.EXERCISE.Inheritance_03.Animals_06;

public class Tomcat extends Cat {

    private static final String TOMCAT_GENDER = "Male";

    public Tomcat(String name, int age) {
        super(name, age, TOMCAT_GENDER);
    }
    public String produceSound() {
        return "MEOW";
    }
}
