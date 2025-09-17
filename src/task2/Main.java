package task2;

import task2.db.GenerateID;
import task2.models.Student;
import task2.service.StudentService;
import task2.service.impl.StudentServiceImpl;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentServiceImpl();
        Scanner scStr = new Scanner(System.in);
        Scanner scInt = new Scanner(System.in);
        boolean isRun = true;
        while(isRun){
            while(true){
                try {
                    System.out.println("""
                            \nSelect command:
                            1. Add Students
                            2. Get All Students
                            3. Get Student By(Id)
                            4. Update Student (By Name)
                            5. Delete Student
                            6. Stop Program
                            """);
                    int command = scInt.nextInt();
                    switch (command) {
                        case 1:
                            while (true) {
                                try {
//                                    Student student = new Student();
//                                    student.setId(1L);
//                                    student.setFullName("urt");
//                                    System.out.println("Enter Point");
//                                    Double point = scDb.nextDouble();
//                                    student.setPoint(scDb.nextDouble());
//                                    studentService.addStudents(student);
//                                    System.out.println("studentService.getAllStudents() = " + studentService.getAllStudents());
//                                    System.out.println("student = " + student);

                                    System.out.println("Save Students");
                                    Student student = new Student();
                                    System.out.println("Enter name: ");
                                    String fullName = scStr.nextLine();
                                    if(fullName.isEmpty()){
                                        throw new Exception("Field FullName cannot be empty! Try again!");
                                    }
                                    student.setId(GenerateID.genStudentId());
                                    student.setFullName(fullName);
                                    System.out.println("Enter email: ");
                                    student.setEmail(scStr.nextLine());
                                    System.out.println("Enter year of birth: ");
                                    student.setYearOgBirth(LocalDate.of(scInt.nextInt(), scInt.nextInt(), scInt.nextInt()));
//                                    sc.nextLine();
                                    System.out.println("Enter Point");
                                    student.setPoint(scStr.nextLine());
//                                    sc.nextLine();
                                    System.out.println("Enter Group: ");
                                    student.setGroup(scStr.nextLine());
                                    System.out.println(studentService.addStudents(student));
                                    break;
                                } catch (Exception e){
                                    System.out.println(e.getMessage());
                                }
                            }
                            break;
                        case 2:
                            System.out.println("Get All Students");
                            System.out.println(studentService.getAllStudents());
                            break;
                        case 3:
                            while(true) {
                                try {
                                    System.out.println("Get Student By(Id)");
                                    System.out.println("Enter id Student to find: ");
                                    long id = scInt.nextLong();
                                    if (id <= 0) {
                                        throw new Exception("Id less than 1! Try again!");
                                    }
                                    System.out.println(studentService.getStudentById(id));
                                    break;
                                }catch (Exception e){
                                    System.out.println(e.getMessage());
                                }
                            }break;
                        case 4:
                            System.out.println("Update Student By Mane");
                            Student student = new Student();
                            String name = " ";
                            while(true){
                                try {
                                    System.out.println("Enter name Student to update:  ");
                                    name = scStr.nextLine();
                                    if (name.isEmpty()) {
                                        throw new RuntimeException("You didn't write anything! Try again!");
                                    }
                                    break;
                                }catch (RuntimeException e){
                                    System.out.println(e.getMessage());
                                }
                            }
                            System.out.println("Enter new name: ");
                            student.setFullName(scStr.nextLine());
                            System.out.println("Enter new email: ");
                            String email = scStr.nextLine();
                            if(!email.contains("@")){
                                throw new RuntimeException("Email must contain '@'!");
                            }
                            student.setEmail(email);
                            System.out.println("Enter new date of birth: ");
                            student.setYearOgBirth(LocalDate.of(scInt.nextInt(), scInt.nextInt(), scInt.nextInt()));
                            System.out.println("Enter new point: ");
                            student.setPoint(scStr.nextLine());
                            System.out.println("Enter new Group: ");
                            student.setGroup(scStr.nextLine());
                            studentService.updateByName(name, student);
                            break;
                        case 5:
                            System.out.println("Delete Student By name");
                            System.out.println("Enter name to delete: ");
                            String name1 = scStr.nextLine();
                            System.out.println(studentService.deleteByName(name1));
                            break;
                        case 6: isRun = false;
                            System.out.println("Program stoped!");
                            break;
                        default: throw new Exception("Such command not found!");
                    }
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
                break;
            }
        }
        System.out.println("\nSort By Name: ");
        studentService.sortByName();
        System.out.println("\nSort by Point: ");
        studentService.sortByPoint();
        System.out.println("\nSort by Group: ");
        studentService.sortByGroup();
    }
}