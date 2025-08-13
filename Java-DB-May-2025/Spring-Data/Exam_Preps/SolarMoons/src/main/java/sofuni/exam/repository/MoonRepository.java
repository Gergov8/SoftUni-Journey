package sofuni.exam.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sofuni.exam.models.entity.Moon;
import sofuni.exam.models.enums.Type;

import java.util.List;

//ToDo:
@Repository
public interface MoonRepository extends JpaRepository<Moon, Long> {
    @Query("select m from Moon as m where m.planet.type = :planetType and  m.radius between :minRadius and :maxRadius order by m.name asc")
    List<Moon> findExportable(Type planetType,Double minRadius, Double maxRadius);
}
