/**
 * 
 */
package com.webmethods.caf.coursedetails;

/**
 * @author SAAS02
 * 
 */

public class CourseDetailsDefaultviewView extends
		com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this
	 * class is not compatible with old versions. See Sun docs for <a
	 * href=http:/
	 * /java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private com.webmethods.caf.coursedetails.CourseDetails courseDetails = null;
	private java.lang.String stud_crse_year_id;
	private com.webmethods.caf.is.wsclient.grass_ui.coursedetails.wsd.getcrsedetails_wsd.GetCrseDetails_WSC getCrseDetails = null;
	private static final String[][] GETCRSEDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getCrseDetails.authCredentials.requiresAuth}", "true"},
		{"#{getCrseDetails.autoRefresh}", "false"},
		{"#{getCrseDetails.parameters.getCrseDetails.stud_crse_year_id}", "#{CourseDetailsDefaultviewView.stud_crse_year_id}"},
		{"#{getCrseDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.CourseDetails.WSD:getCrseDetails_WSD"},
		{"#{getCrseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getCrseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null,
					"initialize", true, false);

			return OUTCOME_OK;
		} catch (Exception e) {
			error(e);
			log(e);
			return OUTCOME_ERROR;
		}
	}

	public com.webmethods.caf.coursedetails.CourseDetails getCourseDetails() {
		if (courseDetails == null) {
			courseDetails = (com.webmethods.caf.coursedetails.CourseDetails) resolveExpression("#{CourseDetails}");
		}
		return courseDetails;
	}

	public java.lang.String getStud_crse_year_id() {

		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.coursedetails.wsd.getcrsedetails_wsd.GetCrseDetails_WSC getGetCrseDetails() {
		if (getCrseDetails == null) {
			getCrseDetails = (com.webmethods.caf.is.wsclient.grass_ui.coursedetails.wsd.getcrsedetails_wsd.GetCrseDetails_WSC) resolveExpression("#{GetCrseDetails}");
		}

		resolveDataBinding(GETCRSEDETAILS_PROPERTY_BINDINGS, getCrseDetails,
				"getCrseDetails", false, false);
		return getCrseDetails;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
		this.getGetCrseDetails().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_crse_year_id(this.getCourseDetails()
					.getStud_crse_year_id());
		} catch (Exception e) {
			log(e);
		}
	}
}