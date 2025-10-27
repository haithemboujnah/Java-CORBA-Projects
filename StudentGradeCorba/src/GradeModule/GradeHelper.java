package GradeModule;

/** 
 * Helper class for : Grade
 *  
 * @author OpenORB Compiler
 */ 
public class GradeHelper
{
    /**
     * Insert Grade into an any
     * @param a an any
     * @param t Grade value
     */
    public static void insert(org.omg.CORBA.Any a, GradeModule.Grade t)
    {
        a.insert_Object(t , type());
    }

    /**
     * Extract Grade from an any
     * @param a an any
     * @return the extracted Grade value
     */
    public static GradeModule.Grade extract(org.omg.CORBA.Any a)
    {
        if (!a.type().equal(type()))
            throw new org.omg.CORBA.MARSHAL();
        try {
            return GradeModule.GradeHelper.narrow(a.extract_Object());
        } catch (final org.omg.CORBA.BAD_PARAM e) {
            throw new org.omg.CORBA.MARSHAL(e.getMessage());
        }
    }

    //
    // Internal TypeCode value
    //
    private static org.omg.CORBA.TypeCode _tc = null;

    /**
     * Return the Grade TypeCode
     * @return a TypeCode
     */
    public static org.omg.CORBA.TypeCode type()
    {
        if (_tc == null) {
            org.omg.CORBA.ORB orb = org.omg.CORBA.ORB.init();
            _tc = orb.create_interface_tc(id(),"Grade");
        }
        return _tc;
    }

    /**
     * Return the Grade IDL ID
     * @return an ID
     */
    public static String id()
    {
        return _id;
    }

    private final static String _id = "IDL:GradeModule/Grade:1.0";

    /**
     * Read Grade from a marshalled stream
     * @param istream the input stream
     * @return the readed Grade value
     */
    public static GradeModule.Grade read(org.omg.CORBA.portable.InputStream istream)
    {
        return(GradeModule.Grade)istream.read_Object(GradeModule._GradeStub.class);
    }

    /**
     * Write Grade into a marshalled stream
     * @param ostream the output stream
     * @param value Grade value
     */
    public static void write(org.omg.CORBA.portable.OutputStream ostream, GradeModule.Grade value)
    {
        ostream.write_Object((org.omg.CORBA.portable.ObjectImpl)value);
    }

    /**
     * Narrow CORBA::Object to Grade
     * @param obj the CORBA Object
     * @return Grade Object
     */
    public static Grade narrow(org.omg.CORBA.Object obj)
    {
        if (obj == null)
            return null;
        if (obj instanceof Grade)
            return (Grade)obj;

        if (obj._is_a(id()))
        {
            _GradeStub stub = new _GradeStub();
            stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
            return stub;
        }

        throw new org.omg.CORBA.BAD_PARAM();
    }

    /**
     * Unchecked Narrow CORBA::Object to Grade
     * @param obj the CORBA Object
     * @return Grade Object
     */
    public static Grade unchecked_narrow(org.omg.CORBA.Object obj)
    {
        if (obj == null)
            return null;
        if (obj instanceof Grade)
            return (Grade)obj;

        _GradeStub stub = new _GradeStub();
        stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
        return stub;

    }

}
