package GradeManagementServer;

import GradeManagementModule.GradeManagement;
import GradeManagementModule.GradeManagementHelper;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

public class GradeManagementServer {
    public static void main(String[] args) {
        try {
            org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args, null);
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();
            GradeManagementImpl gradeManager = new GradeManagementImpl();

            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(gradeManager);
            GradeManagement href = GradeManagementHelper.narrow(ref);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            String name = "GradeManagementService";

            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);
            System.out.println("GradeService est prêt et enregistré dans le Naming Service!");

            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}