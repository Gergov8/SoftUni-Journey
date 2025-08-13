package JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.SayHello_03;

public class European extends BasePerson {
    private String name;

    public European(String name) {
        super(name);
    }

    @Override
    public String sayHello() {
        return "Hello";
    }
}
