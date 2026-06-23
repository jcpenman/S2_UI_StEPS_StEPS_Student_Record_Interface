/**
 * 
 */
package com.webmethods.caf.benefactor;

/**
 * @author SAAS02
 *
 */

public class BenefactorDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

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
	private com.webmethods.caf.benefactor.Benefactor benefactor = null;
	private java.lang.String stud_session_id;
	private com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.GetBenDep_WSC getBenDep = null;
	private com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.GetBenOneDetails_WSC getBenOneDetails = null;
	private com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.GetBenTwoDetails_WSC getBenTwoDetails = null;
	private static final String[][] GETBENDEP_PROPERTY_BINDINGS = new String[][] {
		{"#{getBenDep.authCredentials.requiresAuth}", "true"},
		{"#{getBenDep.autoRefresh}", "false"},
		{"#{getBenDep.parameters.getBenDep.stud_session_id_in}", "#{BenefactorDefaultviewView.stud_session_id}"},
		{"#{getBenDep.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Benefactor.WSD:getBenDep_WSD"},
		{"#{getBenDep.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBenDep.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETBENONEDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getBenOneDetails.authCredentials.requiresAuth}", "true"},
		{"#{getBenOneDetails.autoRefresh}", "false"},
		{"#{getBenOneDetails.parameters.getBenOneDetails.stud_session_id}", "#{BenefactorDefaultviewView.stud_session_id}"},
		{"#{getBenOneDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Benefactor.WSD:getBenOneDetails_WSD"},
		{"#{getBenOneDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBenOneDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETBENTWODETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getBenTwoDetails.authCredentials.requiresAuth}", "true"},
		{"#{getBenTwoDetails.autoRefresh}", "false"},
		{"#{getBenTwoDetails.parameters.getBenTwoDetails.stud_session_id}", "#{BenefactorDefaultviewView.stud_session_id}"},
		{"#{getBenTwoDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Benefactor.WSD:getBenTwoDetails_WSD"},
		{"#{getBenTwoDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getBenTwoDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.benefactor.Benefactor getBenefactor()  {
		if (benefactor == null) {
		    benefactor = (com.webmethods.caf.benefactor.Benefactor)resolveExpression("#{Benefactor}");
		}
		return benefactor;
	}

	public java.lang.String getStud_session_id()  {
		
		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id)  {
		this.stud_session_id = stud_session_id;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.GetBenDep_WSC getGetBenDep()  {
		if (getBenDep == null) {
		    getBenDep = (com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbendep_wsd.GetBenDep_WSC)resolveExpression("#{GetBenDep}");
		}
	
	    resolveDataBinding(GETBENDEP_PROPERTY_BINDINGS, getBenDep, "getBenDep", false, false);
		return getBenDep;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.GetBenOneDetails_WSC getGetBenOneDetails()  {
		if (getBenOneDetails == null) {
		    getBenOneDetails = (com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbenonedetails_wsd.GetBenOneDetails_WSC)resolveExpression("#{GetBenOneDetails}");
		}
	
	    resolveDataBinding(GETBENONEDETAILS_PROPERTY_BINDINGS, getBenOneDetails, "getBenOneDetails", false, false);
		return getBenOneDetails;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.GetBenTwoDetails_WSC getGetBenTwoDetails()  {
		if (getBenTwoDetails == null) {
		    getBenTwoDetails = (com.webmethods.caf.is.wsclient.grass_ui.benefactor.wsd.getbentwodetails_wsd.GetBenTwoDetails_WSC)resolveExpression("#{GetBenTwoDetails}");
		}
	
	    resolveDataBinding(GETBENTWODETAILS_PROPERTY_BINDINGS, getBenTwoDetails, "getBenTwoDetails", false, false);
		return getBenTwoDetails;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		updateVariables();
		this.getGetBenDep().refresh();				
		this.getGetBenOneDetails().refresh();
		this.getGetBenTwoDetails().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_session_id(this.getBenefactor().getStud_session_id());
			}
		catch (Exception e) {
			log(e);
		}
	}

	
}