package task2.service.impl;
import task2.db.Database;
import task2.models.Student;
import task2.service.StudentService;

import java.util.Comparator;
import java.util.List;

public class StudentServiceImpl implements StudentService{
    @Override
    public Student addStudents(Student newStudents) {
        Database.studentList.add(newStudents);
        return newStudents;
    }

    @Override
    public List<Student> getAllStudents() {
        return Database.studentList;
    }

    @Override
    public Student getStudentById(Long id) {
        boolean isblock1 = false;
        for(Student s : Database.studentList){
            if (s.getId().equals(id)){
                isblock1 = true;
                return s;
            }
        }
//        if(!isblock1){
//            throw new RuntimeException("Such id " + id + " Student not found!");
//        }
        return null;
    }
    @Override
    public void updateByName(String name, Student newStudent) {
        boolean isblock = false;
        for(Student s : Database.studentList){
            if(s.getFullName().equals(name)){
                isblock = true;
                s.setFullName(newStudent.getFullName());
//                if(!s.getFullName().contains("@")){
//                    throw new RuntimeException("Email must contain '@'!");
//                }
                s.setEmail(newStudent.getEmail());
                s.setYearOgBirth(newStudent.getYearOgBirth());
                s.setPoint(newStudent.getPoint());
                s.setGroup(newStudent.getGroup());
                System.out.println("Success updated!");
            }
        }
        if(!isblock) {
            throw new RuntimeException("Such name " + name + " Student not found!");
        }
    }

    @Override
    public String deleteByName(String name) {
//        boolean isblock2 = false;
//        for(Student s : Database.studentList){
//            if(s.getFullName().equals(name)){
//                //Database.studentList.remove(s);
//                isblock2 = true;
//                Database.studentList.clear();
//                return "Deleted!";
//            }
//        }
//        if(!isblock2){
//            throw new RuntimeException("Such name not found!");
//        }
        boolean delete = Database.studentList.removeIf(s -> s.getFullName().equals(name));
        if(!delete){
            throw new RuntimeException("Such name not found!");
        }
        return "Deleted!";
    }

    @Override
    public void sortByName() {
        //System.out.println(Student.comparatorName);
        Database.studentList.sort(Student.comparatorName);
        Database.studentList.forEach(System.out::println);
    }
    @Override
    public void sortByPoint() {
        Database.studentList.sort(Comparator.comparing(Student::getPoint));
    }

    @Override
    public void sortByGroup() {
        Database.studentList.sort(Student.comparatorGroup);
        Database.studentList.forEach(System.out::println);
        //Database.studentList.sort(Comparator.comparing(Student::getGroup));
    }
}
