package sofuni.exam.models.dto;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import org.hibernate.validator.constraints.Length;
import sofuni.exam.models.entity.Discoverer;
import sofuni.exam.models.entity.Planet;

import java.time.LocalDate;

@XmlAccessorType(XmlAccessType.FIELD)
public class MoonDto {

    @XmlElement(name = "discovered")
    @NotNull
    private String discovered;

    @XmlElement(name = "distance_from_planet")
    private Integer distanceFromPlanet;

    @XmlElement(name = "name")
    @NotNull
    @Length(min = 2, max = 10)
    private String name;

    @XmlElement(name = "radius")
    @NotNull
    @Positive
    private Double radius;

    @XmlElement(name = "planet_id")
    @NotNull
    private Long planet;

    @XmlElement(name = "discoverer_id")
    @NotNull
    private Long discoverer;

    public String getDiscovered() {
        return discovered;
    }

    public void setDiscovered(String discovered) {
        this.discovered = discovered;
    }

    public Integer getDistanceFromPlanet() {
        return distanceFromPlanet;
    }

    public void setDistanceFromPlanet(Integer distanceFromPlanet) {
        this.distanceFromPlanet = distanceFromPlanet;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getRadius() {
        return radius;
    }

    public void setRadius(Double radius) {
        this.radius = radius;
    }

    public Long getPlanet() {
        return planet;
    }

    public void setPlanet(Long planet) {
        this.planet = planet;
    }

    public Long getDiscoverer() {
        return discoverer;
    }

    public void setDiscoverer(Long discoverer) {
        this.discoverer = discoverer;
    }
}
