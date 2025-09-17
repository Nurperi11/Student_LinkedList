package task2.models;

import java.time.LocalDate;
import java.util.Comparator;

public class Student{
    private Long id;
    private String fullName;
    private String email;
    private LocalDate yearOgBirth;
    private String point;
    private String group;
    public Student(){}
    public Student(Long id, String fullName, String email, LocalDate yearOgBirth, String point, String group) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.yearOgBirth = yearOgBirth;
        this.point = point;
        this.group = group;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getYearOgBirth() {
        return yearOgBirth;
    }

    public void setYearOgBirth(LocalDate yearOgBirth) {
        this.yearOgBirth = yearOgBirth;
    }

    public String getPoint() {
        return point;
    }

    public void setPoint(String point) {
        this.point = point;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }
    public static Comparator<Student> comparatorName = new Comparator<Student>() {
        @Override
        public int compare(Student o1, Student o2) {
            return o1.fullName.compareToIgnoreCase(o2.fullName);
        }
    };
    public static Comparator<Student> comparatorGroup = new Comparator<Student>() {
        @Override
        public int compare(Student o1, Student o2) {
            return o1.group.compareTo(o2.group);
        }
    };
    @Override
    public String toString() {
        return "\nStudent{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", yearOgBirth=" + yearOgBirth.getYear() +
                ", point=" + point +
                ", group='" + group + '\'' +
                '}';
    }
}
