package softuni.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import softuni.exam.models.entity.Mountain;

import java.util.List;

@Repository
public interface MountainRepository extends JpaRepository<Mountain, Long> {
    boolean existsByName(String name);

    @Query("select m from Mountain as m where m.hardToReach = :hardToReach and m.elevation > :elevation order by m.elevation desc")
    List<Mountain> findExportable(boolean hardToReach, Integer elevation);
}
