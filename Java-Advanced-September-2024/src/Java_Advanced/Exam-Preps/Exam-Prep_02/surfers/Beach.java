package NORMAL_ADVANCED.surfers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Beach {
    private String name;
    private  int surfboardsForRent;
    private List<Surfer> surfers;

    public Beach(String name, int surfboardsForRent) {
        this.name = name;
        this.surfboardsForRent = surfboardsForRent;
        this.surfers = new ArrayList<>();
    }
    public String addSurfer(Surfer surfer) {

        if (surfer.getOwnsASurf()) {

            this.surfers.add(surfer);
            return String.format("Surfer %s added.%n", surfer.getName());

        } else if (surfer.getMoney() >= 50) {

                if (surfboardsForRent > 0) {
                    surfer.setMoney(surfer.getMoney() - 50);
                    this.surfers.add(surfer);
                    surfboardsForRent--;
                    return String.format("Surfer %s added.%n", surfer.getName());
                } else {
                    return String.format("There are no free surfboards.");
                }
            } else if (surfer.getMoney() < 50) {
                return String.format("%s has not enough money to rent a surfboard.%n", surfer.getName());
            }
        return "";
        }

    public boolean removeSurfer(String name) {

        if (this.surfers.contains(name)) {
            this.surfers.remove(name);
            return true;
        }

        return false;
    }

    public String getMostExperiencedSurfer() {
        if (this.surfers.isEmpty()) {
            return "There are no NORMAL_ADVANCED.surfers.";
        }

        Surfer surfer = this.surfers.stream().max(Comparator.comparing(Surfer::getExperience)).get();
        return String.format("%s is most experienced surfer with %d years experience.", surfer.getName(), surfer.getExperience());
    }

    public Surfer getSurfer(String name) {
        return this.surfers.stream().filter(surfer -> surfer.getName().equals(name)).findFirst().orElse(null);
    }

    public int getCount() {
        return this.surfers.size();
    }

    public String getSurfersWithPersonalSurfboards() {

        List<Surfer> surfersWithBoard = new ArrayList<>();
        for (Surfer surfer : this.surfers) {
            if (surfer.getOwnsASurf()) {
                surfersWithBoard.add(surfer);
            }
        }

        if (surfersWithBoard.isEmpty()) {
            return "There are no NORMAL_ADVANCED.surfers.";
        }
        StringBuilder result = new StringBuilder("Surfers who have their own surfboards: ");

        for (int i = 0; i < surfersWithBoard.size(); i++) {
            result.append(surfersWithBoard.get(i).getName());
            if (i < surfersWithBoard.size() - 1) {
                result.append(", ");
            }
        }
        return result.toString();
    }
    public String getReport() {
        if (surfers.isEmpty()) {
            return "There are no NORMAL_ADVANCED.surfers on " + name + " beach.";
        }

        StringBuilder report = new StringBuilder("Beach " + this.name + " was visited by the following NORMAL_ADVANCED.surfers:%n");
        for (int i = 0; i < this.surfers.size(); i++) {
            Surfer surfer = this.surfers.get(i);
            report.append((i + 1) + " ").append(surfer.getName()).append(" with ");
            if (surfer.getExperience() == 0)  {
                report.append(surfer.getName() + " with no experience.").append("%n");
            } else if (surfer.getExperience() > 0) {
                report.append(surfer.getExperience() + " years experience.").append("%n");
            }
        }
        return report.toString();
    }

}
