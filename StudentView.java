import java.sql.*;
import java.util.Scanner;
public class StudentView {
    private static final int OPTION_ADD=1;
    private static final int OPTION_DISPLAY_ALL=2;
    private static final int OPTION_SEARCH_BY_ID=3;
    private static final int OPTION_UPDATE_EMAIL=4;
    private static final int OPTION_DELETE=5;
    private static final int OPTION_EXIT=6;
    static Scanner  sc = new Scanner(System.in);
    public static void displayMenu() {
        Scanner sc = new Scanner (System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n====Student Management System====");
            System.out.println("1.Add student");
            System.out.println("2.Display all students");
            System.out.println("3.Search student by Id");
            System.out.println("4.Update student email");
            System.out.println("5.Delete student");
            System.out.println("6.Exit");
            int choice = readIntInRange(sc,"Enter your choice(1-6):",OPTION_ADD,OPTION_EXIT);

            switch (choice) {
                case OPTION_ADD:
                    addStudent();
                    break;
                case OPTION_DISPLAY_ALL:
                    displayStudent();
                    break;
                case OPTION_SEARCH_BY_ID:
                    searchStudent();
                    break;
                case OPTION_UPDATE_EMAIL:
                    updateStudentEmail();
                    break;
                case OPTION_DELETE:
                    deleteStudent();
                    break;
                case OPTION_EXIT:
                    System.out.println("Exiting Student Management System.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.Please try again.");
                    break;
            }
        }
    }
    private static int readIntInRange(Scanner sc,String message,int min,int max){
        while (true) {
            int value = readAnyInt(sc, message);
            if(value>= min && value <= max) {
                return value;
            }
            System.out.println("Please enter a number between"  + min+  "and"  +max+".");
        }
    }
    private static  int readAnyInt(Scanner sc,String message){
        while(true){
            System.out.println(message);
            if(sc.hasNextInt()){
                int value = sc.nextInt();
                sc.nextLine();
                return  value;
            }else{
                System.out.println("Inavlid Input.Please enter a valid integer.");
                sc.nextLine();
            }
        }
    }
    private static int getValidId() {
        while (true) {
            int id = 0;
            if (sc.hasNextInt()) {
                id = sc.nextInt();
                sc.nextLine();
                if (id > 0) {
                    return id;
                } else {
                    System.out.println("Id must be positive number.");
                }
            } else {
                System.out.println("Invalid input.Please enter numbers only.");
                sc.next();
            }
        }
    }
    private static int getValidAge() {
        while(true) {
            int age =0;
            if (sc.hasNextInt()) {
                age = sc.nextInt();
                sc.nextLine();
                if(age>=1 && age<=100){
                    return age;
                }else{
                    System.out.println("Please enter a valid positive age (1 to 100).");
                }
            }else{
                System.out.println("Invalid input.Please enter numbers only.");
                sc.next();
            }
        }
    }
    private static String getValidName(String message) {
        while (true){
            System.out.println(message);
            String input =sc.nextLine().trim();
            if(input.isEmpty()){
                System.out.println("This field cannot be empty.Please enter a input.");
            }else if  (!input.matches("^[A-Za-z]+$")){
                System.out.println("Invalid input.Please enter letters only.");
            }else{
                return input;
            }
        }
    }
    private static String getValidEmail() {
        while(true) {
            String email = sc.nextLine();
            if(email.matches("[A-Za-z0-9._-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}")){
                return email;
            }else{
                System.out.println("Invalid email format. Please enter a valid address like name@example.com.");
            }
        }
    }
    private static void addStudent() {
        System.out.println("Enter Student Id:");
        int id = getValidId();
        String first = getValidName("Enter First Name:");
        String last = getValidName("Enter Last Name:");
        System.out.println("Enter Age:");
        int age = getValidAge();
        String course = getValidName("Enter Course");
        System.out.println("Email:");
        String Email =getValidEmail();

        int rows = StudentController.addStudent(id, first, last, age, course, Email);
        if (rows > 0) {
            System.out.println("Student record added successfully.");
        } else {
            System.out.println("Failed to add record");
        }
    }
     private static void displayStudent(){
        try (ResultSet rs = StudentController.displayStudent()){
            boolean hasrows = false;
            while (rs.next()) {
                hasrows = true;
                System.out.println("Student_Id:"+rs.getInt("student_id"));
                System.out.println("FirstName:"+rs.getString("first_name"));
                System.out.println("Lastname:"+rs.getString("last_name"));
                System.out.println("Age:"+rs.getInt("age"));
                System.out.println("Course:"+rs.getString("course"));
                System.out.println("Email:"+rs.getString("email"));
                System.out.println("-------------------------------------");
        }if (!hasrows) {
                System.out.println("No student records found in the database.");
            }
        }catch (SQLException e){
            System.out.println("Error retrieving students" + e.getMessage());
        }
     }
     private static void searchStudent(){
        System.out.println("Enter Student Id to search:");
        int id = getValidId();
         try (ResultSet rs = StudentController.searchStudent(id)){
             if(rs.next()){
                 System.out.println("Student_Id:"+rs.getInt("student_id"));
                 System.out.println("FirstName:"+rs.getString("first_name"));
                 System.out.println("Lastname:"+rs.getString("last_name"));
                 System.out.println("Age:"+rs.getInt("age"));
                 System.out.println("Course:"+rs.getString("course"));
                 System.out.println("Email:"+rs.getString("email"));
                 System.out.println("-------------------------------------");
             }else{
                 System.out.println("Student not found!");
             }
         } catch (SQLException e) {
             System.out.println("Error searching student"+e.getMessage());
         }
     }
     private static void updateStudentEmail(){
        System.out.println("Enter Student Id:");
        int id = getValidId();
        System.out.println("Enter New Email:");
        String email = getValidEmail();

        int rows=StudentController.updateStudent(id,email);
         if (rows > 0) {
             System.out.println("Email updated successfully.");
         } else {
             System.out.println("Student id not found.");
         }
     }
     private static void deleteStudent(){
         System.out.println("Enter Student Id:");
         int id = getValidId();
         int rows=StudentController.deleteStudent(id);
         if (rows > 0) {
             System.out.println("Student Id deleted successfully.");
         } else {
             System.out.println("Student id not found.");
         }
     }
}