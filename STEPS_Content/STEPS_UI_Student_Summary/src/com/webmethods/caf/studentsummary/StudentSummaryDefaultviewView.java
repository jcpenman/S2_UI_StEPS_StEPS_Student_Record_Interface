/**
 * 
 */
package com.webmethods.caf.studentsummary;

/**
 * @author Mike
 *
 */

public class StudentSummaryDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studentsummary.StudentSummary studentSummary = null;

	private java.lang.String stud_ref_no;
	private java.lang.String stud_crse_year_id;
	private com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.StdTyp_WSC determineStudTypeWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.GetSummaryInfo_WSC getSummaryInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.GetSuspendInfo_WSC getSuspendInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.CocExists_WSC cocExists = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getattendanceconfirmation_wsd.GetAttendConfirm_WSC getAttendanceConfirmation = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider sessionSuspendProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider crseYearSuspendProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SESSIONSUSPENDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{SessionSuspendProvider.rowType}", "java.lang.String" },
			{ "#{SessionSuspendProvider.rowVariable}", "sessionSuspend" },
			{ "#{SessionSuspendProvider.array}", "#{StudentSummaryDefaultviewView.getSuspendInfo.result.suspendInfo.sessionSuspend}" }, };
	private static final String[][] CRSEYEARSUSPENDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{CrseYearSuspendProvider.rowType}", "java.lang.String" },
			{ "#{CrseYearSuspendProvider.rowVariable}", "crseYearSuspend" },
			{ "#{CrseYearSuspendProvider.array}", "#{StudentSummaryDefaultviewView.getSuspendInfo.result.suspendInfo.crseYearSuspend}" }, };
	private java.lang.Boolean showEUFlag;
	private static final String[][] DETERMINESTUDTYPEWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{determineStudTypeWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{determineStudTypeWrapper.parameters.determineStudTypeWrapper.stud_crse_year_id_in}", "#{StudentSummaryDefaultviewView.stud_crse_year_id}" },
			{ "#{determineStudTypeWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:determineStudTypeWrapper_WSD" },
			{ "#{determineStudTypeWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{determineStudTypeWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSUMMARYINFO_PROPERTY_BINDINGS = new String[][] { { "#{getSummaryInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getSummaryInfo.parameters.getSummaryInfo.stud_crse_year_id_in}", "#{StudentSummaryDefaultviewView.stud_crse_year_id}" },
			{ "#{getSummaryInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSummaryInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getSummaryInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Summary.WSD:getSummaryInfo_WSD" }, };
	private static final String[][] GETSUSPENDINFO_PROPERTY_BINDINGS = new String[][] { { "#{getSuspendInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getSuspendInfo.parameters.getSuspendInfo.stud_ref_no_in}", "#{StudentSummaryDefaultviewView.stud_ref_no}" },
			{ "#{getSuspendInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSuspendInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getSuspendInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Summary.WSD:getSuspendInfo_WSD" }, };
	private static final String[][] COCEXISTS_PROPERTY_BINDINGS = new String[][] { { "#{cocExists.authCredentials.requiresAuth}", "true" },
			{ "#{cocExists.parameters.cocExists.studRefNo}", "#{StudentSummaryDefaultviewView.stud_ref_no}" },
			{ "#{cocExists.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{cocExists.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{cocExists.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Summary.WSD:cocExists_WSD" }, };
	private static final String[][] GETATTENDANCECONFIRMATION_PROPERTY_BINDINGS = new String[][] { { "#{getAttendanceConfirmation.authCredentials.requiresAuth}", "true" },
			{ "#{getAttendanceConfirmation.parameters.getAttendanceConfirmation.studCrseYearID}", "#{StudentSummaryDefaultviewView.stud_crse_year_id}" },
			{ "#{getAttendanceConfirmation.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Summary.WSD:getAttendanceConfirmation_WSD" }, };

	public com.webmethods.caf.studentsummary.StudentSummary getStudentSummary() {
		if (studentSummary == null) {
			studentSummary = (com.webmethods.caf.studentsummary.StudentSummary) resolveExpression("#{StudentSummary}");
		}
		return studentSummary;
	}

	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.setShowEUFlag(false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public java.lang.String getStud_ref_no() {

		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getStud_crse_year_id() {

		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public java.lang.Boolean getShowEUFlag() {

		return showEUFlag;
	}

	public void setShowEUFlag(java.lang.Boolean showEUFlag) {
		this.showEUFlag = showEUFlag;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSessionSuspendProvider() {
		if (sessionSuspendProvider == null) {
			sessionSuspendProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{SessionSuspendProvider}");
		}

		resolveDataBinding(SESSIONSUSPENDPROVIDER_PROPERTY_BINDINGS, sessionSuspendProvider, "sessionSuspendProvider", false, false);
		return sessionSuspendProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCrseYearSuspendProvider() {
		if (crseYearSuspendProvider == null) {
			crseYearSuspendProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{CrseYearSuspendProvider}");
		}

		resolveDataBinding(CRSEYEARSUSPENDPROVIDER_PROPERTY_BINDINGS, crseYearSuspendProvider, "crseYearSuspendProvider", false, false);
		return crseYearSuspendProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.StdTyp_WSC getDetermineStudTypeWrapper() {
		if (determineStudTypeWrapper == null) {
			determineStudTypeWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.coursedetails.wsd.determinestudtypewrapper_wsd.StdTyp_WSC) resolveExpression(
					"#{DetermineStudTypeWrapper}");
		}

		resolveDataBinding(DETERMINESTUDTYPEWRAPPER_PROPERTY_BINDINGS, determineStudTypeWrapper, "determineStudTypeWrapper", false, false);
		return determineStudTypeWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.GetSummaryInfo_WSC getGetSummaryInfo() {
		if (getSummaryInfo == null) {
			getSummaryInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsummaryinfo_wsd.GetSummaryInfo_WSC) resolveExpression("#{GetSummaryInfo}");
		}

		resolveDataBinding(GETSUMMARYINFO_PROPERTY_BINDINGS, getSummaryInfo, "getSummaryInfo", false, false);
		return getSummaryInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.GetSuspendInfo_WSC getGetSuspendInfo() {
		if (getSuspendInfo == null) {
			getSuspendInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getsuspendinfo_wsd.GetSuspendInfo_WSC) resolveExpression("#{GetSuspendInfo}");
		}

		resolveDataBinding(GETSUSPENDINFO_PROPERTY_BINDINGS, getSuspendInfo, "getSuspendInfo", false, false);
		return getSuspendInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.CocExists_WSC getCocExists() {
		if (cocExists == null) {
			cocExists = (com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.cocexists_wsd.CocExists_WSC) resolveExpression("#{CocExists}");
		}

		resolveDataBinding(COCEXISTS_PROPERTY_BINDINGS, cocExists, "cocExists", false, false);
		return cocExists;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getattendanceconfirmation_wsd.GetAttendConfirm_WSC getGetAttendanceConfirmation() {
		if (getAttendanceConfirmation == null) {
			getAttendanceConfirmation = (com.webmethods.caf.is.wsclient.steps_ui_student.summary.wsd.getattendanceconfirmation_wsd.GetAttendConfirm_WSC) resolveExpression(
					"#{GetAttendanceConfirmation}");
		}

		resolveDataBinding(GETATTENDANCECONFIRMATION_PROPERTY_BINDINGS, getAttendanceConfirmation, "getAttendanceConfirmation", false, false);
		return getAttendanceConfirmation;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			this.setStud_ref_no(this.getStudentSummary().getStudRefNo());
			this.setStud_crse_year_id(this.getStudentSummary().getStudCrseYearId());
		} catch (Exception e) {
			log(e);
		}
		this.refreshServices();
		this.checkAttendance();
		this.getGetAttendanceConfirmation().refresh();
		this.checkEUFlagVisibility();
		
	}

	/**
	 * 
	 */
	private void refreshServices() {
		this.getGetSummaryInfo().refresh();
		
		
		this.getGetSuspendInfo().refresh();
		this.getDetermineStudTypeWrapper().refresh();
	}

	/**
	 * 
	 */
	private void checkAttendance() {
		try {
			this.getCocExists().getParameters().getCocExists().setStudRefNo(this.getStudentSummary().getStudRefNo());
		} catch (Exception e) {
			log(e);
		}
		this.getCocExists().refresh();

		try {
			this.getGetAttendanceConfirmation().getParameters().getGetAttendanceConfirmation().setStudCrseYearID(this.getStudentSummary().getStudCrseYearId());
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * 
	 */
	private void checkEUFlagVisibility() {
		if (this.getGetSummaryInfo().getResult().getStudSessionInfo().getSessionCode() != null
				&& !this.getGetSummaryInfo().getResult().getStudSessionInfo().getSessionCode().equalsIgnoreCase("")) {
			Integer sessionCode = Integer.parseInt(this.getGetSummaryInfo().getResult().getStudSessionInfo().getSessionCode());
			if (sessionCode < 2013) {
				this.setShowEUFlag(false);
			} else {
				this.setShowEUFlag(true);
			}
		} else {
			this.setShowEUFlag(false);
		}
	}

}