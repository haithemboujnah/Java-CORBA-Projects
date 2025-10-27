package GradeManagementModule;

/**
 * Interface definition : GradeManagement
 * 
 * @author OpenORB Compiler
 */
public interface GradeManagementOperations
{
    /**
     * Operation getStudentGrade
     */
    public double getStudentGrade(int StudentID, String SubjectName);

    /**
     * Operation setStudentGrade
     */
    public void setStudentGrade(int StudentID, String SubjectName, double grade);

    /**
     * Operation getGrades
     */
    public GradeManagementModule.SubjectGrade[] getGrades(int studentID);

}
