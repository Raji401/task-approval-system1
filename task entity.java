@Entity
public class Task {

    @Id
    @GeneratedValue
    private Long id;

    private String taskNumber;
    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String createdBy;
    private LocalDateTime createdAt;

    public enum Status {
        CREATED, APPROVED, REJECTED
    }
}