package GradeServer;

import GradeModule.Grade;
import GradeModule.GradeHelper;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

public class GradeServer {
    public static void main(String[] args) {
        try {
            org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init(args, null);
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();
            GradeImpl refServ = new GradeImpl();

            org.omg.CORBA.Object IORServant = rootpoa.servant_to_reference(refServ);
            Grade href = GradeHelper.narrow(IORServant);
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            System.out.println("Naming service trouvé!");

            NameComponent path[] = ncRef.to_name("GradeService");
            ncRef.rebind(path, href);
            System.out.println("GradeService est prêt et enregistré dans le Naming Service!");
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
