package JAVA_OOP.LESSONS.InterfacesAndAbstractions_04.WildFarm_04;

public class Tiger extends Felime {
    public Tiger(String name, String type, Double weight, String livingRegion) {
        super(name, type, weight, livingRegion);
    }

    @Override
    public void makeSound() {
        System.out.println("ROAAR!!!");
    }
}