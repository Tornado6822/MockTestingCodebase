public class AuthenticationService {
    private UserRepository userRepo;

    public AuthenticationService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public boolean authenticate(String username, String password) {
        return userRepo.authenticateUser(username, password);
    }

    public boolean findUser(String username) {
        return userRepo.findUser(username);
    }

    public double getLoginAttempts(String username) {
        return userRepo.loginAttempts(username);
    }

    public boolean register(String username, String password) {
        return userRepo.register(username, password);
    }


}
