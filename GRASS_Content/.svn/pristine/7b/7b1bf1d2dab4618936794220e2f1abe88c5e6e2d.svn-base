/**
 * 
 */
package com.webmethods.caf.studyabroad;

/**
 * @author SAAS02
 *
 */

public class StudyAbroadDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.studyabroad.StudyAbroad studyAbroad = null;
	private java.lang.String stud_crse_year_id;
	private com.webmethods.caf.is.wsclient.grass_ui.studyabroad.wsd.getstudyabroad_wsd.GetStudyAbroad_WSC getStudyAbroad = null;
	private static final String[][] GETSTUDYABROAD_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudyAbroad.authCredentials.requiresAuth}", "true"},
		{"#{getStudyAbroad.autoRefresh}", "false"},
		{"#{getStudyAbroad.parameters.getStudyAbroad.stud_crse_year_id}", "#{StudyAbroadDefaultviewView.stud_crse_year_id}"},
		{"#{getStudyAbroad.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.StudyAbroad.WSD:getStudyAbroad_WSD"},
		{"#{getStudyAbroad.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudyAbroad.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.studyabroad.StudyAbroad getStudyAbroad()  {
		if (studyAbroad == null) {
		    studyAbroad = (com.webmethods.caf.studyabroad.StudyAbroad)resolveExpression("#{StudyAbroad}");
		}
		return studyAbroad;
	}

	public java.lang.String getStud_crse_year_id()  {
		
		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id)  {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.studyabroad.wsd.getstudyabroad_wsd.GetStudyAbroad_WSC getGetStudyAbroad()  {
		if (getStudyAbroad == null) {
		    getStudyAbroad = (com.webmethods.caf.is.wsclient.grass_ui.studyabroad.wsd.getstudyabroad_wsd.GetStudyAbroad_WSC)resolveExpression("#{GetStudyAbroad}");
		}
	
	    resolveDataBinding(GETSTUDYABROAD_PROPERTY_BINDINGS, getStudyAbroad, "getStudyAbroad", false, false);
		return getStudyAbroad;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetStudyAbroad().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_crse_year_id(this.getStudyAbroad().getStud_crse_year_id());
			}
		catch (Exception e) {
			log(e);
		}
	}
	
}