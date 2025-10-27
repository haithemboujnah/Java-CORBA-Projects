package GradeManagementModule;

/** 
 * Helper class for : GradeManagement
 *  
 * @author OpenORB Compiler
 */ 
public class GradeManagementHelper
{
    /**
     * Insert GradeManagement into an any
     * @param a an any
     * @param t GradeManagement value
     */
    public static void insert(org.omg.CORBA.Any a, GradeManagementModule.GradeManagement t)
    {
        a.insert_Object(t , type());
    }

    /**
     * Extract GradeManagement from an any
     * @param a an any
     * @return the extracted GradeManagement value
     */
    public static GradeManagementModule.GradeManagement extract(org.omg.CORBA.Any a)
    {
        if (!a.type().equal(type()))
            throw new org.omg.CORBA.MARSHAL();
        try {
            return GradeManagementModule.GradeManagementHelper.narrow(a.extract_Object());
        } catch (final org.omg.CORBA.BAD_PARAM e) {
            throw new org.omg.CORBA.MARSHAL(e.getMessage());
        }
    }

    //
    // Internal TypeCode value
    //
    private static org.omg.CORBA.TypeCode _tc = null;

    /**
     * Return the GradeManagement TypeCode
     * @return a TypeCode
     */
    public static org.omg.CORBA.TypeCode type()
    {
        if (_tc == null) {
            org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init();
            _tc = orb.create_interface_tc(id(),"GradeManagement");
        }
        return _tc;
    }

    /**
     * Return the GradeManagement IDL ID
     * @return an ID
     */
    public static String id()
    {
        return _id;
    }

    private final static String _id = "IDL:GradeManagementModule/GradeManagement:1.0";

    /**
     * Read GradeManagement from a marshalled stream
     * @param istream the input stream
     * @return the readed GradeManagement value
     */
    public static GradeManagementModule.GradeManagement read(org.omg.CORBA.portable.InputStream istream)
    {
        return(GradeManagementModule.GradeManagement)istream.read_Object(GradeManagementModule._GradeManagementStub.class);
    }

    /**
     * Write GradeManagement into a marshalled stream
     * @param ostream the output stream
     * @param value GradeManagement value
     */
    public static void write(org.omg.CORBA.portable.OutputStream ostream, GradeManagementModule.GradeManagement value)
    {
        ostream.write_Object((org.omg.CORBA.portable.ObjectImpl)value);
    }

    /**
     * Narrow CORBA::Object to GradeManagement
     * @param obj the CORBA Object
     * @return GradeManagement Object
     */
    public static GradeManagement narrow(org.omg.CORBA.Object obj)
    {
        if (obj == null)
            return null;
        if (obj instanceof GradeManagement)
            return (GradeManagement)obj;

        if (obj._is_a(id()))
        {
            _GradeManagementStub stub = new _GradeManagementStub();
            stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
            return stub;
        }

        throw new org.omg.CORBA.BAD_PARAM();
    }

    /**
     * Unchecked Narrow CORBA::Object to GradeManagement
     * @param obj the CORBA Object
     * @return GradeManagement Object
     */
    public static GradeManagement unchecked_narrow(org.omg.CORBA.Object obj)
    {
        if (obj == null)
            return null;
        if (obj instanceof GradeManagement)
            return (GradeManagement)obj;

        _GradeManagementStub stub = new _GradeManagementStub();
        stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
        return stub;

    }

}
