package bg.softuni.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.Set;


@Entity
@Table(name = "batches")
public class ProductionBatch extends BaseEntity {
    @Column(name = "date")
    private LocalDateTime date;

    @OneToMany(mappedBy = "batch")
    private Set<Shampoo> shampoo;

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
