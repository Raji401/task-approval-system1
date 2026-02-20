public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}



public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByCreatedBy(String username);

    @Query("SELECT t.status, COUNT(t) FROM Task t GROUP BY t.status")
    List<Object[]> countByStatus();

    @Query("SELECT DATE(t.createdAt), COUNT(t) FROM Task t GROUP BY DATE(t.createdAt)")
    List<Object[]> dailyCount();
}