package StudentPerformance.Performance.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import StudentPerformance.Performance.modles.Performance;

@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Integer> {
}


