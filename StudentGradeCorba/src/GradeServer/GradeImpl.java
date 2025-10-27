package GradeServer;

import GradeModule.Grade;
import GradeModule.GradePOA;
import java.util.Random;

public class GradeImpl extends GradePOA {
    private Random random = new Random();

    @Override
    public double getStudentGrade(int StudentID, String SubjectName) {
        double grade = random.nextDouble() * 10;
        System.out.println("Note " + StudentID + " en " + SubjectName + ": " + String.format("%.2f", grade));
        return grade;
    }
}