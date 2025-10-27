package GradeModule;

/**
 * Interface definition : Grade
 * 
 * @author OpenORB Compiler
 */
public class GradePOATie extends GradePOA
{

    //
    // Private reference to implementation object
    //
    private GradeOperations _tie;

    //
    // Private reference to POA
    //
    private org.omg.PortableServer.POA _poa;

    /**
     * Constructor
     */
    public GradePOATie(GradeOperations tieObject)
    {
        _tie = tieObject;
    }

    /**
     * Constructor
     */
    public GradePOATie(GradeOperations tieObject, org.omg.PortableServer.POA poa)
    {
        _tie = tieObject;
        _poa = poa;
    }

    /**
     * Get the delegate
     */
    public GradeOperations _delegate()
    {
        return _tie;
    }

    /**
     * Set the delegate
     */
    public void _delegate(GradeOperations delegate_)
    {
        _tie = delegate_;
    }

    /**
     * _default_POA method
     */
    public org.omg.PortableServer.POA _default_POA()
    {
        if (_poa != null)
            return _poa;
        else
            return super._default_POA();
    }

    /**
     * Operation getStudentGrade
     */
    public double getStudentGrade(int StudentID, String SubjectName)
    {
        return _tie.getStudentGrade( StudentID,  SubjectName);
    }

}
