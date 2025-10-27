package GradeModule;

/**
 * Holder class for : Grade
 * 
 * @author OpenORB Compiler
 */
final public class GradeHolder
        implements org.omg.CORBA.portable.Streamable
{
    /**
     * Internal Grade value
     */
    public GradeModule.Grade value;

    /**
     * Default constructor
     */
    public GradeHolder()
    { }

    /**
     * Constructor with value initialisation
     * @param initial the initial value
     */
    public GradeHolder(GradeModule.Grade initial)
    {
        value = initial;
    }

    /**
     * Read Grade from a marshalled stream
     * @param istream the input stream
     */
    public void _read(org.omg.CORBA.portable.InputStream istream)
    {
        value = GradeHelper.read(istream);
    }

    /**
     * Write Grade into a marshalled stream
     * @param ostream the output stream
     */
    public void _write(org.omg.CORBA.portable.OutputStream ostream)
    {
        GradeHelper.write(ostream,value);
    }

    /**
     * Return the Grade TypeCode
     * @return a TypeCode
     */
    public org.omg.CORBA.TypeCode _type()
    {
        return GradeHelper.type();
    }

}
