package task2.db;

public class GenerateID {
    public static Long studentId = 1L;
    public static Long genStudentId(){ return studentId++; }
}
