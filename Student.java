public class Student {
    private int studentId;
    private String firstname;
    private String lastname;
    private int age;
    private String course;
    private String email;

    public Student(int studentId, String firstname, String lastname, int age, String course, String email) {
        this.studentId = studentId;
        this.firstname = firstname;
        this.lastname = lastname;
        this.age = age;
        this.course = course;
        this.email = email;
    }

    public int getstudentId() {
        return studentId;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public String getEmail() {
        return email;
    }

    public void setstudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "StudentId:" + studentId +
                "\nFirst_Name:" + firstname +
                "\nLast_Name:" + lastname +
                "\nAge:" + age +
                "\nCourse:" + course +
                "\nEmail:" + email;
    }
}