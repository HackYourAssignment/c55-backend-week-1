import model.Student;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Alice", "HYF-001");
        s1.setGrade(3, 31);
        s1.setGrade(0, 70);
        s1.setGrade(1, 99);
        s1.setGrade(4, 56);
        s1.setGrade(2, 57);

        System.out.println(Arrays.toString(s1.getGrades()));
    }
}

