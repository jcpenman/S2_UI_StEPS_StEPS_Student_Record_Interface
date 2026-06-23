package com.webmethods.caf.studentmanualregistration;

public class CurrentRegistrationInfo extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studentmanualregistration.Student student = null;
	private java.lang.String studRefNo;
	private static final String[][] STUDENT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] ADDRESS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentmanualregistration.Address homeAddress = null;
	private static final String[][] HOMEADDRESS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String termLocation;
	private com.webmethods.caf.studentmanualregistration.Address termAddress = null;
	private static final String[][] TERMADDRESS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentmanualregistration.Course course = null;
	private static final String[][] COURSE_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    
    }
	public java.lang.String getStudRefNo()  {
		
		return studRefNo;
	}
	public void setStudRefNo(java.lang.String studRefNo)  {
		this.studRefNo = studRefNo;
	}
	public com.webmethods.caf.studentmanualregistration.Student getStudent()  {
		if (student == null) {
		    student = (com.webmethods.caf.studentmanualregistration.Student)resolveExpression("#{Student}");
		}
	
	    resolveDataBinding(STUDENT_PROPERTY_BINDINGS, student, "student", false, false);
		return student;
	};
	public com.webmethods.caf.studentmanualregistration.Address getHomeAddress()  {
		if (homeAddress == null) {
		    homeAddress = (com.webmethods.caf.studentmanualregistration.Address)resolveExpression("#{HomeAddress}");
		}
	
	    resolveDataBinding(HOMEADDRESS_PROPERTY_BINDINGS, homeAddress, "homeAddress", false, false);
		return homeAddress;
	}
	public java.lang.String getTermLocation()  {
		
		return termLocation;
	}
	public void setTermLocation(java.lang.String termLocation)  {
		this.termLocation = termLocation;
	}
	public com.webmethods.caf.studentmanualregistration.Address getTermAddress()  {
		if (termAddress == null) {
		    termAddress = (com.webmethods.caf.studentmanualregistration.Address)resolveExpression("#{TermAddress}");
		}
	
	    resolveDataBinding(TERMADDRESS_PROPERTY_BINDINGS, termAddress, "termAddress", false, false);
		return termAddress;
	}
	public com.webmethods.caf.studentmanualregistration.Course getCourse()  {
		if (course == null) {
		    course = (com.webmethods.caf.studentmanualregistration.Course)resolveExpression("#{Course}");
		}
	
	    resolveDataBinding(COURSE_PROPERTY_BINDINGS, course, "course", false, false);
		return course;
	}
}