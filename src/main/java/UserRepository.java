public interface UserRepository {
    public boolean findUser(String username);
    public boolean authenticateUser(String username, String password);
    public double loginAttempts(String username);
    public double register(String username, String password);
    public void serviceUsed();
}
