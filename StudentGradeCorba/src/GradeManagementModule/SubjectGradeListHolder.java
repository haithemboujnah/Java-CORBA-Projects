package GradeManagementModule;

/**
 * Holder class for : SubjectGradeList
 * 
 * @author OpenORB Compiler
 */
final public class SubjectGradeListHolder
        implements org.omg.CORBA.portable.Streamable
{
    /**
     * Internal SubjectGradeList value
     */
    public GradeManagementModule.SubjectGrade[] value;

    /**
     * Default constructor
     */
    public SubjectGradeListHolder()
    { }

    /**
     * Constructor with value initialisation
     * @param initial the initial value
     */
    public SubjectGradeListHolder(GradeManagementModule.SubjectGrade[] initial)
    {
        value = initial;
    }

    /**
     * Read SubjectGradeList from a marshalled stream
     * @param istream the input stream
     */
    public void _read(org.omg.CORBA.portable.InputStream istream)
    {
        value = SubjectGradeListHelper.read(istream);
    }

    /**
     * Write SubjectGradeList into a marshalled stream
     * @param ostream the output stream
     */
    public void _write(org.omg.CORBA.portable.OutputStream ostream)
    {
        SubjectGradeListHelper.write(ostream,value);
    }

    /**
     * Return the SubjectGradeList TypeCode
     * @return a TypeCode
     */
    public org.omg.CORBA.TypeCode _type()
    {
        return SubjectGradeListHelper.type();
    }

}
