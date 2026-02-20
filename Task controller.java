@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    TaskService service;

    @Autowired
    TaskRepository repo;

    @PostMapping
    public Task create(@RequestBody Task task, Authentication auth) {
        return service.createTask(task, auth.getName());
    }

    @GetMapping
    public List<Task> getTasks(Authentication auth) {
        return repo.findByCreatedBy(auth.getName());
    }

    @PutMapping("/{id}/approve")
    public Task approve(@PathVariable Long id) {
        return service.approve(id);
    }

    @PutMapping("/{id}/reject")
    public Task reject(@PathVariable Long id) {
        return service.reject(id);
    }
}