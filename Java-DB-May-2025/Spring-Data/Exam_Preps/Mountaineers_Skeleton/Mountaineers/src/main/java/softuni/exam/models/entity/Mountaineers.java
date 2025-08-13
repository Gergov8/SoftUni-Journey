package softuni.exam.models.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "mountaineers")
public class Mountaineers extends BaseEntity {

    @Column(name = "first_name", nullable = false, unique = true)
    private String firstName;

    @Column(name = "last_name", nullable = false, unique = true)
    private String lastName;

    @Column(name = "budget", nullable = false)
    private Double budget;

    @Column(name = "age", nullable = false)
    private Integer age;

    @Column(name = "mountaineer_from")
    private LocalDate mountaineerFrom;

    @ManyToOne
    @JoinColumn(name = "climbing_mountain_id")
    private Mountain climbingMountain;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDate getMountaineerFrom() {
        return mountaineerFrom;
    }

    public void setMountaineerFrom(LocalDate mountaineerFrom) {
        this.mountaineerFrom = mountaineerFrom;
    }

    public Mountain getClimbingMountain() {
        return climbingMountain;
    }

    public void setClimbingMountain(Mountain climbingMountain) {
        this.climbingMountain = climbingMountain;
    }
}
