package GradeManagementModule;

/**
 * Holder class for : GradeManagement
 * 
 * @author OpenORB Compiler
 */
final public class GradeManagementHolder
        implements org.omg.CORBA.portable.Streamable
{
    /**
     * Internal GradeManagement value
     */
    public GradeManagementModule.GradeManagement value;

    /**
     * Default constructor
     */
    public GradeManagementHolder()
    { }

    /**
     * Constructor with value initialisation
     * @param initial the initial value
     */
    public GradeManagementHolder(GradeManagementModule.GradeManagement initial)
    {
        value = initial;
    }

    /**
     * Read GradeManagement from a marshalled stream
     * @param istream the input stream
     */
    public void _read(org.omg.CORBA.portable.InputStream istream)
    {
        value = GradeManagementHelper.read(istream);
    }

    /**
     * Write GradeManagement into a marshalled stream
     * @param ostream the output stream
     */
    public void _write(org.omg.CORBA.portable.OutputStream ostream)
    {
        GradeManagementHelper.write(ostream,value);
    }

    /**
     * Return the GradeManagement TypeCode
     * @return a TypeCode
     */
    public org.omg.CORBA.TypeCode _type()
    {
        return GradeManagementHelper.type();
    }

}
