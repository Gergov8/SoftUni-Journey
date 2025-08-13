package softuni.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import softuni.exam.models.Dealer;

@Repository
public interface DealerRepository extends JpaRepository<Dealer, Long> {
}
