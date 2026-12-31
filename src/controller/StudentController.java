package controller;

import model.Student;
import service.StudentService;
import java.util.List;

public class StudentController {
    public static int addStudent(int id, String first, String last, int age, String course, String email){
        return StudentService.addStudent(id, first, last, age, course, email);
    }
    public static List<Student> displayStudent(){
        return StudentService.displayStudent();
    }
    public static Student searchStudent(int id){
        return  StudentService.searchStudent(id);
    }
    public static int updateStudent(int id,String email){
        return StudentService.updateEmail(id,email);
    }
    public static int deleteStudent(int id){
        return
                StudentService.deleteStudent(id);
    }
}
