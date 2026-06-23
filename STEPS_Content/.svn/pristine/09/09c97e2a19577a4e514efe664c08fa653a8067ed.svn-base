/**
 * 
 */
package com.webmethods.caf.dsa;

import java.io.Serializable;

/**
 * @author Paddy
 *
 */

public class Dsadefaultviewview extends com.webmethods.caf.faces.bean.BasePageBean implements Serializable {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.dsa.Dsa dsa = null;
	private com.webmethods.caf.dsa.StudentPrimaryKeys studentPrimaryKeys = null;
	private com.webmethods.caf.dsa.DsaApplication dsaApplication = null;
	private java.lang.String displayedView;
	private java.lang.String stud_crse_year_id;
	private java.util.ArrayList<String[]> views = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.GetSession_WSC getSession = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getStudCrseYearPkeys = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.isdsaapplicationrecordpresent_wsd.IsDSAAppRecordPresent_WSC isDSAApplicationRecordPresent = null;
	private static final String[][] STUDENTPRIMARYKEYS_PROPERTY_BINDINGS = new String[][] {
			{ "#{studentPrimaryKeys.session_code}", "#{Dsadefaultviewview.getSession.result.session_code_out}" } };
	private static final String[][] VIEWS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CHANGEVIEW_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ISDSAAPPRECORDPRESENT_PROPERTY_BINDINGS = new String[][] { { "#{isDSAAppRecordPresent.authCredentials.userName}", "Administrator" },
			{ "#{isDSAAppRecordPresent.authCredentials.requiresAuth}", "true" }, { "#{isDSAAppRecordPresent.autoRefresh}", "false" },
			{ "#{isDSAAppRecordPresent.parameters.isDSAApplicationRecordPresent.stud_ref_no_in}", "#{Dsadefaultviewview.studentPrimaryKeys.stud_ref_no}" },
			{ "#{isDSAAppRecordPresent.parameters.isDSAApplicationRecordPresent.session_code_in}", "#{Dsadefaultviewview.studentPrimaryKeys.session_code}" }, };
	private static final String[][] DSAAPPLICATION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] GETSESSION_PROPERTY_BINDINGS = new String[][] { { "#{getSession.authCredentials.requiresAuth}", "true" },
			{ "#{getSession.autoRefresh}", "false" },
			{ "#{getSession.parameters.getSession.stud_session_id_in}", "#{Dsadefaultviewview.getStudCrseYearPkeys.result.stud_session_id}" },
			{ "#{getSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getSession_WSD" },
			{ "#{getSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS = new String[][] { { "#{getStudCrseYearPkeys.authCredentials.requiresAuth}", "true" },
			{ "#{getStudCrseYearPkeys.autoRefresh}", "false" },
			{ "#{getStudCrseYearPkeys.parameters.getStudCrseYearPkeys.stud_crse_year_id_in}", "#{Dsadefaultviewview.stud_crse_year_id}" },
			{ "#{getStudCrseYearPkeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudCrseYearPkeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudCrseYearPkeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudCrseYearPKeys_WSD" }, };
	private static final String[][] ISDSAAPPLICATIONRECORDPRESENT_PROPERTY_BINDINGS = new String[][] { { "#{isDSAApplicationRecordPresent.authCredentials.requiresAuth}", "true" },
			{ "#{isDSAApplicationRecordPresent.parameters.isDSAApplicationRecordPresent.stud_ref_no_in}", "#{Dsadefaultviewview.studentPrimaryKeys.stud_ref_no}" },
			{ "#{isDSAApplicationRecordPresent.parameters.isDSAApplicationRecordPresent.session_code_in}", "#{Dsadefaultviewview.studentPrimaryKeys.session_code}" },
			{ "#{isDSAApplicationRecordPresent.autoRefresh}", "false" },
			{ "#{isDSAApplicationRecordPresent.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:isDSAApplicationRecordPresent_WSD" }, };
	public com.webmethods.caf.dsa.Dsa getDsa() {
		if (dsa == null) {
			dsa = (com.webmethods.caf.dsa.Dsa) resolveExpression("#{Dsa}");
		}
		return dsa;
	}

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.getDsaApplication().setIsPresent(false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public void setDisplayedView(java.lang.String displayedView) {
		this.displayedView = displayedView;
	}

	public java.lang.String getStud_crse_year_id() {

		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public com.webmethods.caf.dsa.DsaApplication getDsaApplication() {
		if (dsaApplication == null) {
			dsaApplication = (com.webmethods.caf.dsa.DsaApplication) resolveExpression("#{dsaApplication}");
		}

		resolveDataBinding(DSAAPPLICATION_PROPERTY_BINDINGS, dsaApplication, "dsaApplication", false, false);
		return dsaApplication;
	}

	public com.webmethods.caf.dsa.StudentPrimaryKeys getStudentPrimaryKeys() {
		if (studentPrimaryKeys == null) {
			studentPrimaryKeys = (com.webmethods.caf.dsa.StudentPrimaryKeys) resolveExpression("#{studentPrimaryKeys}");
		}

		resolveDataBinding(STUDENTPRIMARYKEYS_PROPERTY_BINDINGS, studentPrimaryKeys, "studentPrimaryKeys", false, false);
		return studentPrimaryKeys;
	}

	public java.lang.String getDisplayedView() {
		if (displayedView == null) {
			displayedView = getViews().get(0)[0];
		}
		return displayedView;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.GetSession_WSC getGetSession() {
		if (getSession == null) {
			getSession = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.GetSession_WSC) resolveExpression("#{GetSession}");
		}

		resolveDataBinding(GETSESSION_PROPERTY_BINDINGS, getSession, "getSession", false, false);
		return getSession;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getGetStudCrseYearPkeys() {
		if (getStudCrseYearPkeys == null) {
			getStudCrseYearPkeys = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC) resolveExpression(
					"#{GetStudCrseYearPkeys}");
		}

		resolveDataBinding(GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS, getStudCrseYearPkeys, "getStudCrseYearPkeys", false, false);
		return getStudCrseYearPkeys;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.isdsaapplicationrecordpresent_wsd.IsDSAAppRecordPresent_WSC getIsDSAApplicationRecordPresent() {
		if (isDSAApplicationRecordPresent == null) {
			isDSAApplicationRecordPresent = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.isdsaapplicationrecordpresent_wsd.IsDSAAppRecordPresent_WSC) resolveExpression(
					"#{IsDSAApplicationRecordPresent}");
		}

		resolveDataBinding(ISDSAAPPLICATIONRECORDPRESENT_PROPERTY_BINDINGS, isDSAApplicationRecordPresent, "isDSAApplicationRecordPresent", false, false);
		return isDSAApplicationRecordPresent;
	}

	public java.util.ArrayList<String[]> getViews() {
		if (views == null) {
			views = new java.util.ArrayList<String[]>();
			views.add(new String[] { "/Dsa/dsaDetails.view", "DSA Details" });
			views.add(new String[] { "/Dsa/attachNominee.view", "Attach Nominee" });
			views.add(new String[] { "/Dsa/payments.view", "DSA Payments" });
			views.add(new String[] { "/Dsa/summary.view", "DSA Summary" });
		}

		resolveDataBinding(VIEWS_PROPERTY_BINDINGS, views, "views", false, false);
		return views;
	}

	public String changeView() {
		resolveDataBinding(CHANGEVIEW_PROPERTY_BINDINGS, this, "changeView.this", true, false);
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateStudentPKeysBean();
//		this.checkDisabilityTab(); this was pulled for COS 2023 - remove when re-deployed 
		
		this.getIsDSAApplicationRecordPresent().refresh();
		this.getDsaApplication().setIsPresent(this.getIsDSAApplicationRecordPresent().getResult().isIsDSAAAppExist());
		
	}
	
	/**
	 * Insert the new disability types tab for session >= 2023
	 */
	private void checkDisabilityTab() {
		
		// Insert new disability tab from 2023 onwards
		int session = Integer.parseInt(this.getStudentPrimaryKeys().getSession_code());
		if (session < 2023) { 
			for (int i = 0; i < views.size(); i++) {
				if (views.get(i)[1].matches("Disability Details")) {
					views.remove(i);
					this.displayedView = null; // refresh the tabs view
				}
			}
		}
		else if (!(views.get(1)[1].contains("Disability Details"))) {// session >= 2023 &&
			views.add(1, new String[] { "/Dsa/disabilityDetails.view", "Disability Details" });
		}
		
	}

	/**
	 * 
	 */
	private void updateStudentPKeysBean() {
		try {
			this.setStud_crse_year_id(this.getDsa().getStud_crse_year_id());
			this.getGetStudCrseYearPkeys().refresh();
			this.getStudentPrimaryKeys().setStud_ref_no(this.getGetStudCrseYearPkeys().getResult().getStud_ref_no());
			this.getStudentPrimaryKeys().setStud_session_id(this.getGetStudCrseYearPkeys().getResult().getStud_session_id());
			this.getStudentPrimaryKeys().setStud_crse_year_id(this.getDsa().getStud_crse_year_id());
			this.getGetSession().getParameters().getGetSession().setStud_session_id_in(this.getStudentPrimaryKeys().getStud_session_id());
			this.getGetSession().refresh();
			this.getStudentPrimaryKeys().setSession_code(this.getGetSession().getResult().getSession_code_out());
		} catch (Exception e) {
			log(e);
		}
	}
}