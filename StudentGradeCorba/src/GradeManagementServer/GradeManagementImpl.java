package GradeManagementServer;

import GradeManagementModule.GradeManagementPOA;
import GradeManagementModule.SubjectGrade;

import java.util.*;

public class GradeManagementImpl extends GradeManagementPOA {
    private Map<Integer, Map<String, Double>> stu = new HashMap<>();
    private Random r = new Random();

    @Override
    public double getStudentGrade(int StudentID, String SubjectName) {
        stu.putIfAbsent(StudentID, new HashMap<>());
        Map<String, Double> grades = stu.get(StudentID);

        if (!grades.containsKey(SubjectName)) {
            grades.put(SubjectName, r.nextDouble() * 10);
        }

        double grd = grades.get(SubjectName);
        System.out.println("get note");

        return grd;
    }

    @Override
    public void setStudentGrade(int StudentID, String SubjectName, double grade) {
        stu.putIfAbsent(StudentID, new HashMap<>());
        stu.get(StudentID).put(SubjectName, grade);

        System.out.println("save note");
    }

    @Override
    public SubjectGrade[] getGrades(int studentID) {
        Map<String, Double> grades = stu.get(studentID);
        SubjectGrade[] res = new SubjectGrade[grades.size()];

        int i = 0;
        for (Map.Entry<String, Double> e : grades.entrySet()) {
            res[i] = new SubjectGrade(e.getKey(), e.getValue());
            i++;
        }

        System.out.println("notes du : " + studentID + " " + grades.size());

        return res;
    }
}
