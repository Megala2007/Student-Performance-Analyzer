package StudentPerformance.Performance.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import StudentPerformance.Performance.modles.Performance; // Corrected Import
import StudentPerformance.Performance.Repository.PerformanceRepository;

@Service
public class PerformanceService {
    private final PerformanceRepository repository;

    public PerformanceService(PerformanceRepository repository) {
        this.repository = repository;
    }

    public List<Performance> getAll() {
        return repository.findAll();
    }

    public Performance save(Performance p) {
        if (p.getMarks() != null) {
            if (p.getMarks() >= 90) p.setGrade("A+");
            else if (p.getMarks() >= 75) p.setGrade("A");
            else if (p.getMarks() >= 50) p.setGrade("B");
            else p.setGrade("F");
        }
        return repository.save(p);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
