package JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.SayHello_03;

public class Chinese extends BasePerson {
    private String name;

    public Chinese(String name) {
        super(name);
    }

    @Override
    public String sayHello() {
        return "Djydjybydjy";
    }
}
