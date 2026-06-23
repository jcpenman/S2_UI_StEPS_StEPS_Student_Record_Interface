package com.webmethods.caf.jointapplication;

import com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamemberlist_wsd.JAMemberDetails;

/**
 * @author Paddy
 *
 */

public class JointApplicationDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private String saasSupported;

	public String getSaasSupported() {
		return saasSupported;
	}

	public void setSaasSupported(String saasSupported) {
		this.saasSupported = saasSupported;
	}

	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private com.webmethods.caf.jointapplication.JointApplication jointApplication = null;
	private java.lang.String stud_session_id;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudentbenefactordetails_wsd.GStdBens_WSC getStudentBenefactorDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.GetJAMenuInfo_WSC getJAMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.DetermineJACaseType_WSC determineJACaseType = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.FindExistingJACase_WSC findExistingJACase = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamemberlist_wsd.GetJAMembersList_WSC getJAMembersList = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.GetStudSessJADets_WSC getStudSessionJADetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.SetStudSessJADets_WSC setStudSessionJADetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjacase_wsd.GetJACase_WSC getJACase = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.SetJACase_WSC setJACase = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.insertjacase_wsd.InsertJACase_WSC insertJACase = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider jaMembersListProvider = null;
	private com.webmethods.caf.jointapplication.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.GetSession_WSC getSession = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider jaCaseTypesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider jaStudTypesProvider = null;
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] JACASETYPESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{jaCaseTypesProvider.rowVariable}", "JACaseType" },
			{ "#{jaCaseTypesProvider.valueBinding}", "#{JACaseType.value}" }, { "#{jaCaseTypesProvider.labelBinding}", "#{JACaseType.label}" },
			{ "#{jaCaseTypesProvider.array}", "#{JointApplicationDefaultviewView.getJAMenuInfo.result.JACaseTypes}" }, };
	private static final String[][] JASTUDTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{jaStudTypesProvider.rowVariable}", "JAStudType" },
			{ "#{jaStudTypesProvider.valueBinding}", "#{JAStudType.value}" }, { "#{jaStudTypesProvider.labelBinding}", "#{JAStudType.label}" },
			{ "#{jaStudTypesProvider.array}", "#{JointApplicationDefaultviewView.getJAMenuInfo.result.JAStudTypes}" }, };
	private static final String[][] JAMEMBERSLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{jaMembersListProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamemberlist_wsd.JAMemberDetails" },
			{ "#{jaMembersListProvider.rowVariable}", "JAMembersList" },
			{ "#{jaMembersListProvider.array}", "#{JointApplicationDefaultviewView.getJAMembersList.result.JAMembersList}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSESSION_PROPERTY_BINDINGS = new String[][] { { "#{getSession.authCredentials.requiresAuth}", "true" },
			{ "#{getSession.autoRefresh}", "false" }, { "#{getSession.parameters.getSession.stud_session_id_in}", "#{JointApplicationDefaultviewView.stud_session_id}" },
			{ "#{getSession.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getSession.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSession.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getSession_WSD" }, };
	private static final String[][] DETERMINEJACASETYPE_PROPERTY_BINDINGS = new String[][] { { "#{determineJACaseType.authCredentials.requiresAuth}", "true" },
			{ "#{determineJACaseType.autoRefresh}", "false" }, { "#{determineJACaseType.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{determineJACaseType.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{determineJACaseType.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:determineJACaseType_WSD" }, };
	private static final String[][] GETSTUDENTBENEFACTORDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getStudentBenefactorDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentBenefactorDetails.autoRefresh}", "false" }, { "#{getStudentBenefactorDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentBenefactorDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" }, { "#{getStudentBenefactorDetails.endpointAddress}",
					"#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:getStudentBenefactorDetails_WSD" }, };
	private static final String[][] GETJAMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getJAMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getJAMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getJAMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getJAMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:getJAMenuInfo_WSD" }, };
	private static final String[][] FINDEXISTINGJACASE_PROPERTY_BINDINGS = new String[][] { { "#{findExistingJACase.authCredentials.requiresAuth}", "true" },
			{ "#{findExistingJACase.autoRefresh}", "false" },
			{ "#{findExistingJACase.parameters.findExistingJACase.stud_session_id_in}", "#{JointApplicationDefaultviewView.stud_session_id}" },
			{ "#{findExistingJACase.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{findExistingJACase.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{findExistingJACase.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:findExistingJACase_WSD" }, };
	private static final String[][] GETJAMEMBERSLIST_PROPERTY_BINDINGS = new String[][] { { "#{getJAMembersList.authCredentials.requiresAuth}", "true" },
			{ "#{getJAMembersList.parameters.getJAMembersList.stud_session_id_in}", "#{JointApplicationDefaultviewView.stud_session_id}" },
			{ "#{getJAMembersList.autoRefresh}", "false" }, { "#{getJAMembersList.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getJAMembersList.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getJAMembersList.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:getJAMemberList_WSD" }, };
	private static final String[][] GETSTUDSESSIONJADETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getStudSessionJADetails.authCredentials.requiresAuth}", "true" },
			{ "#{getStudSessionJADetails.parameters.getStudSessionJADetails.stud_session_id_in}", "#{JointApplicationDefaultviewView.stud_session_id}" },
			{ "#{getStudSessionJADetails.autoRefresh}", "false" }, { "#{getStudSessionJADetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudSessionJADetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudSessionJADetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:getStudSessionJADetails_WSD" }, };
	private static final String[][] SETSTUDSESSIONJADETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setStudSessionJADetails.authCredentials.requiresAuth}", "true" },
			{ "#{setStudSessionJADetails.parameters.setStudSessionJADetails.stud_session_id_in}", "#{JointApplicationDefaultviewView.stud_session_id}" },
			{ "#{setStudSessionJADetails.parameters.setStudSessionJADetails.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setStudSessionJADetails.autoRefresh}", "false" }, { "#{setStudSessionJADetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setStudSessionJADetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setStudSessionJADetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:setStudSessionJADetails_WSD" }, };
	private static final String[][] GETJACASE_PROPERTY_BINDINGS = new String[][] { { "#{getJACase.authCredentials.requiresAuth}", "true" }, { "#{getJACase.autoRefresh}", "false" },
			{ "#{getJACase.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getJACase.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getJACase.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:getJACase_WSD" }, };
	private static final String[][] SETJACASE_PROPERTY_BINDINGS = new String[][] { { "#{setJACase.authCredentials.requiresAuth}", "true" },
			{ "#{setJACase.parameters.setJACase.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{setJACase.autoRefresh}", "false" },
			{ "#{setJACase.parameters.setJACase.JACase.ja_case_type}", "#{JointApplicationDefaultviewView.getJACase.result.JACase.ja_case_type}" },
			{ "#{setJACase.parameters.setJACase.JACase.total_saas_supported}", "#{JointApplicationDefaultviewView.getJACase.result.JACase.total_saas_supported}" },
			{ "#{setJACase.parameters.setJACase.JACase.total_non_saas_supported}", "#{JointApplicationDefaultviewView.getJACase.result.JACase.total_non_saas_supported}" },
			{ "#{setJACase.parameters.setJACase.ja_case_id_in}", "#{JointApplicationDefaultviewView.getJACase.parameters.getJACase.ja_case_id_in}" },
			{ "#{setJACase.parameters.setJACase.JACase.all_registered}", "#{JointApplicationDefaultviewView.getJACase.result.JACase.all_registered}" },
			{ "#{setJACase.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setJACase.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setJACase.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:setJACase_WSD" }, };
	private static final String[][] INSERTJACASE_PROPERTY_BINDINGS = new String[][] { { "#{insertJACase.authCredentials.requiresAuth}", "true" },
			{ "#{insertJACase.parameters.insertJACase.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{insertJACase.autoRefresh}", "false" },
			{ "#{insertJACase.parameters.insertJACase.session_code_in}", "#{JointApplicationDefaultviewView.getSession.result.session_code_out}" },
			{ "#{insertJACase.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertJACase.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertJACase.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.JointApp.WSD:insertJACase_WSD" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.refreshDDServices();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public void setStud_session_id(java.lang.String stud_session_id) {
		this.stud_session_id = stud_session_id;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.jointapplication.JointApplication getJointApplication() {
		if (jointApplication == null) {
			jointApplication = (com.webmethods.caf.jointapplication.JointApplication) resolveExpression("#{JointApplication}");
		}
		return jointApplication;
	}

	public java.lang.String getStud_session_id() {

		return stud_session_id;
	}

	public com.webmethods.caf.jointapplication.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.jointapplication.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.GetSession_WSC getGetSession() {
		if (getSession == null) {
			getSession = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getsession_wsd.GetSession_WSC) resolveExpression("#{GetSession}");
		}

		resolveDataBinding(GETSESSION_PROPERTY_BINDINGS, getSession, "getSession", false, false);
		return getSession;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.DetermineJACaseType_WSC getDetermineJACaseType() {
		if (determineJACaseType == null) {
			determineJACaseType = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.determinejacasetype_wsd.DetermineJACaseType_WSC) resolveExpression(
					"#{DetermineJACaseType}");
		}

		resolveDataBinding(DETERMINEJACASETYPE_PROPERTY_BINDINGS, determineJACaseType, "determineJACaseType", false, false);
		return determineJACaseType;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudentbenefactordetails_wsd.GStdBens_WSC getGetStudentBenefactorDetails() {
		if (getStudentBenefactorDetails == null) {
			getStudentBenefactorDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudentbenefactordetails_wsd.GStdBens_WSC) resolveExpression(
					"#{GetStudentBenefactorDetails}");
		}

		resolveDataBinding(GETSTUDENTBENEFACTORDETAILS_PROPERTY_BINDINGS, getStudentBenefactorDetails, "getStudentBenefactorDetails", false, false);
		return getStudentBenefactorDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.GetJAMenuInfo_WSC getGetJAMenuInfo() {
		if (getJAMenuInfo == null) {
			getJAMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamenuinfo_wsd.GetJAMenuInfo_WSC) resolveExpression("#{GetJAMenuInfo}");
		}

		resolveDataBinding(GETJAMENUINFO_PROPERTY_BINDINGS, getJAMenuInfo, "getJAMenuInfo", false, false);
		return getJAMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.FindExistingJACase_WSC getFindExistingJACase() {
		if (findExistingJACase == null) {
			findExistingJACase = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.findexistingjacase_wsd.FindExistingJACase_WSC) resolveExpression(
					"#{FindExistingJACase}");
		}

		resolveDataBinding(FINDEXISTINGJACASE_PROPERTY_BINDINGS, findExistingJACase, "findExistingJACase", false, false);
		return findExistingJACase;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamemberlist_wsd.GetJAMembersList_WSC getGetJAMembersList() {
		if (getJAMembersList == null) {
			getJAMembersList = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjamemberlist_wsd.GetJAMembersList_WSC) resolveExpression("#{GetJAMembersList}");
		}

		resolveDataBinding(GETJAMEMBERSLIST_PROPERTY_BINDINGS, getJAMembersList, "getJAMembersList", false, false);
		return getJAMembersList;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.GetStudSessJADets_WSC getGetStudSessionJADetails() {
		if (getStudSessionJADetails == null) {
			getStudSessionJADetails = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.GetStudSessJADets_WSC) resolveExpression(
					"#{GetStudSessionJADetails}");
		}

		resolveDataBinding(GETSTUDSESSIONJADETAILS_PROPERTY_BINDINGS, getStudSessionJADetails, "getStudSessionJADetails", false, false);
		return getStudSessionJADetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.SetStudSessJADets_WSC getSetStudSessionJADetails() {
		if (setStudSessionJADetails == null) {
			setStudSessionJADetails = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setstudsessionjadetails_wsd.SetStudSessJADets_WSC) resolveExpression(
					"#{SetStudSessionJADetails}");
		}

		resolveDataBinding(SETSTUDSESSIONJADETAILS_PROPERTY_BINDINGS, setStudSessionJADetails, "setStudSessionJADetails", false, false);
		return setStudSessionJADetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjacase_wsd.GetJACase_WSC getGetJACase() {
		if (getJACase == null) {
			getJACase = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getjacase_wsd.GetJACase_WSC) resolveExpression("#{GetJACase}");
		}

		resolveDataBinding(GETJACASE_PROPERTY_BINDINGS, getJACase, "getJACase", false, false);
		return getJACase;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.SetJACase_WSC getSetJACase() {
		if (setJACase == null) {
			setJACase = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.setjacase_wsd.SetJACase_WSC) resolveExpression("#{SetJACase}");
		}

		resolveDataBinding(SETJACASE_PROPERTY_BINDINGS, setJACase, "setJACase", false, false);
		return setJACase;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.insertjacase_wsd.InsertJACase_WSC getInsertJACase() {
		if (insertJACase == null) {
			insertJACase = (com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.insertjacase_wsd.InsertJACase_WSC) resolveExpression("#{InsertJACase}");
		}

		resolveDataBinding(INSERTJACASE_PROPERTY_BINDINGS, insertJACase, "insertJACase", false, false);
		return insertJACase;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getJaMembersListProvider() {
		if (jaMembersListProvider == null) {
			jaMembersListProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{JaMembersListProvider}");
		}

		resolveDataBinding(JAMEMBERSLISTPROVIDER_PROPERTY_BINDINGS, jaMembersListProvider, "jaMembersListProvider", false, false);
		return jaMembersListProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getJaCaseTypesProvider() {
		if (jaCaseTypesProvider == null) {
			jaCaseTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{JaCaseTypesProvider}");
		}

		resolveDataBinding(JACASETYPESPROVIDER_PROPERTY_BINDINGS, jaCaseTypesProvider, "jaCaseTypesProvider", false, false);
		return jaCaseTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getJaStudTypesProvider() {
		if (jaStudTypesProvider == null) {
			jaStudTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{JaStudTypesProvider}");
		}

		resolveDataBinding(JASTUDTYPESPROVIDER_PROPERTY_BINDINGS, jaStudTypesProvider, "jaStudTypesProvider", false, false);
		return jaStudTypesProvider;
	}

	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	public String update() {
		this.getDetermineJACaseType().getParameters().getDetermineJACaseType().setCurrentJACaseType(getGetJACase().getResult().getJACase().getJa_case_type());
		this.determineJACaseType(null);
		if (this.getDetermineJACaseType().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getDetermineJACaseType().getResult().isIsValid()) {
				if (Integer.parseInt(this.getSetJACase().getParameters().getSetJACase().getJACase().getTotal_saas_supported()) < Integer
						.parseInt(this.getGetJAMembersList().getResult().getSAASsupportedCount())) {
					this.getSetJACase().getParameters().getSetJACase().getJACase().setTotal_saas_supported(this.getGetJAMembersList().getResult().getSAASsupportedCount());
				}
				if (Integer.parseInt(this.getGetJAMembersList().getResult().getSAASsupportedCount()) == Integer
						.parseInt(this.getSetJACase().getParameters().getSetJACase().getJACase().getTotal_saas_supported())) {
					this.getSetJACase().getParameters().getSetJACase().getJACase().setAll_registered("Y");
				}
				this.getSetJACase().refresh();
				this.getGetJACase().refresh();
			} else {
				this.createMessage("Joint Application", "warning", this.getDetermineJACaseType().getResult().getValidationMessage());
			}
		}

		return null;
	}

	public String checkBenefactor() {

		String benOne = this.getGetStudentBenefactorDetails().getResult().getStudentBenefactorDetails().getBen1_id();

		if (benOne.equals("")) {
			this.createMessage("Joint Application", "warning", "Cannot set up Joint Application case - student has no benefactors");
		}

		return null;
	}

	public String createJointAssessment() {

		String stud_type = this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().getJa_stud_type();
		this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().setJa_case("Y");
		this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().setJa_case_id("");

		if (stud_type.equalsIgnoreCase("P")) {
			parentCheck(stud_type);
		}

		this.determineJACaseType(stud_type);

		if (this.getDetermineJACaseType().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getDetermineJACaseType().getResult().isIsValid()) {
				this.linkJACase();
			} else {
				this.createMessage("Joint Application", "warning", this.getDetermineJACaseType().getResult().getValidationMessage());
			}
		}

		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.refreshServices();

	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetClientSideMessages();
		this.resetServiceErrors();
	}

	/**
	 * The method parentCheck() is used to check if a student type of 'Parent' has been selected.
	 * 
	 * @param stud_type
	 */
	private void parentCheck(String stud_type) {

		if (!this.getGetJAMembersList().getResult().getJa_case_id().equals("")) {
			JAMemberDetails[] members = this.getGetJAMembersList().getResult().getJAMembersList();
			if (members.length > 0) {

				for (int i = 0; i < members.length; i++) {
					if (members[i].getJa_stud_type().substring(0, 1).equalsIgnoreCase("P")) {
						this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().setJa_stud_type("C");
						this.createMessage("Joint Application", "warning",
								"A \"Parent\" student type has already been added to this JA case. The student type has been changed to \"Child\".");
						break;
					}
				}
			}
		}

	}

	private void determineJACaseType(String studType) {

		int countParent = 0;
		int countSiblings = 0;

		if (this.getGetJAMembersList().getResult().getJAMembersList() == null || Integer.parseInt(this.getGetJAMembersList().getResult().getSAASsupportedCount()) == 0) {
			// No JA_case exists
			String stud_type = this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().getJa_stud_type();
			this.getSetJACase().getParameters().getSetJACase().getJACase().setJa_case_type(stud_type);

			if (stud_type.substring(0, 1).equalsIgnoreCase("S")) {
				countSiblings++;
			} else {
				countParent++;
			}
		} else {
			for (int i = 0; i < Integer.parseInt(this.getGetJAMembersList().getResult().getSAASsupportedCount()); i++) {
				if (this.getGetJAMembersList().getResult().getJAMembersList()[i].getJa_stud_type().substring(0, 1).equalsIgnoreCase("S")) {
					countSiblings++;
				} else {
					countParent++;
				}
			}
		}

		this.getDetermineJACaseType().getParameters().getDetermineJACaseType().setCountParentChild(Integer.toString(countParent));
		this.getDetermineJACaseType().getParameters().getDetermineJACaseType().setCountSiblings(Integer.toString(countSiblings));
		this.getDetermineJACaseType().getParameters().getDetermineJACaseType().setCurrentJACaseType(studType);
		this.getDetermineJACaseType().refresh();

	}

	private void linkJACase() {
		this.getFindExistingJACase().refresh();
		if (this.getFindExistingJACase().getResult().getError_boolean().equalsIgnoreCase("true")) {
			createMessage("Joint Application", "warning", this.getFindExistingJACase().getResult().getError_text());
		} else {
			if (!this.getFindExistingJACase().getResult().isJAExists()) {
				insertNewJACase();
			} else {
				this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets()
						.setJa_case_id(this.getFindExistingJACase().getResult().getJaCaseId());
				this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().setJa_case("Y");
			}
			this.getSetStudSessionJADetails().refresh();
			this.getGetStudSessionJADetails().refresh();
			this.getGetJACase().getParameters().getGetJACase().setJa_case_id_in(getFindExistingJACase().getResult().getJaCaseId());
			this.getGetJACase().refresh();
			this.getGetJAMembersList().refresh();

			this.updateAndCheckSetJAParameters();

			this.getSetJACase().refresh();
			this.getGetJACase().refresh();

			if (getSetStudSessionJADetails().getResult().getError_boolean().equalsIgnoreCase("true")) {
				createMessage("Joint Application", "warning", this.getSetStudSessionJADetails().getResult().getError_text());
			}
		}
	}

	private void updateAndCheckSetJAParameters() {
		this.getSetJACase().getParameters().getSetJACase().getJACase().setAll_registered(this.getGetJACase().getResult().getJACase().getAll_registered());
		this.getSetJACase().getParameters().getSetJACase().getJACase().setTotal_saas_supported(this.getGetJACase().getResult().getJACase().getTotal_saas_supported());
		this.getSetJACase().getParameters().getSetJACase().getJACase().setJa_case_type(this.getGetJACase().getResult().getJACase().getJa_case_type());
		this.getSetJACase().getParameters().getSetJACase().getJACase().setTotal_non_saas_supported(this.getGetJACase().getResult().getJACase().getTotal_non_saas_supported());

		if (this.getSetJACase().getParameters().getSetJACase().getJACase().getTotal_saas_supported() == null
				|| this.getSetJACase().getParameters().getSetJACase().getJACase().getTotal_saas_supported().equalsIgnoreCase("")
				|| Integer.parseInt(this.getSetJACase().getParameters().getSetJACase().getJACase().getTotal_saas_supported()) < 2) {
			this.getSetJACase().getParameters().getSetJACase().getJACase().setTotal_saas_supported("2");
		}

		if (Integer.parseInt(this.getSetJACase().getParameters().getSetJACase().getJACase().getTotal_saas_supported()) < Integer
				.parseInt(this.getGetJAMembersList().getResult().getSAASsupportedCount())) {
			this.getSetJACase().getParameters().getSetJACase().getJACase().setTotal_saas_supported(this.getGetJAMembersList().getResult().getSAASsupportedCount());
		}

		if (Integer.parseInt(this.getGetJAMembersList().getResult().getSAASsupportedCount()) == Integer
				.parseInt(this.getSetJACase().getParameters().getSetJACase().getJACase().getTotal_saas_supported())) {
			this.getSetJACase().getParameters().getSetJACase().getJACase().setAll_registered("Y");
		}
	}

	private void insertNewJACase() {
		this.getInsertJACase().getParameters().getInsertJACase().getJACase().setJa_case_type(this.getDetermineJACaseType().getResult().getJACaseType());
		if (Integer.parseInt(this.getInsertJACase().getParameters().getInsertJACase().getJACase().getTotal_saas_supported()) < 2) {
			this.getInsertJACase().getParameters().getInsertJACase().getJACase().setTotal_saas_supported("2");
		}
		this.getInsertJACase().refresh();

		if (this.getInsertJACase().getResult().getError_boolean().equalsIgnoreCase("false")) {
			this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets()
					.setJa_case_id(this.getInsertJACase().getResult().getJa_case_id_out());
			this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().setJa_case("Y");
		} else {
			this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().setJa_case("N");
			this.getSetStudSessionJADetails().getParameters().getSetStudSessionJADetails().getStudSessionJADets().setJa_stud_type("");
		}
	}

	private void refreshServices() {
		this.getGetSession().refresh();
		this.getGetStudSessionJADetails().refresh();
		this.getGetJAMembersList().refresh();
		com.webmethods.caf.is.wsclient.steps_ui_student.jointapp.wsd.getstudsessionjadetails_wsd.StudSessionJADets ssJADets = this.getGetStudSessionJADetails().getResult()
				.getStudSessionJADets();
		if (ssJADets.getJa_case().equalsIgnoreCase("Y")) {
			this.getGetJACase().getParameters().getGetJACase().setJa_case_id_in(ssJADets.getJa_case_id());
			this.getGetJACase().refresh();

			if (this.getGetJAMembersList().getResult().getSAASsupportedCount().equals("") || this.getGetJACase().getResult().getJACase().getTotal_non_saas_supported().equals("")) {
				this.getGetJACase().getResult().getJACase().setTotal_saas_supported("0");
				this.getGetJACase().getResult().getJACase().setTotal_non_saas_supported("0");
			}
		} else {
			if (!this.getGetJAMembersList().getResult().getJa_case_id().equals("")) {
				this.getGetJACase().getParameters().getGetJACase().setJa_case_id_in(this.getGetJAMembersList().getResult().getJa_case_id());
				this.getGetJACase().refresh();
			}

		}

		this.getGetStudentBenefactorDetails().getParameters().getGetStudentBenefactorDetails().setStud_session_id_in(getStud_session_id());
		this.getGetStudentBenefactorDetails().refresh();
	}

	private void refreshDDServices() {
		this.getGetJAMenuInfo().refresh();
	}

	private void updateVariables() {
		try {
			this.setStud_session_id(this.getJointApplication().getStud_session_id());
		} catch (Exception e) {
			log(e);
		}
	}

	private void resetServiceErrors() {
		this.getGetSession().getResult().setError_boolean("false");
		this.getGetSession().getResult().setError_text("");
		this.getGetStudSessionJADetails().getResult().setError_boolean("false");
		this.getGetStudSessionJADetails().getResult().setError_text("");
		this.getSetStudSessionJADetails().getResult().setError_boolean("false");
		this.getSetStudSessionJADetails().getResult().setError_text("");
		this.getGetJACase().getResult().setError_boolean("false");
		this.getGetJACase().getResult().setError_text("");
		this.getSetJACase().getResult().setError_boolean("false");
		this.getSetJACase().getResult().setError_text("");
		this.getInsertJACase().getResult().setError_boolean("false");
		this.getInsertJACase().getResult().setError_text("");
		this.getDetermineJACaseType().getResult().setError_boolean("false");
		this.getDetermineJACaseType().getResult().setError_text("");
		this.getFindExistingJACase().getResult().setError_boolean("false");
		this.getFindExistingJACase().getResult().setError_text("");
		this.getGetJAMembersList().getResult().setError_boolean("false");
		this.getGetJAMembersList().getResult().setError_text("");

	}

	private void resetClientSideMessages() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * @param st
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}
}