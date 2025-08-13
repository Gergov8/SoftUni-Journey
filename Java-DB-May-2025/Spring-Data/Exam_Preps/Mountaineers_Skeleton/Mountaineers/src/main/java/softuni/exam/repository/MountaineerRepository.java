package softuni.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import softuni.exam.models.entity.Mountaineers;

@Repository
public interface MountaineerRepository extends JpaRepository<Mountaineers,Long> {
    boolean existsByFirstNameAndLastName(String firstName, String lastName);
}
