package com.webmethods.caf.studentquery;

public class JointApplication extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.Boolean isJACaseMember;
	private com.webmethods.caf.studentquery.JaCaseDetails jaCaseDetails = null;
	private static final String[][] JACASEDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.isJACaseMember = false;
    	this.getJaCaseDetails().release();
    }

	public java.lang.Boolean getIsJACaseMember()  {
		
		return isJACaseMember;
	}

	public void setIsJACaseMember(java.lang.Boolean isJACaseMember) {
		this.isJACaseMember = isJACaseMember;
	}

	public com.webmethods.caf.studentquery.JaCaseDetails getJaCaseDetails()  {
		if (jaCaseDetails == null) {
		    jaCaseDetails = (com.webmethods.caf.studentquery.JaCaseDetails)resolveExpression("#{JaCaseDetails}");
		}
	
	    resolveDataBinding(JACASEDETAILS_PROPERTY_BINDINGS, jaCaseDetails, "jaCaseDetails", false, false);
		return jaCaseDetails;
	};
}