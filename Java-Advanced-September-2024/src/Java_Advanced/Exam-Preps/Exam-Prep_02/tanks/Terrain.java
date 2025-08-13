package NORMAL_ADVANCED.tanks;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Terrain {
    private String type;
    private List<Tank> tanks;
    private int area;

    public Terrain(String type, int area) {
        this.type = type;
        this.area = area;
        this.tanks = new ArrayList<>();
    }

    public String addTank(Tank tank) {

        if (this.tanks.contains(tank)) {
            return "Tank with this brand and model already exists!";
        } else if (this.type.equals("Swamp") && tank.getWeight() > 14000) {
            return String.format("This %s is too heavy for this terrain!", tank.getBrand());
        } else {
            this.tanks.add(tank);
            return String.format("Tank %s %s added.", tank.getBrand(), tank.getModel());
        }

    }

    public boolean removeTank(String brand, String model) {

        return this.tanks.removeIf(tank -> tank.getBrand().equals(brand) && tank.getModel().equals(model));

    }

    public String getTanksByBarrelCaliberMoreThan(int barrelCaliber) {

        StringBuilder result = new StringBuilder();
        for (Tank tank : this.tanks) {
            if (tank.getBarrelCaliber() > barrelCaliber) {
                if (result.length() > 0) {
                    result.append(", ");
                }
                result.append(tank.getBrand());
            }
        }
        if (result.length() == 0) {
            return "There are no NORMAL_ADVANCED.tanks with the specified caliber.";
        }
        return "Tanks with caliber more than " + barrelCaliber + "mm: " + result;
    }

    public Tank getTankByBrandAndModel(String brand, String model) {

        for (Tank tank : this.tanks) {
            if (tank.getBrand().equals(brand) && tank.getModel().equals(model)) {
                return tank;
            }
        }
        return null;
    }

    public String getTheMostArmoredTank() {
        Tank tank = this.tanks.stream().max(Comparator.comparing(Tank::getArmor)).get();
        return String.format("%s %s is the most armored tank with %dmm. armor thickness.", tank.getBrand(), tank.getModel(), tank.getArmor());
    }

    public int getCount() {
        return this.tanks.size();
    }

    public String getStatistics(){

        if (this.tanks.isEmpty()) {
            return String.format("There are no NORMAL_ADVANCED.tanks in the %s.", this.type.toLowerCase());
        }

        StringBuilder stringBuilder = new StringBuilder();
        String firstLine = String.format("Tanks located in the %s:", this.type.toLowerCase());
        stringBuilder.append(firstLine).append(System.lineSeparator());

        for (Tank tank : this.tanks) {
            String tankFormat = String.format("-- %s %s", tank.getBrand(), tank.getModel());
            stringBuilder.append(tankFormat).append(System.lineSeparator());
        }
        return stringBuilder.toString().trim();
    }
}
