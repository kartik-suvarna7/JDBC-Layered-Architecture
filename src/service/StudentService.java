package service;
import dao.StudentDao;
import model.Student;

import java.util.List;
import java.sql.SQLException;
public class StudentService {
    private static void validId(int id) {
        if (id > 0) {
            return;
        }else{
            throw new IllegalArgumentException("Student ID must be positive.");
        }
    }
    private static void validAge(int age) {
        if(age>=1 && age<=100){
            return;
        }else{
            throw new IllegalArgumentException("Student ID must be positive.");
        }
    }
    private static void validName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
    }

    private static void validEmail(String email) {
        if (email == null ||!email.matches("[A-Za-z0-9._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}")) {
            throw new IllegalArgumentException("Invalid email format.");
        }
    }
    public static int addStudent(int id, String first, String last, int age, String course, String email) {
        validId(id);
        validName(first);
        validName(last);
        validAge(age);
        validName(course);
        validEmail(email);

        return StudentDao.addStudent(id,first,last,age,course,email);
    }
    public static List<Student>  displayStudent(){
        return StudentDao.displayStudent();
    }
    public static Student searchStudent(int id){
        validId(id);
        return StudentDao.searchStudent(id);
    }
    public static int updateEmail(int id,String email){
        validId(id);
        validEmail(email);
        return StudentDao.updateStudentEmail(id,email);
    }
    public static int deleteStudent(int id){
        validId(id);
        return StudentDao.deleteStudent(id);
    }
}
