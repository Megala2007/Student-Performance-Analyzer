package StudentPerformance.Performance.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import StudentPerformance.Performance.modles.Performance; // Added this Import
import StudentPerformance.Performance.Service.PerformanceService;

@RestController
@RequestMapping("/api/performance")
@CrossOrigin(origins = "*")
public class PerformanceController {
    private final PerformanceService service;

    public PerformanceController(PerformanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<Performance> getDetails() {
        return service.getAll();
    }

    @PostMapping("/add")
    public Performance add(@RequestBody Performance p) {
        return service.save(p);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
