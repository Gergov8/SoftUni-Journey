package softuni.exam.models.entity;

import jakarta.persistence.*;
import softuni.exam.models.entity.enums.ElevationCategory;

@Entity
@Table(name = "mountains")
public class Mountain extends BaseEntity {

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "elevation", nullable = false)
    private Integer elevation;

    @Column(name = "elevation_category")
    @Enumerated(EnumType.STRING)
    private ElevationCategory elevationCategory;

    @Column(name = "hard_to_reach", nullable = false)
    private boolean hardToReach;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getElevation() {
        return elevation;
    }

    public void setElevation(Integer elevation) {
        this.elevation = elevation;
    }

    public ElevationCategory getElevationCategory() {
        return elevationCategory;
    }

    public void setElevationCategory(ElevationCategory elevationCategory) {
        this.elevationCategory = elevationCategory;
    }

    public boolean isHardToReach() {
        return hardToReach;
    }

    public void setHardToReach(boolean hardToReach) {
        this.hardToReach = hardToReach;
    }

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }
}
