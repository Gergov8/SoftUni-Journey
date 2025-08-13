package JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.SayHello_03;

public class Bulgarian extends BasePerson {
    private String name;

    public Bulgarian(String name) {
        super(name);
    }

    @Override
    public String sayHello() {
        return "Здравей";
    }
}
