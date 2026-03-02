public class Admin implements IPerson {
    
    private String adminId;
    private String fullName;
    private String username;
    private String password;
    private String role;

    public Admin(String adminId, String fullName, String username, String password) {
        this.adminId = adminId;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.role = "Admin";
    }

    @Override
    public String getId() { return adminId; }

    @Override
    public String getUsername() { return username; }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getFullName() { return fullName; }

    @Override
    public String getRole() { return role; }

    @Override
    public boolean can(String action) {
        // Admin can do everything
        return true;
    }

    @Override
    public String toString() {
        return "Admin id=" + adminId + " name=" + fullName + " username=" + username + " role=" + role;
    }
}