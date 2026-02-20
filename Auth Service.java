@Service
public class AuthService {

    @Autowired
    UserRepository repo;

    @Autowired
    JwtUtil jwt;

    @Autowired
    PasswordEncoder encoder;

    public void register(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
    }

    public String login(User user) {
        User dbUser = repo.findByUsername(user.getUsername());
        return jwt.generateToken(dbUser.getUsername(), dbUser.getRole().name());
    }
}