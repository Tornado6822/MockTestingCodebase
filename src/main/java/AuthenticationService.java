public class AuthenticationService {
    private UserRepository userRepo;

    public AuthenticationService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public boolean authenticate(String username, String password) {
        return userRepo.authenticateUser(username, password);
    }
}
