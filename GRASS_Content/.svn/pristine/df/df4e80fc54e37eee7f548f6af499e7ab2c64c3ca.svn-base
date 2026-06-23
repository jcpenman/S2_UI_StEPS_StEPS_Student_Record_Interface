/**
 * 
 */
package com.webmethods.caf.casenotes;

/**
 * @author SAAS02
 *
 */

public class CaseNotesDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.casenotes.CaseNotes caseNotes = null;
	private java.lang.String stud_ref_no_in;
	private com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.GetStudNotes_WSC getStudNotes = null;
	private static final String[][] GETSTUDNOTES_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudNotes.authCredentials.requiresAuth}", "true"},
		{"#{getStudNotes.autoRefresh}", "false"},
		{"#{getStudNotes.parameters.getStudNotes.stud_ref_no_in}", "#{CaseNotesDefaultviewView.stud_ref_no_in}"},
		{"#{getStudNotes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.CaseNotes.WSD:getStudNotes_WSD"},
		{"#{getStudNotes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudNotes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.casenotes.CaseNotes getCaseNotes()  {
		if (caseNotes == null) {
		    caseNotes = (com.webmethods.caf.casenotes.CaseNotes)resolveExpression("#{CaseNotes}");
		}
		return caseNotes;
	}

	public java.lang.String getStud_ref_no_in()  {
		
		return stud_ref_no_in;
	}

	public void setStud_ref_no_in(java.lang.String stud_ref_no_in)  {
		this.stud_ref_no_in = stud_ref_no_in;
	}
	
	public com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.GetStudNotes_WSC getGetStudNotes()  {
		if (getStudNotes == null) {
		    getStudNotes = (com.webmethods.caf.is.wsclient.grass_ui.casenotes.wsd.getstudnotes_wsd.GetStudNotes_WSC)resolveExpression("#{GetStudNotes}");
		}
	
	    resolveDataBinding(GETSTUDNOTES_PROPERTY_BINDINGS, getStudNotes, "getStudNotes", false, false);
		return getStudNotes;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
		this.getGetStudNotes().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_ref_no_in(this.getCaseNotes().getStud_ref_no_in());
			}
		catch (Exception e) {
			log(e);
		}
	}
	
}