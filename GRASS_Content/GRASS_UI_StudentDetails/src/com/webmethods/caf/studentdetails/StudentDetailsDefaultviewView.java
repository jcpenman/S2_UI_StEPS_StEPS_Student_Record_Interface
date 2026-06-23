/**
 * 
 */
package com.webmethods.caf.studentdetails;

/**
 * @author SAAS02
 *
 */

public class StudentDetailsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentdetails.StudentDetails studentDetails = null;
	private java.lang.String stud_ref_no;
	private com.webmethods.caf.is.wsclient.grass_ui.studentdetails.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC getPersonalDetails = null;
	private static final String[][] GETPERSONALDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getPersonalDetails.authCredentials.requiresAuth}", "true"},
		{"#{getPersonalDetails.autoRefresh}", "false"},
		{"#{getPersonalDetails.parameters.getPersonalDetails.STUD_REF_NO}", "#{StudentDetailsDefaultviewView.stud_ref_no}"},
		{"#{getPersonalDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.StudentDetails.WSD:getPersonalDetails_WSD"},
		{"#{getPersonalDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getPersonalDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR; 
		}	
	}

	public com.webmethods.caf.studentdetails.StudentDetails getStudentDetails()  {
		if (studentDetails == null) {
		    studentDetails = (com.webmethods.caf.studentdetails.StudentDetails)resolveExpression("#{StudentDetails}");
		}
		return studentDetails;
	}

	public java.lang.String getStud_ref_no()  {
		
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no)  {
		this.stud_ref_no = stud_ref_no;
	}
	
	public com.webmethods.caf.is.wsclient.grass_ui.studentdetails.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC getGetPersonalDetails()  {
		if (getPersonalDetails == null) {
		    getPersonalDetails = (com.webmethods.caf.is.wsclient.grass_ui.studentdetails.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC)resolveExpression("#{GetPersonalDetails}");
		}
	
	    resolveDataBinding(GETPERSONALDETAILS_PROPERTY_BINDINGS, getPersonalDetails, "getPersonalDetails", false, false);
		return getPersonalDetails;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetPersonalDetails().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_ref_no(this.getStudentDetails().getStud_ref_no());
			}
		catch (Exception e) {
			log(e);
		}
	}

	
}