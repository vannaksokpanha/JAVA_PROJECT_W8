public class Student implements IPerson {
    
    private String studentId;
    private String fullName;
    private String username;
    private String password;
    private String major;
    private String role;
    private IPerson createdBy;

    public Student(String studentId, String fullName, String username, 
                   String password, String major, IPerson createdBy) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.major = major;
        this.role = "Student";
        this.createdBy = createdBy;
    }

    @Override
    public String getId() { return studentId; }

    @Override
    public String getUsername() { return username; }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getFullName() { return fullName; }

    @Override
    public String getRole() { return role; }

    public String getMajor() { return major; }
    
    public String getStudentId() { return studentId; }
    
    public IPerson getCreatedBy() { return createdBy; }

    @Override
    public boolean can(String action) {
        if (action == null) return false;
        
        // Students can only view their own things
        return action.equals(School.VIEW_COURSES) ||
               action.equals(School.VIEW_OWN_ENROLLMENTS) ||
               action.equals(School.VIEW_OWN_GRADES);
    }

    @Override
    public String toString() {
        String creator = (createdBy == null) ? "System" : createdBy.getFullName();
        return "Student id=" + studentId + " name=" + fullName + 
               " major=" + major + " role=" + role + " createdBy=" + creator;
    }
}