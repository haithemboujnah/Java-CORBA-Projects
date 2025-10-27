package GradeModule;

/**
 * Interface definition : Grade
 * 
 * @author OpenORB Compiler
 */
public class _GradeStub extends org.omg.CORBA.portable.ObjectImpl
        implements Grade
{
    static final String[] _ids_list =
    {
        "IDL:GradeModule/Grade:1.0"
    };

    public String[] _ids()
    {
     return _ids_list;
    }

    private final static Class _opsClass = GradeModule.GradeOperations.class;

    /**
     * Operation getStudentGrade
     */
    public double getStudentGrade(int StudentID, String SubjectName)
    {
        while(true)
        {
            if (!this._is_local())
            {
                org.omg.CORBA.portable.InputStream _input = null;
                try
                {
                    org.omg.CORBA.portable.OutputStream _output = this._request("getStudentGrade",true);
                    _output.write_long(StudentID);
                    _output.write_string(SubjectName);
                    _input = this._invoke(_output);
                    double _arg_ret = _input.read_double();
                    return _arg_ret;
                }
                catch(org.omg.CORBA.portable.RemarshalException _exception)
                {
                    continue;
                }
                catch(org.omg.CORBA.portable.ApplicationException _exception)
                {
                    String _exception_id = _exception.getId();
                    throw new org.omg.CORBA.UNKNOWN("Unexpected User Exception: "+ _exception_id);
                }
                finally
                {
                    this._releaseReply(_input);
                }
            }
            else
            {
                org.omg.CORBA.portable.ServantObject _so = _servant_preinvoke("getStudentGrade",_opsClass);
                if (_so == null)
                   continue;
                GradeModule.GradeOperations _self = (GradeModule.GradeOperations) _so.servant;
                try
                {
                    return _self.getStudentGrade( StudentID,  SubjectName);
                }
                finally
                {
                    _servant_postinvoke(_so);
                }
            }
        }
    }

}
