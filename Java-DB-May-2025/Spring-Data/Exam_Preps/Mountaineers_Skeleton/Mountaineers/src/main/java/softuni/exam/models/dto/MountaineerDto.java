package softuni.exam.models.dto;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.*;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import org.hibernate.validator.constraints.Length;
import softuni.exam.models.entity.Mountain;

import java.time.LocalDate;

@XmlAccessorType(XmlAccessType.FIELD)
public class MountaineerDto {

    @XmlElement(name = "first_name")
    @NotNull
    @Length(min = 2, max = 30)
    private String firstName;

    @XmlElement(name = "last_name")
    @NotNull
    @Length(min = 2, max = 30)
    private String lastName;

    @XmlElement(name = "budget")
    @NotNull
    @Positive
    private Double budget;

    @XmlElement(name = "age")
    @NotNull
    @Min(18)
    @Max(80)
    private Integer age;

    @XmlElement(name = "mountaineer_from")
    private String mountaineerFrom;

    @XmlElement(name = "climbing_mountain_id")
    private Long climbingMountain;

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

    public String getMountaineerFrom() {
        return mountaineerFrom;
    }

    public void setMountaineerFrom(String mountaineerFrom) {
        this.mountaineerFrom = mountaineerFrom;
    }

    public Long getClimbingMountain() {
        return climbingMountain;
    }

    public void setClimbingMountain(Long climbingMountain) {
        this.climbingMountain = climbingMountain;
    }
}
