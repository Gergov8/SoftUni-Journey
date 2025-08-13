package sofuni.exam.models.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "moons")
public class Moon extends BaseEntity {

    @Column(name = "discovered", nullable = false)
    private LocalDate discovered;

    @Column(name = "distance_from_planet")
    private Integer distanceFromPlanet;

    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @Column(name = "radius", nullable = false)
    private Double radius;

    @ManyToOne(optional = false)
    @JoinColumn(name = "planet_id")
    private Planet planet;

    @ManyToOne(optional = false)
    @JoinColumn(name = "discoverer_id")
    private Discoverer discoverer;

    public Double getRadius() {
        return radius;
    }

    public void setRadius(Double radius) {
        this.radius = radius;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDistanceFromPlanet() {
        return distanceFromPlanet;
    }

    public void setDistanceFromPlanet(Integer distanceFromPlanet) {
        this.distanceFromPlanet = distanceFromPlanet;
    }

    public LocalDate getDiscovered() {
        return discovered;
    }

    public void setDiscovered(LocalDate discovered) {
        this.discovered = discovered;
    }

    public Planet getPlanet() {
        return planet;
    }

    public void setPlanet(Planet planet) {
        this.planet = planet;
    }

    public Discoverer getDiscoverer() {
        return discoverer;
    }

    public void setDiscoverer(Discoverer discoverer) {
        this.discoverer = discoverer;
    }
}
