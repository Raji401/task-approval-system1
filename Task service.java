@Service
public class TaskService {

    @Autowired
    TaskRepository repo;

    public Task createTask(Task task, String username) {
        task.setTaskNumber("TASK-" + System.currentTimeMillis());
        task.setStatus(Task.Status.CREATED);
        task.setCreatedBy(username);
        task.setCreatedAt(LocalDateTime.now());
        return repo.save(task);
    }

    public Task approve(Long id) {
        Task task = repo.findById(id).orElseThrow();
        task.setStatus(Task.Status.APPROVED);
        return repo.save(task);
    }

    public Task reject(Long id) {
        Task task = repo.findById(id).orElseThrow();
        task.setStatus(Task.Status.REJECTED);
        return repo.save(task);
    }
}