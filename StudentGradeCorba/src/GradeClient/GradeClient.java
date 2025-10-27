package GradeClient;

import GradeModule.Grade;
import GradeModule.GradeHelper;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

public class GradeClient {
    public static void main(String[] args) {
        try {
            org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args, null);
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            String name = "GradeService";
            Grade grade = GradeHelper.narrow(ncRef.resolve_str(name));

            int[] studentIDs = {1111, 2222, 3333};
            String[] subjects = {"A1", "A2", "A3"};

            for (int studentID : studentIDs) {
                for (String subject : subjects) {
                    double n = grade.getStudentGrade(studentID, subject);
                    System.out.println("Étudiant " + studentID + " - " + subject + ": " + String.format("%.2f", n));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}