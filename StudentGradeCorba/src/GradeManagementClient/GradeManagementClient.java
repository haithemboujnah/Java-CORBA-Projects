package GradeManagementClient;

import GradeManagementModule.GradeManagement;
import GradeManagementModule.GradeManagementHelper;
import GradeManagementModule.SubjectGrade;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

public class GradeManagementClient {
    public static void main(String[] args) {
        try {
            org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args, null);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            String name = "GradeManagementService";
            GradeManagement gradeManager = GradeManagementHelper.narrow(ncRef.resolve_str(name));

            int studentID = 1111;
            String[] subjects = {"Java", "Java2", "Java3", "Java4"};


            System.out.println(".........save.........");
            for (String subject : subjects) {
                double grade = Math.round((Math.random() * 10) * 100.0) / 100.0;
                gradeManager.setStudentGrade(studentID, subject, grade);
                System.out.println(subject + " " + grade);
            }


            System.out.println(".........get.........");
            double javaGrade = gradeManager.getStudentGrade(studentID, "Java");
            System.out.println("Note Java: " + javaGrade);


            System.out.println(".........liste.........");
            SubjectGrade[] all = gradeManager.getGrades(studentID);
            for (SubjectGrade sg : all) {
                System.out.println(sg.subject + " " + String.format("%.2f", sg.grade));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}