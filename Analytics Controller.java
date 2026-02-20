@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @Autowired
    TaskRepository repo;

    @GetMapping("/tasks-by-status")
    public List<Object[]> byStatus() {
        return repo.countByStatus();
    }

    @GetMapping("/daily-task-count")
    public List<Object[]> daily() {
        return repo.dailyCount();
    }
}