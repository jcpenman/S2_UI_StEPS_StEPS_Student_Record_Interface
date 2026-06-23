/**
 * 
 */
package com.webmethods.caf.grassinstalments;

/**
 * @author Paddy
 *
 */

public class GrassInstalmentsDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.grassinstalments.GrassInstalments grassInstalments = null;
	private com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.GetInstalments_WSC getInstalments = null;
	private com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getloanawarddetails_wsd.GetLoanAwardDetails_WSC getLoanAwardDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getStudCrseYearPkeys = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider loanAwardedProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] LOANAWARDEDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{loanAwardedProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getloanawarddetails_wsd.LoanAwarded"},
		{"#{loanAwardedProvider.rowVariable}", "loanAwarded"},
		{"#{loanAwardedProvider.array}", "#{GrassInstalmentsDefaultviewView.getLoanAwardDetails.result.loanAwardOutput.loanAwarded}"},
	};
	private static final String[][] GETINSTALMENTDATADOCPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstalmentDataDocProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.getInstalmentDataDoc"},
		{"#{getInstalmentDataDocProvider.rowVariable}", "getInstalmentDataDoc"},
		{"#{getInstalmentDataDocProvider.array}", "#{GrassInstalmentsDefaultviewView.getInstalments.result.instalmentOutput}"},
	};
	private com.webmethods.caf.faces.data.object.ListTableContentProvider instalmentOutputProvider = null;
	private static final String[][] INSTALMENTOUTPUTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{InstalmentOutputProvider.rowType}", "com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.instalments"},
		{"#{InstalmentOutputProvider.rowVariable}", "instalmentOutput"},
		{"#{InstalmentOutputProvider.array}", "#{GrassInstalmentsDefaultviewView.getInstalments.result.instalmentOutput}"},
	};
	private java.lang.String stud_crse_year_id;
	private static final String[][] GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudCrseYearPkeys.authCredentials.requiresAuth}", "true"},
		{"#{getStudCrseYearPkeys.autoRefresh}", "false"},
		{"#{getStudCrseYearPkeys.parameters.getStudCrseYearPkeys.stud_crse_year_id_in}", "#{GrassInstalmentsDefaultviewView.stud_crse_year_id}"},
		{"#{getStudCrseYearPkeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudCrseYearPKeys_WSD"},
		{"#{getStudCrseYearPkeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudCrseYearPkeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETINSTALMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{getInstalments.authCredentials.requiresAuth}", "true"},
		{"#{getInstalments.autoRefresh}", "false"},
		{"#{getInstalments.parameters.getInstalments.stud_reference_id_in}", "#{GrassInstalmentsDefaultviewView.getStudCrseYearPkeys.result.stud_ref_no}"},
		{"#{getInstalments.parameters.getInstalments.stud_crse_year_id_in}", "#{GrassInstalmentsDefaultviewView.stud_crse_year_id}"},
		{"#{getInstalments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Instalments.WSD:getInstalments_WSD"},
		{"#{getInstalments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getInstalments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private static final String[][] GETLOANAWARDDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{getLoanAwardDetails.authCredentials.requiresAuth}", "true"},
		{"#{getLoanAwardDetails.parameters.getLoanAwardDetails.stud_crse_year_id_in}", "#{GrassInstalmentsDefaultviewView.stud_crse_year_id}"},
		{"#{getLoanAwardDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/GRASS_UI.Instalments.WSD:getLoanAwardDetails_WSD"},
		{"#{getLoanAwardDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLoanAwardDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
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

	public com.webmethods.caf.grassinstalments.GrassInstalments getGrassInstalments()  {
		if (grassInstalments == null) {
		    grassInstalments = (com.webmethods.caf.grassinstalments.GrassInstalments)resolveExpression("#{GrassInstalments}");
		}
		return grassInstalments;
	}

	public java.lang.String getStud_crse_year_id()  {
		
		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id)  {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getGetStudCrseYearPkeys()  {
		if (getStudCrseYearPkeys == null) {
		    getStudCrseYearPkeys = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC)resolveExpression("#{GetStudCrseYearPkeys}");
		}
	
	    resolveDataBinding(GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS, getStudCrseYearPkeys, "getStudCrseYearPkeys", false, false);
		return getStudCrseYearPkeys;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.GetInstalments_WSC getGetInstalments()  {
		if (getInstalments == null) {
		    getInstalments = (com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getinstalments_wsd.GetInstalments_WSC)resolveExpression("#{GetInstalments}");
		}
	
	    resolveDataBinding(GETINSTALMENTS_PROPERTY_BINDINGS, getInstalments, "getInstalments", false, false);
		return getInstalments;
	}

	public com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getloanawarddetails_wsd.GetLoanAwardDetails_WSC getGetLoanAwardDetails()  {
		if (getLoanAwardDetails == null) {
		    getLoanAwardDetails = (com.webmethods.caf.is.wsclient.grass_ui.instalments.wsd.getloanawarddetails_wsd.GetLoanAwardDetails_WSC)resolveExpression("#{GetLoanAwardDetails}");
		}
	
	    resolveDataBinding(GETLOANAWARDDETAILS_PROPERTY_BINDINGS, getLoanAwardDetails, "getLoanAwardDetails", false, false);
		return getLoanAwardDetails;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getLoanAwardedProvider()  {
		if (loanAwardedProvider == null) {
		    loanAwardedProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{loanAwardedProvider}");
		}
	
	    resolveDataBinding(LOANAWARDEDPROVIDER_PROPERTY_BINDINGS, loanAwardedProvider, "loanAwardedProvider", false, false);
		return loanAwardedProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getInstalmentOutputProvider()  {
		if (instalmentOutputProvider == null) {
		    instalmentOutputProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{InstalmentOutputProvider}");
		}
	
	    resolveDataBinding(INSTALMENTOUTPUTPROVIDER_PROPERTY_BINDINGS, instalmentOutputProvider, "instalmentOutputProvider", false, false);
		return instalmentOutputProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.getGetStudCrseYearPkeys().refresh();
		this.getGetInstalments().refresh();
		this.getGetLoanAwardDetails().refresh();
	}

	/**
	 * This method copies the value of the preference to the views variable
	 */
	private void updateVariables() {
		try {
			this.setStud_crse_year_id(this.getGrassInstalments().getStud_crse_year_id());
		}
		catch (Exception e) {
			log(e);
		}
	}

}