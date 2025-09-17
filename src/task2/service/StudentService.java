package task2.service;

import task2.models.Student;

import java.util.List;

public interface StudentService {
    Student addStudents(Student newStudents);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    void updateByName(String name, Student newStudent);
    String deleteByName(String name);
    void sortByName();
    void sortByPoint();
    void sortByGroup();
}
