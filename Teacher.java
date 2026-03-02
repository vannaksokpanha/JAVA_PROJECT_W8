public class Teacher implements IPerson {
    
    private String teacherId;
    private String fullName;
    private String username;
    private String password;
    private String department;
    private String role;

    public Teacher(String teacherId, String fullName, String username, 
                   String password, String department) {
        this.teacherId = teacherId;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.department = department;
        this.role = "Teacher";
    }

    @Override
    public String getId() { return teacherId; }

    @Override
    public String getUsername() { return username; }

    @Override
    public String getPassword() { return password; }

    @Override
    public String getFullName() { return fullName; }

    @Override
    public String getRole() { return role; }

    public String getDepartment() { return department; }

    @Override
    public boolean can(String action) {
        if (action == null) return false;
        
        // Teachers can do these actions
        return action.equals(School.CREATE_STUDENT) ||
               action.equals(School.CREATE_COURSE) ||
               action.equals(School.UPDATE_COURSE) ||
               action.equals(School.SET_COURSE_AVAILABILITY) ||
               action.equals(School.CREATE_ENROLLMENT) ||
               action.equals(School.VIEW_STUDENTS) ||
               action.equals(School.VIEW_COURSES) ||
               action.equals(School.VIEW_ENROLLMENTS) ||
               action.equals(School.VIEW_GRADES) ||
               action.equals(School.GRADE_STUDENT) ||
               action.equals(School.VIEW_TEACHERS);
    }

    @Override
    public String toString() {
        return "Teacher id=" + teacherId + " name=" + fullName + 
               " dept=" + department + " role=" + role;
    }
}