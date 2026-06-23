package com.webmethods.caf.dsa;

import java.io.Serializable;

import java.text.DecimalFormat;

public class DsadsaDetailsView extends com.webmethods.caf.faces.bean.BasePortletPageBean implements Serializable {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private transient com.webmethods.caf.dsa.Dsa dsa = null;
	private com.webmethods.caf.dsa.DsaApplication dsaApplication = null;
	private com.webmethods.caf.dsa.StudentPrimaryKeys studentPrimaryKeys = null;
	private com.webmethods.caf.dsa.ClientSideError clientError = null;
	private com.webmethods.caf.dsa.PersonalDetails personalDetails = null;
	private com.webmethods.caf.dsa.SelectedDSAType selectedDSAType = null;
	private com.webmethods.caf.dsa.SelectedAllowance selectedAllowance = null;
	private java.lang.Boolean isClientSideMessageRequested = false;
	private java.lang.Boolean isReferralToBeRefreshed = false;
	private java.lang.Boolean needsRefresh = false;
	private java.lang.Boolean typeSelected = false;
	private java.lang.Boolean nmphSelected = false;
	private java.lang.Boolean travelSelected = false;
	private java.lang.String typeId = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsacategory_ddinfo_wsd.GetDSACategory_DDInfo_WSC getDSACategory_DDInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertallowancedetails_wsd.InsertAllowanceDetails_WSC insertAllowanceDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.updateallowancedetails_wsd.UpdateAllowanceDetails_WSC updateAllowanceDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsadetails_ddinfo_wsd.GetDSADetails_DDInfo_WSC getDSADetails_DDInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertdefaultdsaapplication_wsd.InsertDefaultDSAApplication_WSC insertDefaultDSAApplication = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC getPersonalDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setpersonaldetails_wsd.SetPersonalDetails_WSC setPersonalDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.ShowAllowanceRecords_WSC showAllowanceRecords = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.GetDSAStudentAllowanceLimits_WSC getDSAStudentAllowanceLimits = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.needsassessreq_wsd.IsNeedsAssessmentReportRequired_WSC isNeedsAssessmentReportRequired = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.GetAllowanceSummary_WSC getAllowanceSummary = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.SetAllowanceDetails_WSC setAllowanceDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.DeleteAllowanceDetails_WSC deleteAllowanceDetails = null;

	// private com.webmethods.caf.faces.data.object.ListTableContentProvider allowanceProvider = null;

	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider allowanceProvider = null;

	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider allowanceSummariesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider categoryProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider disabilityTypeDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsaAssessCentreProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsaDetsAllowanceCatDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsaReferralReasonddprovider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsaRejectionReasonddprovider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsastudenttypeddprovider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsaTypeProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsatypeddprovider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider categoriesProvider = null;
	private static final String[][] CLIENTERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] PERSONALDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTPRIMARYKEYS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] DSAAPPLICATION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CATEGORYPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{categoryProvider.rowVariable}", "result" },
			{ "#{categoryProvider.valueBinding}", "#{result.value}" }, { "#{categoryProvider.labelBinding}", "#{result.label}" },
			{ "#{categoryProvider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSACategoryDD}" }, };
	private static final String[][] DSAASSESSCENTREPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dsaAssessCentreProvider.rowVariable}", "result" },
			{ "#{dsaAssessCentreProvider.valueBinding}", "#{result.value}" }, { "#{dsaAssessCentreProvider.labelBinding}", "#{result.label}" },
			{ "#{dsaAssessCentreProvider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSAAssessmentCentreDD}" }, };
	private static final String[][] DSAREFERRALREASONDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dsaReferralReasonddprovider.rowVariable}", "DSAReferralReasonDD" },
			{ "#{dsaReferralReasonddprovider.valueBinding}", "#{DSAReferralReasonDD.value}" }, { "#{dsaReferralReasonddprovider.labelBinding}", "#{DSAReferralReasonDD.label}" },
			{ "#{dsaReferralReasonddprovider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSAReferralReasonDD}" }, };
	private static final String[][] DSAREJECTIONREASONDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dsaRejectionReasonddprovider.rowVariable}", "DSARejectionReasonDD" },
			{ "#{dsaRejectionReasonddprovider.valueBinding}", "#{DSARejectionReasonDD.value}" },
			{ "#{dsaRejectionReasonddprovider.labelBinding}", "#{DSARejectionReasonDD.label}" },
			{ "#{dsaRejectionReasonddprovider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSARejectionReasonDD}" }, };
	private static final String[][] DSASTUDENTTYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dsastudenttypeddprovider.rowVariable}", "DSAStudentTypeDD" },
			{ "#{dsastudenttypeddprovider.valueBinding}", "#{DSAStudentTypeDD.value}" }, { "#{dsastudenttypeddprovider.labelBinding}", "#{DSAStudentTypeDD.label}" },
			{ "#{dsastudenttypeddprovider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSAStudentTypeDD}" }, };
	private static final String[][] DSATYPEPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dsaTypeProvider.rowVariable}", "result" },
			{ "#{dsaTypeProvider.valueBinding}", "#{result.value}" }, { "#{dsaTypeProvider.labelBinding}", "#{result.label}" },
			{ "#{dsaTypeProvider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSATypeDD}" }, };
	private static final String[][] DISABILITYTYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{disabilityTypeDDProvider.rowVariable}", "disabilityTypeDD" },
			{ "#{disabilityTypeDDProvider.valueBinding}", "#{disabilityTypeDD.value}" }, { "#{disabilityTypeDDProvider.labelBinding}", "#{disabilityTypeDD.label}" },
			{ "#{disabilityTypeDDProvider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.disabilityTypeDD}" }, };
	private static final String[][] DSADETSALLOWANCECATDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dsaDetsAllowanceCatDDProvider.rowVariable}", "DSAAllowanceCatDD" },
			{ "#{dsaDetsAllowanceCatDDProvider.valueBinding}", "#{DSAAllowanceCatDD.value}" }, { "#{dsaDetsAllowanceCatDDProvider.labelBinding}", "#{DSAAllowanceCatDD.label}" },
			{ "#{dsaDetsAllowanceCatDDProvider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSAAllowanceCatDD}" }, };

	private static final String[][] DSATYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{Dsatypeddprovider.rowVariable}", "DSATypeDD" },
			{ "#{Dsatypeddprovider.valueBinding}", "#{DSATypeDD.value}" }, { "#{Dsatypeddprovider.labelBinding}", "#{DSATypeDD.value}" },
			{ "#{Dsatypeddprovider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSATypeDD}" }, };
	private static final String[][] CATEGORIESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{categoriesProvider.rowVariable}", "categorie" },
			{ "#{categoriesProvider.valueBinding}", "#{categorie.value}" }, { "#{categoriesProvider.labelBinding}", "#{categorie.label}" },
			{ "#{categoriesProvider.array}", "#{DsadsaDetailsView.getDSACategory_DDInfo.result.category.categories}" }, };
	private static final String[][] ALLOWANCEPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{allowanceProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.allowanceRecord" },
			{ "#{allowanceProvider.rowVariable}", "allowance" }, { "#{allowanceProvider.array}", "#{DsadsaDetailsView.showAllowanceRecords.result.allowance}" }, };
	private static final String[][] ALLOWANCESUMMARIESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{allowanceSummariesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.allowanceSummary" },
			{ "#{allowanceSummariesProvider.rowVariable}", "allowanceSummarie" }, { "#{allowanceSummariesProvider.rowIdBinding}", "#{allowanceSummarie.DSAType}" },
			{ "#{allowanceSummariesProvider.array}", "#{DsadsaDetailsView.getAllowanceSummary.result.allowanceSummaries}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETDSACATEGORY_DDINFO_PROPERTY_BINDINGS = new String[][] { { "#{getDSACategory_DDInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getDSACategory_DDInfo.autoRefresh}", "false" }, { "#{getDSACategory_DDInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDSACategory_DDInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDSACategory_DDInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getDSACategory_DDInfo_WSD" }, };
	private static final String[][] GETDSADETAILS_DDINFO_PROPERTY_BINDINGS = new String[][] { { "#{getDSADetails_DDInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getDSADetails_DDInfo.autoRefresh}", "false" },
			{ "#{getDSADetails_DDInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getDSADetails_DDInfo_WSD" }, };
	private static final String[][] INSERTDEFAULTDSAAPPLICATION_PROPERTY_BINDINGS = new String[][] { { "#{insertDefaultDSAApplication.authCredentials.requiresAuth}", "true" },
			{ "#{insertDefaultDSAApplication.autoRefresh}", "false" },
			{ "#{insertDefaultDSAApplication.parameters.insertDefaultDSAApplication.stud_ref_no_in}", "#{DsadsaDetailsView.studentPrimaryKeys.stud_ref_no}" },
			{ "#{insertDefaultDSAApplication.parameters.insertDefaultDSAApplication.session_code_in}", "#{DsadsaDetailsView.studentPrimaryKeys.session_code}" },
			{ "#{insertDefaultDSAApplication.parameters.insertDefaultDSAApplication.last_updated_by}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertDefaultDSAApplication.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertDefaultDSAApplication.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertDefaultDSAApplication.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:insertDefaultDSAApplication_WSD" }, };
	private static final String[][] GETPERSONALDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getPersonalDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getPersonalDetails.autoRefresh}", "false" },
			{ "#{getPersonalDetails.parameters.getPersonalDetails.stud_ref_no_in}", "#{DsadsaDetailsView.studentPrimaryKeys.stud_ref_no}" },
			{ "#{getPersonalDetails.parameters.getPersonalDetails.session_code_in}", "#{DsadsaDetailsView.studentPrimaryKeys.session_code}" },
			{ "#{getPersonalDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getPersonalDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getPersonalDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getPersonalDetails_WSD" }, };
	private static final String[][] ISNEEDSASSESSMENTREPORTREQUIRED_PROPERTY_BINDINGS = new String[][] {
			{ "#{isNeedsAssessmentReportRequired.authCredentials.requiresAuth}", "true" }, { "#{isNeedsAssessmentReportRequired.autoRefresh}", "false" },
			{ "#{isNeedsAssessmentReportRequired.parameters.isNeedsAssessmentReportRequired.stud_crse_year_id_in}", "#{studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{isNeedsAssessmentReportRequired.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{isNeedsAssessmentReportRequired.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{isNeedsAssessmentReportRequired.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:needsAssessReq_WSD" }, };
	private static final String[][] GETDSASTUDENTALLOWANCELIMITS_PROPERTY_BINDINGS = new String[][] { { "#{getDSAStudentAllowanceLimits.authCredentials.requiresAuth}", "true" },
			{ "#{getDSAStudentAllowanceLimits.autoRefresh}", "false" },
			{ "#{getDSAStudentAllowanceLimits.parameters.getDSAStudentAllowanceLimits.stud_crse_year_id_in}", "#{studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{getDSAStudentAllowanceLimits.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDSAStudentAllowanceLimits.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDSAStudentAllowanceLimits.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getDSAStudentAllowanceLimits_WSD" }, };
	private static final String[][] SHOWALLOWANCERECORDS_PROPERTY_BINDINGS = new String[][] { { "#{showAllowanceRecords.authCredentials.requiresAuth}", "true" },
			{ "#{showAllowanceRecords.autoRefresh}", "false" },
			{ "#{showAllowanceRecords.parameters.showAllowanceRecord.stud_crse_year_id_in}", "#{studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{showAllowanceRecords.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{showAllowanceRecords.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{showAllowanceRecords.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:showAllowanceRecords_WSD" }, };
	private static final String[][] GETALLOWANCESUMMARY_PROPERTY_BINDINGS = new String[][] { { "#{getAllowanceSummary.authCredentials.requiresAuth}", "true" },
			{ "#{getAllowanceSummary.autoRefresh}", "false" },
			{ "#{getAllowanceSummary.parameters.getAllowanceSummary.stud_crse_year_id_in}", "#{studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{getAllowanceSummary.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAllowanceSummary.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAllowanceSummary.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getAllowanceSummary_WSD" }, };
	private static final String[][] INSERTALLOWANCEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{insertAllowanceDetails.authCredentials.requiresAuth}", "true" },
			{ "#{insertAllowanceDetails.autoRefresh}", "false" },
			{ "#{insertAllowanceDetails.parameters.insertAllowanceDetails.application_id_in}", "#{DsadsaDetailsView.getPersonalDetails.result.id_out}" },
			{ "#{insertAllowanceDetails.parameters.insertAllowanceDetails.stud_session_id_in}", "#{DsadsaDetailsView.studentPrimaryKeys.stud_session_id}" },
			{ "#{insertAllowanceDetails.parameters.insertAllowanceDetails.stud_crse_year_id_in}", "#{DsadsaDetailsView.studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{insertAllowanceDetails.parameters.insertAllowanceDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertAllowanceDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertAllowanceDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertAllowanceDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:insertAllowanceDetails_WSD" }, };
	private static final String[][] UPDATEALLOWANCEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{updateAllowanceDetails.authCredentials.requiresAuth}", "true" },
			{ "#{updateAllowanceDetails.autoRefresh}", "false" },
			{ "#{updateAllowanceDetails.parameters.updateAllowanceDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{updateAllowanceDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{updateAllowanceDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{updateAllowanceDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:updateAllowanceDetails_WSD" }, };
	private static final String[][] SETALLOWANCEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setAllowanceDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setAllowanceDetails.autoRefresh}", "false" },
			{ "#{setAllowanceDetails.parameters.setAllowanceDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setAllowanceDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setAllowanceDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setAllowanceDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:setAllowanceDetails_WSD" }, };
	private static final String[][] DELETEALLOWANCEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{deleteAllowanceDetails.authCredentials.requiresAuth}", "true" },
			{ "#{deleteAllowanceDetails.autoRefresh}", "false" },
			{ "#{deleteAllowanceDetails.parameters.deleteAllowanceDetails.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{deleteAllowanceDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{deleteAllowanceDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{deleteAllowanceDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:deleteAllowanceDetails_WSD" }, };

	public java.lang.Boolean getIsReferralToBeRefreshed() {

		return isReferralToBeRefreshed;
	}

	public void setIsReferralToBeRefreshed(java.lang.Boolean isReferralToBeRefreshed) {
		this.isReferralToBeRefreshed = isReferralToBeRefreshed;
	}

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
			this.refreshDDServices();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/*
	 * ******************************************************************************************************* 
	 * The following methods provide various getters and setters for the views beans, variables and services
	 * *******************************************************************************************************
	 */

	public com.webmethods.caf.dsa.ClientSideError getClientError() {
		if (clientError == null) {
			clientError = (com.webmethods.caf.dsa.ClientSideError) resolveExpression("#{clientError}");
		}

		resolveDataBinding(CLIENTERROR_PROPERTY_BINDINGS, clientError, "clientError", false, false);
		return clientError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.dsa.PersonalDetails getPersonalDetails() {
		if (personalDetails == null) {
			personalDetails = (com.webmethods.caf.dsa.PersonalDetails) resolveExpression("#{personalDetails}");
		}

		resolveDataBinding(PERSONALDETAILS_PROPERTY_BINDINGS, personalDetails, "personalDetails", false, false);
		return personalDetails;
	}

	public com.webmethods.caf.dsa.SelectedDSAType getSelectedDSAType() {
		if (selectedDSAType == null) {
			selectedDSAType = (com.webmethods.caf.dsa.SelectedDSAType) resolveExpression("#{selectedDSAType}");
		}

		resolveDataBinding(SELECTEDDSATYPE_PROPERTY_BINDINGS, selectedDSAType, "selectedDSAType", false, false);
		return selectedDSAType;
	}

	public com.webmethods.caf.dsa.SelectedAllowance getSelectedAllowance() {
		if (selectedAllowance == null) {
			selectedAllowance = (com.webmethods.caf.dsa.SelectedAllowance) resolveExpression("#{selectedAllowance}");
		}

		resolveDataBinding(SELECTEDALLOWANCE_PROPERTY_BINDINGS, selectedAllowance, "selectedAllowance", false, false);
		return selectedAllowance;
	}

	public com.webmethods.caf.dsa.StudentPrimaryKeys getStudentPrimaryKeys() {
		if (studentPrimaryKeys == null) {
			studentPrimaryKeys = (com.webmethods.caf.dsa.StudentPrimaryKeys) resolveExpression("#{studentPrimaryKeys}");
		}

		resolveDataBinding(STUDENTPRIMARYKEYS_PROPERTY_BINDINGS, studentPrimaryKeys, "studentPrimaryKeys", false, false);
		return studentPrimaryKeys;
	}

	public com.webmethods.caf.dsa.DsaApplication getDsaApplication() {
		if (dsaApplication == null) {
			dsaApplication = (com.webmethods.caf.dsa.DsaApplication) resolveExpression("#{dsaApplication}");
		}

		resolveDataBinding(DSAAPPLICATION_PROPERTY_BINDINGS, dsaApplication, "dsaApplication", false, false);
		return dsaApplication;
	}

	public java.lang.Boolean getNeedsRefresh() {

		return needsRefresh;
	}

	public void setNeedsRefresh(java.lang.Boolean needsRefresh) {
		this.needsRefresh = needsRefresh;
	}

	public java.lang.Boolean getTypeSelected() {

		return typeSelected;
	}

	public void setTypeSelected(java.lang.Boolean typeSelected) {
		this.typeSelected = typeSelected;
	}
	
	public java.lang.Boolean getNmphSelected()  {
		
		return nmphSelected;
	}

	public void setNmphSelected(java.lang.Boolean nmphSelected)  {
		this.nmphSelected = nmphSelected;
	}
	
	public java.lang.Boolean getTravelSelected()  {
		
		return travelSelected;
	}

	public void setTravelSelected(java.lang.Boolean travelSelected)  {
		this.travelSelected = travelSelected;
	}		

	public java.lang.String getTypeId() {

		return typeId;
	}

	public void setTypeId(java.lang.String typeId) {

		if (typeId.equalsIgnoreCase(null) || typeId.equalsIgnoreCase("")) {
			this.typeId = "0";
		} else {
			this.typeId = typeId;
		}

	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsacategory_ddinfo_wsd.GetDSACategory_DDInfo_WSC getGetDSACategory_DDInfo() {
		if (getDSACategory_DDInfo == null) {
			getDSACategory_DDInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsacategory_ddinfo_wsd.GetDSACategory_DDInfo_WSC) resolveExpression(
					"#{GetDSACategory_DDInfo}");
		}

		resolveDataBinding(GETDSACATEGORY_DDINFO_PROPERTY_BINDINGS, getDSACategory_DDInfo, "getDSACategory_DDInfo", false, false);
		return getDSACategory_DDInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsadetails_ddinfo_wsd.GetDSADetails_DDInfo_WSC getGetDSADetails_DDInfo() {
		if (getDSADetails_DDInfo == null) {
			getDSADetails_DDInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsadetails_ddinfo_wsd.GetDSADetails_DDInfo_WSC) resolveExpression(
					"#{GetDSADetails_DDInfo}");
		}

		resolveDataBinding(GETDSADETAILS_DDINFO_PROPERTY_BINDINGS, getDSADetails_DDInfo, "getDSADetails_DDInfo", false, false);
		return getDSADetails_DDInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertdefaultdsaapplication_wsd.InsertDefaultDSAApplication_WSC getInsertDefaultDSAApplication() {
		if (insertDefaultDSAApplication == null) {
			insertDefaultDSAApplication = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertdefaultdsaapplication_wsd.InsertDefaultDSAApplication_WSC) resolveExpression(
					"#{InsertDefaultDSAApplication}");
		}

		resolveDataBinding(INSERTDEFAULTDSAAPPLICATION_PROPERTY_BINDINGS, insertDefaultDSAApplication, "insertDefaultDSAApplication", false, false);
		return insertDefaultDSAApplication;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC getGetPersonalDetails() {
		if (getPersonalDetails == null) {
			getPersonalDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpersonaldetails_wsd.GetPersonalDetails_WSC) resolveExpression("#{GetPersonalDetails}");
		}

		resolveDataBinding(GETPERSONALDETAILS_PROPERTY_BINDINGS, getPersonalDetails, "getPersonalDetails", false, false);
		return getPersonalDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setpersonaldetails_wsd.SetPersonalDetails_WSC getSetPersonalDetails() {
		if (setPersonalDetails == null) {
			setPersonalDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setpersonaldetails_wsd.SetPersonalDetails_WSC) resolveExpression("#{SetPersonalDetails}");
		}

		resolveDataBinding(SETPERSONALDETAILS_PROPERTY_BINDINGS, setPersonalDetails, "setPersonalDetails", false, false);
		return setPersonalDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.needsassessreq_wsd.IsNeedsAssessmentReportRequired_WSC getIsNeedsAssessmentReportRequired() {
		if (isNeedsAssessmentReportRequired == null) {
			isNeedsAssessmentReportRequired = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.needsassessreq_wsd.IsNeedsAssessmentReportRequired_WSC) resolveExpression(
					"#{IsNeedsAssessmentReportRequired}");
		}

		resolveDataBinding(ISNEEDSASSESSMENTREPORTREQUIRED_PROPERTY_BINDINGS, isNeedsAssessmentReportRequired, "isNeedsAssessmentReportRequired", false, false);
		return isNeedsAssessmentReportRequired;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.GetDSAStudentAllowanceLimits_WSC getGetDSAStudentAllowanceLimits() {
		if (getDSAStudentAllowanceLimits == null) {
			getDSAStudentAllowanceLimits = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsastudentallowancelimits_wsd.GetDSAStudentAllowanceLimits_WSC) resolveExpression(
					"#{GetDSAStudentAllowanceLimits}");
		}

		resolveDataBinding(GETDSASTUDENTALLOWANCELIMITS_PROPERTY_BINDINGS, getDSAStudentAllowanceLimits, "getDSAStudentAllowanceLimits", false, false);
		return getDSAStudentAllowanceLimits;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.ShowAllowanceRecords_WSC getShowAllowanceRecords() {
		if (showAllowanceRecords == null) {
			showAllowanceRecords = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.showallowancerecords_wsd.ShowAllowanceRecords_WSC) resolveExpression(
					"#{ShowAllowanceRecords}");
		}

		resolveDataBinding(SHOWALLOWANCERECORDS_PROPERTY_BINDINGS, showAllowanceRecords, "showAllowanceRecords", false, false);
		return showAllowanceRecords;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.GetAllowanceSummary_WSC getGetAllowanceSummary() {
		if (getAllowanceSummary == null) {
			getAllowanceSummary = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancesummary_wsd.GetAllowanceSummary_WSC) resolveExpression(
					"#{GetAllowanceSummary}");
		}

		resolveDataBinding(GETALLOWANCESUMMARY_PROPERTY_BINDINGS, getAllowanceSummary, "getAllowanceSummary", false, false);
		return getAllowanceSummary;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertallowancedetails_wsd.InsertAllowanceDetails_WSC getInsertAllowanceDetails() {
		if (insertAllowanceDetails == null) {
			insertAllowanceDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.insertallowancedetails_wsd.InsertAllowanceDetails_WSC) resolveExpression(
					"#{InsertAllowanceDetails}");
		}

		resolveDataBinding(INSERTALLOWANCEDETAILS_PROPERTY_BINDINGS, insertAllowanceDetails, "insertAllowanceDetails", false, false);
		return insertAllowanceDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.updateallowancedetails_wsd.UpdateAllowanceDetails_WSC getUpdateAllowanceDetails() {
		if (updateAllowanceDetails == null) {
			updateAllowanceDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.updateallowancedetails_wsd.UpdateAllowanceDetails_WSC) resolveExpression(
					"#{UpdateAllowanceDetails}");
		}

		resolveDataBinding(UPDATEALLOWANCEDETAILS_PROPERTY_BINDINGS, updateAllowanceDetails, "updateAllowanceDetails", false, false);
		return updateAllowanceDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.SetAllowanceDetails_WSC getSetAllowanceDetails() {
		if (setAllowanceDetails == null) {
			setAllowanceDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.setallowancedetails_wsd.SetAllowanceDetails_WSC) resolveExpression(
					"#{SetAllowanceDetails}");
		}

		resolveDataBinding(SETALLOWANCEDETAILS_PROPERTY_BINDINGS, setAllowanceDetails, "setAllowanceDetails", false, false);
		return setAllowanceDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.DeleteAllowanceDetails_WSC getDeleteAllowanceDetails() {
		if (deleteAllowanceDetails == null) {
			deleteAllowanceDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deleteallowancedetails_wsd.DeleteAllowanceDetails_WSC) resolveExpression(
					"#{DeleteAllowanceDetails}");
		}

		resolveDataBinding(DELETEALLOWANCEDETAILS_PROPERTY_BINDINGS, deleteAllowanceDetails, "deleteAllowanceDetails", false, false);
		return deleteAllowanceDetails;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getAllowanceProvider() {
		if (allowanceProvider == null) {
			allowanceProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{AllowanceProvider}");
		}

		resolveDataBinding(ALLOWANCEPROVIDER_PROPERTY_BINDINGS, allowanceProvider, "allowanceProvider", false, false);
		return allowanceProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getAllowanceSummariesProvider() {
		if (allowanceSummariesProvider == null) {
			allowanceSummariesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{AllowanceSummariesProvider}");
		}

		resolveDataBinding(ALLOWANCESUMMARIESPROVIDER_PROPERTY_BINDINGS, allowanceSummariesProvider, "allowanceSummariesProvider", false, false);
		return allowanceSummariesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCategoryProvider() {
		if (categoryProvider == null) {
			categoryProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CategoryProvider}");
		}

		resolveDataBinding(CATEGORYPROVIDER_PROPERTY_BINDINGS, categoryProvider, "categoryProvider", false, false);
		return categoryProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsatypeddprovider() {
		if (dsatypeddprovider == null) {
			dsatypeddprovider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{Dsatypeddprovider}");
		}

		resolveDataBinding(DSATYPEDDPROVIDER_PROPERTY_BINDINGS, dsatypeddprovider, "dsatypeddprovider", false, false);
		return dsatypeddprovider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDisabilityTypeDDProvider() {
		if (disabilityTypeDDProvider == null) {
			disabilityTypeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DisabilityTypeDDProvider}");
		}

		resolveDataBinding(DISABILITYTYPEDDPROVIDER_PROPERTY_BINDINGS, disabilityTypeDDProvider, "disabilityTypeDDProvider", false, false);
		return disabilityTypeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsaAssessCentreProvider() {
		if (dsaAssessCentreProvider == null) {
			dsaAssessCentreProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DsaAssessCentreProvider}");
		}

		resolveDataBinding(DSAASSESSCENTREPROVIDER_PROPERTY_BINDINGS, dsaAssessCentreProvider, "dsaAssessCentreProvider", false, false);
		return dsaAssessCentreProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsaDetsAllowanceCatDDProvider() {
		if (dsaDetsAllowanceCatDDProvider == null) {
			dsaDetsAllowanceCatDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DsaDetsAllowanceCatDDProvider}");
		}

		resolveDataBinding(DSADETSALLOWANCECATDDPROVIDER_PROPERTY_BINDINGS, dsaDetsAllowanceCatDDProvider, "dsaDetsAllowanceCatDDProvider", false, false);
		return dsaDetsAllowanceCatDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsaReferralReasonddprovider() {
		if (dsaReferralReasonddprovider == null) {
			dsaReferralReasonddprovider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DsaReferralReasonddprovider}");
		}

		resolveDataBinding(DSAREFERRALREASONDDPROVIDER_PROPERTY_BINDINGS, dsaReferralReasonddprovider, "dsaReferralReasonddprovider", false, false);
		return dsaReferralReasonddprovider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsaRejectionReasonddprovider() {
		if (dsaRejectionReasonddprovider == null) {
			dsaRejectionReasonddprovider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DsaRejectionReasonddprovider}");
		}

		resolveDataBinding(DSAREJECTIONREASONDDPROVIDER_PROPERTY_BINDINGS, dsaRejectionReasonddprovider, "dsaRejectionReasonddprovider", false, false);
		return dsaRejectionReasonddprovider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsastudenttypeddprovider() {
		if (dsastudenttypeddprovider == null) {
			dsastudenttypeddprovider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{Dsastudenttypeddprovider}");
		}

		resolveDataBinding(DSASTUDENTTYPEDDPROVIDER_PROPERTY_BINDINGS, dsastudenttypeddprovider, "dsastudenttypeddprovider", false, false);
		return dsastudenttypeddprovider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsaTypeProvider() {
		if (dsaTypeProvider == null) {
			dsaTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{dsaTypeProvider}");
		}

		resolveDataBinding(DSATYPEPROVIDER_PROPERTY_BINDINGS, dsaTypeProvider, "dsaTypeProvider", false, false);
		return dsaTypeProvider;
	}


	
	
	
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetStudNominees_WSC getStudNominees = null;
	private static final String[][] GETSTUDNOMINEES_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudNominees.authCredentials.requiresAuth}", "true"},
		{"#{getStudNominees.autoRefresh}", "false"},
		{"#{getStudNominees.parameters.getStudNominees.studRefNo}", "#{DsaattachNomineeView.studentPrimaryKeys.stud_ref_no}"},
		{"#{getStudNominees.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getStudNominees_WSD"},
		{"#{getStudNominees.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudNominees.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider studNomineesProvider = null;
	private static final String[][] STUDNOMINEESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{StudNomineesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.StudNominee"},
		{"#{StudNomineesProvider.rowVariable}", "studNominee"},
		{"#{StudNomineesProvider.array}", "#{DsadsaDetailsView.getStudNominees.result.studNominees}"},
	};
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetStudNominees_WSC getGetStudNominees()  {
		if (getStudNominees == null) {
		    getStudNominees = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetStudNominees_WSC)resolveExpression("#{GetStudNominees}");
		}
	
	    resolveDataBinding(GETSTUDNOMINEES_PROPERTY_BINDINGS, getStudNominees, "getStudNominees", false, false);
		return getStudNominees;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getStudNomineesProvider()  {
		if (studNomineesProvider == null) {
		    studNomineesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{StudNomineesProvider}");
		}
	
	    resolveDataBinding(STUDNOMINEESPROVIDER_PROPERTY_BINDINGS, studNomineesProvider, "studNomineesProvider", false, false);
		return studNomineesProvider;
	}

	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.GetAllowanceDetails_WSC getAllowanceDetails = null;
	
	private static final String[][] GETALLOWANCEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getAllowanceDetails.authCredentials.requiresAuth}", "true" },
		{ "#{getAllowanceDetails.autoRefresh}", "false" },
		{ "#{getAllowanceDetails.parameters.getAllowanceDetails.stud_crse_year_id_in}", "#{DsapaymentsView.studentPrimaryKeys.stud_crse_year_id}" },
		{ "#{getAllowanceDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
		{ "#{getAllowanceDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
		{ "#{getAllowanceDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getAllowanceDetails_WSD" }, };
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider allowanceDetailsProvider2 = null;
	private static final String[][] ALLOWANCEDETAILSPROVIDER2_PROPERTY_BINDINGS = new String[][] {
		{"#{AllowanceDetailsProvider2.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.allowanceDetail"},
		{"#{AllowanceDetailsProvider2.rowVariable}", "allowanceDetail"},
		{"#{AllowanceDetailsProvider2.array}", "#{DsadsaDetailsView.getAllowanceDetails.result.allowanceDetails}"},
	};
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.GetAllowanceDetails_WSC getGetAllowanceDetails() {
		if (getAllowanceDetails == null) {
			getAllowanceDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.GetAllowanceDetails_WSC) resolveExpression(
					"#{GetAllowanceDetails}");
		}

		resolveDataBinding(GETALLOWANCEDETAILS_PROPERTY_BINDINGS, getAllowanceDetails, "getAllowanceDetails", false, false);
		return getAllowanceDetails;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getAllowanceDetailsProvider2()  {
		if (allowanceDetailsProvider2 == null) {
		    allowanceDetailsProvider2 = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{AllowanceDetailsProvider2}");
		}
	
	    resolveDataBinding(ALLOWANCEDETAILSPROVIDER2_PROPERTY_BINDINGS, allowanceDetailsProvider2, "allowanceDetailsProvider2", false, false);
		return allowanceDetailsProvider2;
	}


	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.GetPaymentDetails_WSC getPaymentDetails = null;

	private static final String[][] GETPAYMENTDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getPaymentDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getPaymentDetails.autoRefresh}", "false" },
			{ "#{getPaymentDetails.parameters.getPaymentDetails.stud_crse_year_id_in}", "#{DsapaymentsView.studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{getPaymentDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getPaymentDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getPaymentDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getPaymentDetails_WSD" }, };
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider receiptsPaymentDetailsProvider = null;
	private static final String[][] RECEIPTSPAYMENTDETAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReceiptsPaymentDetailsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.paymentDetail"},
		{"#{ReceiptsPaymentDetailsProvider.rowVariable}", "paymentDetail"},
		{"#{ReceiptsPaymentDetailsProvider.array}", "#{DsadsaDetailsView.getPaymentDetails.result.paymentDetails}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.GetDisabilityTypesDD_WSC getDisabilityTypesDD = null;
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider fullDisabilityTypeDDProvider = null;
	private static final String[][] FULLDISABILITYTYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{fullDisabilityTypeDDProvider.rowVariable}", "disabilityTypeDD"},
		{"#{fullDisabilityTypeDDProvider.valueBinding}", "#{disabilityTypeDD.value}"},
		{"#{fullDisabilityTypeDDProvider.labelBinding}", "#{disabilityTypeDD.label}"},
		{"#{fullDisabilityTypeDDProvider.array}", "#{DsadsaDetailsView.getDisabilityTypesDD.result.getDisabilityTypesDDResponse.disabilityTypeDD}"},
	};
	private static final String[][] GETDISABILITYTYPESDD_PROPERTY_BINDINGS = new String[][] {
		{"#{getDisabilityTypesDD.authCredentials.authenticationMethod}", "1"},
		{"#{getDisabilityTypesDD.authCredentials.requiresAuth}", "true"},
		{"#{getDisabilityTypesDD.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getDisabilityTypesDD_WSD"},
		{"#{getDisabilityTypesDD.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDisabilityTypesDD.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDisabilityTypesDD.parameters.getDisabilityTypesDD.getDisabilityTypesDD.studRefNo}", "#{DsadsaDetailsView.studentPrimaryKeys.stud_ref_no}"},
		{"#{getDisabilityTypesDD.parameters.getDisabilityTypesDD.getDisabilityTypesDD.sessionCode}", "#{DsadsaDetailsView.studentPrimaryKeys.session_code}"},
	};
	private java.lang.Boolean isMaxAmountDisabled = true;
	private static final String[][] SELECTEDDSATYPE_PROPERTY_BINDINGS = new String[][] {
		{"#{selectedDSAType.type}", "#{allowanceSummarie.DSAType}"},
		{"#{selectedDSAType.maximum}", "#{allowanceSummarie.maximum}"},
		{"#{selectedDSAType.paid}", "#{allowanceSummarie.paid}"},
		{"#{selectedDSAType.available}", "#{allowanceSummarie.available}"},
		{"#{selectedDSAType.typeId}", "#{allowanceSummarie.DSATypeId}"},
	};
	private static final String[][] SELECTEDALLOWANCE_PROPERTY_BINDINGS = new String[][] {
		{"#{selectedAllowance.id}", "#{allowance.ID}"},
		{"#{selectedAllowance.category}", "#{allowance.category}"},
		{"#{selectedAllowance.amount}", "#{allowance.amount}"},
		{"#{selectedAllowance.nmphTypeOfSupport}", "#{allowance.nmphTypeOfSupport}"},
		{"#{selectedAllowance.nmphRecommendedProvider}", "#{allowance.nmphRecommendedProvider}"},
		{"#{selectedAllowance.nmphHourlyRate}", "#{allowance.nmphHourlyRate}"},
		{"#{selectedAllowance.nmphHours}", "#{allowance.nmphHours}"},
		{"#{selectedAllowance.nmphWeeks}", "#{allowance.nmphWeeks}"},
		{"#{selectedAllowance.travelJourneys}", "#{allowance.travelJourneys}"},
		{"#{selectedAllowance.travelCosts}", "#{allowance.travelCosts}"},
		{"#{selectedAllowance.travelWeeks}", "#{allowance.travelWeeks}"},
		{"#{selectedAllowance.travelRecommendedProvider}", "#{allowance.travelRecommendedProvider}"},
		{"#{selectedAllowance.travelProviderId}", "#{allowance.travelProviderId}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsaAppStatusProvider = null;
	private static final String[][] DSAAPPSTATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{dsaAppStatusProvider.rowVariable}", "DSAAppStatusDD"},
		{"#{dsaAppStatusProvider.valueBinding}", "#{DSAAppStatusDD.value}"},
		{"#{dsaAppStatusProvider.labelBinding}", "#{DSAAppStatusDD.label}"},
		{"#{dsaAppStatusProvider.array}", "#{DsadsaDetailsView.getDSADetails_DDInfo.result.DSAAppStatusDD}"},
	};
	private static final String[][] SETPERSONALDETAILS_PROPERTY_BINDINGS = new String[][] {
		{"#{setPersonalDetails.authCredentials.requiresAuth}", "true"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dsa_app_id_in}", "#{DsadsaDetailsView.getPersonalDetails.result.id_out}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.disability_type_id_in}", "#{DsadsaDetailsView.personalDetails.disability}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.date_application_received_in}", "#{DsadsaDetailsView.personalDetails.appReceived}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.priority_app_in}", "#{DsadsaDetailsView.personalDetails.priorityApp}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.referred_flag_in}", "#{DsadsaDetailsView.personalDetails.referred}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.date_ref_access_centre_in}", "#{DsadsaDetailsView.getPersonalDetails.result.personalDetails.date_ref_access_centre_out}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dsa_referral_reason_id_in}", "#{DsadsaDetailsView.getPersonalDetails.result.personalDetails.dsa_referral_reason_id_out}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.assessment_centre_id_in}", "#{DsadsaDetailsView.getPersonalDetails.result.personalDetails.assessment_centre_id_out}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.rejected_in}", "#{DsadsaDetailsView.personalDetails.rejected}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dsa_rejection_reason_id_in}", "#{DsadsaDetailsView.personalDetails.rejectedReason}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.consent_ticked_in}", "#{DsadsaDetailsView.personalDetails.consent}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.other_information_in}", "#{DsadsaDetailsView.personalDetails.otherInfo}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dsa_student_type_id_in}", "#{DsadsaDetailsView.personalDetails.studType}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.needs_assessor_in}", "#{DsadsaDetailsView.personalDetails.needsAssessor}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.date_assess_rep_received_in}", "#{DsadsaDetailsView.personalDetails.assReportReceived}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.date_assess_rep_processed_in}", "#{DsadsaDetailsView.personalDetails.assReportProcessed}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.assessor_hourly_rate_in}", "#{DsadsaDetailsView.personalDetails.hourlyRate}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.processing_days_in}", "#{DsadsaDetailsView.personalDetails.timeTaken}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.assess_fee_amount_in}", "#{DsadsaDetailsView.personalDetails.assessFee}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.more_info_req_in}", "#{DsadsaDetailsView.personalDetails.reqInfo}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.exceptional_case_in}", "#{DsadsaDetailsView.personalDetails.exceptionalCase}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.part_time_course_in}", "#{DsadsaDetailsView.personalDetails.partTime}"},
		{"#{setPersonalDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setPersonalDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setPersonalDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:setPersonalDetails_WSD"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dsa_app_status_in}", "#{DsadsaDetailsView.personalDetails.applicationStatus}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.is_online_in}", "#{DsadsaDetailsView.personalDetails.isOnline}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_hearing_impairment_in}", "#{DsadsaDetailsView.personalDetails.disHearingImpairment}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_learning_difficulty_in}", "#{DsadsaDetailsView.personalDetails.disLearningDifficulty}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_long_standing_illness_in}", "#{DsadsaDetailsView.personalDetails.disLongStandingIllness}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_mental_health_cond_in}", "#{DsadsaDetailsView.personalDetails.disMentalHealthCond}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_phys_impairment_in}", "#{DsadsaDetailsView.personalDetails.disPhysImpairment}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_soc_or_comms_impairment_in}", "#{DsadsaDetailsView.personalDetails.disSocOrCommsImpairment}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_visual_impairment_in}", "#{DsadsaDetailsView.personalDetails.disVisualImpairment}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_not_listed_in}", "#{DsadsaDetailsView.personalDetails.disNotListed}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.dis_other_disability_in}", "#{DsadsaDetailsView.personalDetails.disOtherDisability}"},
		{"#{setPersonalDetails.parameters.setPersonalDetails.extension_end_date_in}", "#{DsadsaDetailsView.personalDetails.extensionEndDate}"},
	};
	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.GetPaymentDetails_WSC getGetPaymentDetails() {
		if (getPaymentDetails == null) {
			getPaymentDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.GetPaymentDetails_WSC) resolveExpression("#{GetPaymentDetails}");
		}

		resolveDataBinding(GETPAYMENTDETAILS_PROPERTY_BINDINGS, getPaymentDetails, "getPaymentDetails", false, false);
		return getPaymentDetails;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getReceiptsPaymentDetailsProvider()  {
		if (receiptsPaymentDetailsProvider == null) {
		    receiptsPaymentDetailsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{ReceiptsPaymentDetailsProvider}");
		}
	
	    resolveDataBinding(RECEIPTSPAYMENTDETAILSPROVIDER_PROPERTY_BINDINGS, receiptsPaymentDetailsProvider, "receiptsPaymentDetailsProvider", false, false);
		return receiptsPaymentDetailsProvider;
	}
	
	
	/*
	 * ************************************************************************************************************* 
	 * The following methods provide various getters and setters for the various actions, associated with the view
	 * *************************************************************************************************************
	 */

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCategoriesProvider() {
		if (categoriesProvider == null) {
			categoriesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{CategoriesProvider}");
		}

		resolveDataBinding(CATEGORIESPROVIDER_PROPERTY_BINDINGS, categoriesProvider, "categoriesProvider", false, false);
		return categoriesProvider;
	}

	public String createClientSideError() {
		this.createMessage(this.getClientError().getTitle(), this.getClientError().getStyle(), this.getClientError().getMessage());
		this.setIsClientSideMessageRequested(true);
		return null;
	}

	public String createDefaultApplication() {
		this.getInsertDefaultDSAApplication().getParameters().getInsertDefaultDSAApplication().setStud_ref_no_in(this.getStudentPrimaryKeys().getStud_ref_no());
		this.getInsertDefaultDSAApplication().getParameters().getInsertDefaultDSAApplication().setSession_code_in(this.getStudentPrimaryKeys().getSession_code());
		this.getInsertDefaultDSAApplication().getParameters().getInsertDefaultDSAApplication()
				.setLast_updated_by(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
		this.getInsertDefaultDSAApplication().refresh();
		this.getInsertDefaultDSAApplication().getParameters().getInsertDefaultDSAApplication().setStud_ref_no_in(null);
		this.getInsertDefaultDSAApplication().getParameters().getInsertDefaultDSAApplication().setSession_code_in(null);
		this.getInsertDefaultDSAApplication().getParameters().getInsertDefaultDSAApplication().setLast_updated_by(null);
		this.getGetPersonalDetails().getParameters().getGetPersonalDetails().setStud_ref_no_in(this.getStudentPrimaryKeys().getStud_ref_no());
		this.getGetPersonalDetails().getParameters().getGetPersonalDetails().setSession_code_in(this.getStudentPrimaryKeys().getSession_code());
		this.getGetPersonalDetails().refresh();

		return null;
	}

	public String insertAllowance() { 
		this.getInsertAllowanceDetails().refresh();
		this.getGetAllowanceSummary().refresh();
		this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().setCategory_id_in(null);
		this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().setMax_amt_in(null);
		return null;
	}

	public String removeAllowance() {
		this.getDeleteAllowanceDetails().refresh();
		this.getGetAllowanceSummary().refresh();
		this.getSetAllowanceDetails().getParameters().getSetAllowanceDetails().setDsa_all_id_in(null);
		this.getSetAllowanceDetails().getParameters().getSetAllowanceDetails().setCategory_id_in(null);
		this.getSetAllowanceDetails().getParameters().getSetAllowanceDetails().setMax_amt_in(null);
		this.getDeleteAllowanceDetails().getParameters().getDeleteAllowanceDetails().setId_in(null);
		return null;
	}

	public String showAllowance() {
		/*
		log("Method - showAllowance");
		log("nmphHourlyRate " + this.getSelectedAllowance().getNmphHourlyRate());
		log("nmphHours " + this.getSelectedAllowance().getNmphHours());
		log("nmphRecommendedProvider " + this.getSelectedAllowance().getNmphRecommendedProvider());
		log("nmphWeeks " + this.getSelectedAllowance().getNmphWeeks());
	
		log("travel_journeys " + this.getSelectedAllowance().getTravelJourneys());
		log("travel_costs " + this.getSelectedAllowance().getTravelCosts());
		log("travel_weeks " + this.getSelectedAllowance().getTravelWeeks());
		log("travel_recommended_provider " + this.getSelectedAllowance().getTravelRecommendedProvider());
		log("travel_provider_id " + this.getSelectedAllowance().getTravelProviderId());
		*/
		
		this.getUpdateAllowanceDetails().getResult().setError_boolean(null);
		this.getUpdateAllowanceDetails().getResult().setError_text(null);

		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setDsa_all_id_in(this.getSelectedAllowance().getId());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setMax_amt_in(this.getSelectedAllowance().getAmount());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setCategory(this.getSelectedAllowance().getCategory());
		
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setNmph_type_of_support_in(this.getSelectedAllowance().getNmphTypeOfSupport());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setNmph_hourly_rate_in(this.getSelectedAllowance().getNmphHourlyRate());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setNmph_hours_in(this.getSelectedAllowance().getNmphHours());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setNmph_recommended_provider_in(this.getSelectedAllowance().getNmphRecommendedProvider());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setNmph_weeks_in(this.getSelectedAllowance().getNmphWeeks());		

		this.getDeleteAllowanceDetails().getParameters().getDeleteAllowanceDetails().setId_in(this.getSelectedAllowance().getId());
		
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setTravel_costs_in(this.getSelectedAllowance().getTravelCosts());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setTravel_journeys_in(this.getSelectedAllowance().getTravelJourneys());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setTravel_provider_id_in(this.getSelectedAllowance().getTravelProviderId());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setTravel_recommended_provider_in(this.getSelectedAllowance().getTravelRecommendedProvider());
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setTravel_weeks_in(this.getSelectedAllowance().getTravelWeeks());
		
		return null;
	}

	public String showTypeAllowances() {
		/*
		log("Method - showTypeAllowances");
		log("getSelectedDSAType: " + this.getSelectedDSAType().getType());
		log("getSelectedDSATypeId: " + this.getSelectedDSAType().getTypeId());
		*/
		
		String dsaTypeId = this.getSelectedDSAType().getTypeId(); 		
		if (dsaTypeId != null && dsaTypeId.equals("3")) {
			//log("NMPH Selected");
			this.setNmphSelected(true);
			this.setTravelSelected(false);
			this.setIsMaxAmountDisabled(true);
		}
		else if (dsaTypeId != null && dsaTypeId.equals("4")) {
			//log("Travel Selected");
			this.setNmphSelected(false);
			this.setTravelSelected(true);
			this.setIsMaxAmountDisabled(true);
		}		
		else {
			this.setNmphSelected(false);
			this.setTravelSelected(false);
			this.setIsMaxAmountDisabled(false);
		}
		
		this.getShowAllowanceRecords().getParameters().getShowAllowanceRecord().setType_id_in(this.getSelectedDSAType().getType());
		this.getShowAllowanceRecords().refresh();
		return null;
	}

	public String updateAllowance() {

		this.getUpdateAllowanceDetails().refresh();
		this.getGetAllowanceSummary().refresh();
		this.getDeleteAllowanceDetails().getParameters().getDeleteAllowanceDetails().setId_in(null);

		return null;
	}

	public String updatePersonalDetails() {

		this.getSetPersonalDetails().refresh();

		// When update button is clicked check to find if record has been updated successfully.
		// If so, refresh the getter service.
		if (isPersonalDetailsSuccessfullyUpdated()) {
			this.setIsReferralToBeRefreshed(true);
			this.getGetPersonalDetails().refresh();
			this.updatePersonalDetailsBean();
		}

		return null;
	}

	public String resetAllowanceOutput() {
		resetServiceErrors();
		this.getInsertAllowanceDetails().getResult().setRow_count("0");

		return null;
	}

	/**
	 * Resets referral values
	 * 
	 * @return String
	 */
	public String resetReferralValues() {

		Boolean referred = this.getPersonalDetails().getReferred();

		if (!referred) {
			this.getGetPersonalDetails().getResult().getPersonalDetails().setDsa_referral_reason_id_out(null);
			this.getGetPersonalDetails().getResult().getPersonalDetails().setAssessment_centre_id_out(null);
			this.getGetPersonalDetails().getResult().getPersonalDetails().setDate_ref_access_centre_out(null);

			this.setIsReferralToBeRefreshed(false);
		} else {
			if (this.getGetPersonalDetails().getResult().getPersonalDetails().getDate_ref_access_centre_out() == null) {
				this.setIsReferralToBeRefreshed(true);
			}
		}

		return null;
	}

	public String enableCategory() {
		try {
			this.setTypeId(this.getDSACategory_DDInfo.getParameters().getGetDSACategory_DDInfo().getDsa_type_id());

			if (this.getTypeId().equalsIgnoreCase("0")) {
				this.setTypeSelected(false);
				this.setNmphSelected(false);
				this.setTravelSelected(false);
				this.setIsMaxAmountDisabled(false);
			} else {
				this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().setCategory_id_in(null);
				this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().setMax_amt_in("0");
				this.setTypeSelected(true);
				this.getDSACategory_DDInfo.refresh();
			}
			
			// Equipment Software and Accessories (ESA)
			if (this.getTypeId().equalsIgnoreCase("1")) {				
				//log("Type Selected is 1 - ESA");				
				this.setNmphSelected(false);
				this.setTravelSelected(false);
				this.setIsMaxAmountDisabled(false);
			}
			// Consumables
			else if (this.getTypeId().equalsIgnoreCase("2")) {
				//log("Type Selected is 2 - Consumables");
				this.setNmphSelected(false);
				this.setTravelSelected(false);
				this.setIsMaxAmountDisabled(false);
			}
			// NMPH
			else if (this.getTypeId().equalsIgnoreCase("3")) {
				//log("Type Selected is 3 - NMPH");
				this.setNmphSelected(true);
				this.setTravelSelected(false);
				this.setIsMaxAmountDisabled(true);
			}
			// Travel Expenses
			else if (this.getTypeId().equalsIgnoreCase("4")) {
				//log("Type Selected is 4 - Travel");
				this.setNmphSelected(false);
				this.setTravelSelected(true);
				this.setIsMaxAmountDisabled(true);
			}			
			else {
				this.setNmphSelected(false);
				this.setTravelSelected(false);
			}			

		} catch (Exception e) {
			log(e.getMessage());
		}

		return null;
	}

	/**
	 * Clears the success message from the getUpdateAllowanceDetails
	 * 
	 * @return String
	 */
	public String clearMessageAction() {

		if (this.getUpdateAllowanceDetails().getResult().getError_text() != null 
				&& !this.getUpdateAllowanceDetails().getResult().getError_text().equalsIgnoreCase("")) {
			this.getUpdateAllowanceDetails().getResult().setError_text("");
		}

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
		this.checkPKeysBean();
		this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().setIsDSALimitOverrideSet(false);
		this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setIsDSALimitOverrideSet(false);

		if (!this.getNeedsRefresh()) {
			this.getIsNeedsAssessmentReportRequired().refresh();
			this.getGetDSAStudentAllowanceLimits().refresh();
			this.getGetAllowanceSummary().refresh();
			this.getGetStudNominees().refresh();
			this.getGetAllowanceDetails().refresh();
			this.getGetPaymentDetails().refresh();
		} else {
			this.getDeleteAllowanceDetails().getResult().setError_boolean("false");
			this.getDeleteAllowanceDetails().getResult().setError_text(null);
		}
		// Defect 12 - EJW - initiates another refresh on session change
		setNeedsRefresh(true);

		this.refreshPersonalDetailsService();
		if (isPersonalDetailsSuccessfullyUpdated()) {
			this.updatePersonalDetailsBean();
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#beforeRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetClientSideMessage();
		this.resetServiceErrors();
		this.setTypeSelected(false);
		//this.setNmphSelected(false);
	}

	/*
	 * ****************************************************************************** 
	 * The following methods provide various processing operations for the view
	 * ******************************************************************************
	 */

	/**
	 * This service ensures that the getPersonaldetails service is refreshed only when the inputs are available within
	 * the StudentPKeys bean
	 */
	private void refreshPersonalDetailsService() {

		if (this != null && this.getIsReferralToBeRefreshed()) {
			
			this.getGetDisabilityTypesDD().refresh();

			this.getGetPersonalDetails().getParameters().getGetPersonalDetails().setStud_ref_no_in(this.getStudentPrimaryKeys().getStud_ref_no());
			this.getGetPersonalDetails().getParameters().getGetPersonalDetails().setSession_code_in(this.getStudentPrimaryKeys().getSession_code());
			this.getGetPersonalDetails().refresh();
		}

	}

	private void refreshDDServices() {
		this.getGetDSADetails_DDInfo().refresh();		
		
		this.getGetDisabilityTypesDD().refresh();
	}

	/**
	 * @return successfulUpdate
	 */
	private boolean isPersonalDetailsSuccessfullyUpdated() {
		boolean successfulUpdate = false;
		if (this.getSetPersonalDetails().getResult().getRow_count_da() != null && this.getSetPersonalDetails().getResult().getError_boolean() != null) {
			boolean updatedDSA = this.getSetPersonalDetails().getResult().getRow_count_da().equalsIgnoreCase("1");
			boolean errorPresent = this.getSetPersonalDetails().getResult().getError_boolean().equalsIgnoreCase("true");
			successfulUpdate = updatedDSA && (!errorPresent);
		} else {
			successfulUpdate = true;
		}
		return successfulUpdate;
	}

	/**
	 * This service copies the output of the getPersonaldetails service to the Personal Details bean
	 */
	private void updatePersonalDetailsBean() {
		com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpersonaldetails_wsd.PersonalDetails pd = this.getGetPersonalDetails().getResult().getPersonalDetails();
		this.getPersonalDetails().setAppReceived(pd.getDate_application_received_out());
		this.getPersonalDetails().setPriorityApp(pd.getPriority_app_out());
		this.getPersonalDetails().setDisability(pd.getDisability_type_id_out());
		this.getPersonalDetails().setReferralDate(pd.getDate_ref_access_centre_out());
		this.getPersonalDetails().setReferred(pd.getReferred_flag_out());
		this.getPersonalDetails().setReferralReason(pd.getDsa_referral_reason_id_out());
		this.getPersonalDetails().setReferredTo(pd.getAssessment_centre_id_out());
		this.getPersonalDetails().setRejected(pd.getRejected_out());
		this.getPersonalDetails().setRejectedReason(pd.getDsa_rejection_reason_id_out());
		this.getPersonalDetails().setConsent(pd.getConsent_ticked_out());
		this.getPersonalDetails().setOtherInfo(pd.getOther_information_out());
		this.getPersonalDetails().setStudType(pd.getDsa_student_type_id_out());
		this.getPersonalDetails().setPartTime(pd.getPart_time_course_out());
		this.getPersonalDetails().setNeedsAssessor(pd.getNeeds_assessor_out());
		this.getPersonalDetails().setAssReportReceived(pd.getDate_assess_rep_received_out());
		this.getPersonalDetails().setAssReportProcessed(pd.getDate_assess_rep_processed_out());
		this.getPersonalDetails().setHourlyRate(pd.getAssessor_hourly_rate_out());
		this.getPersonalDetails().setTimeTaken(pd.getProcessing_days_out());
		this.getPersonalDetails().setAssessFee(pd.getAssess_fee_amount_out());
		this.getPersonalDetails().setReqInfo(pd.getMore_info_req_out());
		this.getPersonalDetails().setExceptionalCase(pd.getExceptional_case_out());
		this.getPersonalDetails().setRejectionReasonVal(pd.getRejection_reason_out());
		this.getPersonalDetails().setAssessmentCentreVal(pd.getAssessment_centre_out());
		this.getPersonalDetails().setDisabilityTypeVal(pd.getDisability_type_out());
		this.getPersonalDetails().setReferralReasonVal(pd.getReferral_reason_out());
		this.getPersonalDetails().setStudentTypeVal(pd.getStudent_type_out());
		this.getPersonalDetails().setApplicationStatus(pd.getDsa_app_status_out());
		this.getPersonalDetails().setIsOnline(pd.getIs_online_out());		
		this.getPersonalDetails().setDisHearingImpairment(pd.getDis_hearing_impairment_out());
		this.getPersonalDetails().setDisLearningDifficulty(pd.getDis_learning_difficulty_out());
		this.getPersonalDetails().setDisLongStandingIllness(pd.getDis_long_standing_illness_out());
		this.getPersonalDetails().setDisMentalHealthCond(pd.getDis_mental_health_cond_out());
		this.getPersonalDetails().setDisNotListed(pd.getDis_not_listed_out());
		this.getPersonalDetails().setDisOtherDisability(pd.getDis_other_disability_out());
		this.getPersonalDetails().setDisPhysImpairment(pd.getDis_phys_impairment_out());
		this.getPersonalDetails().setDisSocOrCommsImpairment(pd.getDis_soc_or_comms_impairment_out());
		this.getPersonalDetails().setDisVisualImpairment(pd.getDis_visual_impairment_out());			
		this.getPersonalDetails().setExtensionEndDate(pd.getExtension_end_date_out());		
	}

	/**
	 * This method determines whether the StudentPKeys bean needs refreshed due to the values having not been created by
	 * the default view services
	 */
	private void checkPKeysBean() {
		if (this.getStudentPrimaryKeys().getStud_ref_no() == null) {
			this.setNeedsRefresh(true);
		} else {
			this.setNeedsRefresh(false);
		}
	}

	/**
	 * This method clears the error output fields of any appropriate services
	 */
	private void resetServiceErrors() {
		this.getGetPersonalDetails().getResult().setError_boolean("false");
		this.getGetPersonalDetails().getResult().setError_text(null);
		this.getGetAllowanceSummary().getResult().setError_boolean("false");
		this.getGetAllowanceSummary().getResult().setError_text(null);
		this.getGetDSAStudentAllowanceLimits().getResult().setError_boolean("false");
		this.getGetDSAStudentAllowanceLimits().getResult().setError_text(null);
		this.getInsertDefaultDSAApplication().getResult().setError_boolean("false");
		this.getInsertDefaultDSAApplication().getResult().setError_text(null);
		this.getDeleteAllowanceDetails().getResult().setError_boolean("false");
		this.getDeleteAllowanceDetails().getResult().setError_text(null);
		this.getSetPersonalDetails().getResult().setError_boolean("false");
		this.getSetPersonalDetails().getResult().setError_text(null);
		this.getSetAllowanceDetails().getResult().setError_boolean("false");
		this.getSetAllowanceDetails().getResult().setError_text(null);
		this.getInsertAllowanceDetails().getResult().setError_boolean("false");
		this.getInsertAllowanceDetails().getResult().setError_text(null);
	}

	/**
	 * This method clears the fields used for creating client side messages
	 */
	private void resetClientSideMessage() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * This method is used to create the java script tag from the three parameters
	 * 
	 * @param title
	 * @param style
	 * @param message
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
		this.setIsClientSideMessageRequested(true);
	}

	/**
	 * Action Event Handler for the control with id='btnCancelAddAllowance'
	 */
	public String btnCancelAddAllowance_action() {
		this.getInsertAllowanceDetails().getResult().setError_text(null);
		this.getInsertAllowanceDetails().getResult().setValidationMessage(null);
		return null;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.GetDisabilityTypesDD_WSC getGetDisabilityTypesDD()  {
		if (getDisabilityTypesDD == null) {
		    getDisabilityTypesDD = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdisabilitytypesdd_wsd.GetDisabilityTypesDD_WSC)resolveExpression("#{GetDisabilityTypesDD}");
		}
	
	    resolveDataBinding(GETDISABILITYTYPESDD_PROPERTY_BINDINGS, getDisabilityTypesDD, "getDisabilityTypesDD", false, false);
		return getDisabilityTypesDD;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getFullDisabilityTypeDDProvider()  {
		if (fullDisabilityTypeDDProvider == null) {
		    fullDisabilityTypeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{FullDisabilityTypeDDProvider}");
		}
	
	    resolveDataBinding(FULLDISABILITYTYPEDDPROVIDER_PROPERTY_BINDINGS, fullDisabilityTypeDDProvider, "fullDisabilityTypeDDProvider", false, false);
		return fullDisabilityTypeDDProvider;
	}

	public java.lang.Boolean getIsMaxAmountDisabled()  {
		
		return isMaxAmountDisabled;
	}

	public void setIsMaxAmountDisabled(java.lang.Boolean isMaxAmountDisabled)  {
		this.isMaxAmountDisabled = isMaxAmountDisabled;
	}

	
	private String multiplyAndRound(String nmphHourlyRateString, String nmphHoursString, String nmphWeeksString) {
		double nmphHourlyRateDouble, nmphHoursDouble, nmphWeeksDouble;
		
		try {
			nmphHourlyRateDouble = Double.parseDouble(nmphHourlyRateString);
			nmphHoursDouble = Double.parseDouble(nmphHoursString);
			nmphWeeksDouble = Double.parseDouble(nmphWeeksString);
		} 
		catch (NumberFormatException e) {
			return "0";
		}
		
		double maxAmount = nmphHourlyRateDouble * nmphHoursDouble * nmphWeeksDouble;
		// Round to 2 decimal places
		DecimalFormat df = new DecimalFormat("#0.00");
		String maxAmountRounded = df.format(maxAmount);				
		return maxAmountRounded;
	}
	
	
	private void maxAmountCalculationNMPH() {
		//log("maxAmountCalculationNMPH");
		String nmphHourlyRate = this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().getNmph_hourly_rate_in();
	    String nmphHours = this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().getNmph_hours_in();
	    String nmphWeeks = this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().getNmph_weeks_in();	
	    
	    //log("nmphHourlyRate: " + nmphHourlyRate);
	    //log("nmphHours: " + nmphHours);
	    //log("nmphWeeks: " + nmphWeeks);
	    
	    String maxAmountTotal = multiplyAndRound(nmphHourlyRate, nmphHours, nmphWeeks);
	    this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().setMax_amt_in(maxAmountTotal);
	}
	
	
	private void maxAmountCalculationTravel() {
		//log("maxAmountCalculationTravel");				
		String returnJourneysPerWeek = this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().getTravel_journeys_in();
	    String numberOfWeeks = this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().getTravel_weeks_in();
	    String costPerReturnJourney = this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().getTravel_costs_in();
	    
	    //log("returnJourneysPerWeek: " + returnJourneysPerWeek);
	    //log("numberOfWeeks: " + numberOfWeeks);
	    //log("costPerReturnJourney: " + costPerReturnJourney);
	    
	    String maxAmountTotal = multiplyAndRound(returnJourneysPerWeek, numberOfWeeks, costPerReturnJourney);
	    this.getInsertAllowanceDetails().getParameters().getInsertAllowanceDetails().setMax_amt_in(maxAmountTotal);
	}

	
	public String maxAmountCalculation() {
	    //log("maxAmountCalculation");
		if (this.getNmphSelected() == true) {
			this.maxAmountCalculationNMPH();
		}
		else if (this.getTravelSelected() == true) {
			this.maxAmountCalculationTravel();
		}	    
		return null;
	}

	
	private void maxAmountUpdateCalculationNMPH() {
		//log("maxAmountUpdateCalculationNMPH");
	    String nmphHourlyRate = this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().getNmph_hourly_rate_in();
	    String nmphHours = this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().getNmph_hours_in();
	    String nmphWeeks = this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().getNmph_weeks_in();
	    
	    //log("nmphHourlyRate: " + nmphHourlyRate);
	    //log("nmphHours: " + nmphHours);
	    //log("nmphWeeks: " + nmphWeeks);
	    
	    String maxAmountTotal = multiplyAndRound(nmphHourlyRate, nmphHours, nmphWeeks);
	    this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setMax_amt_in(maxAmountTotal);
	}

	
	private void maxAmountUpdateCalculationTravel() {
		//log("maxAmountUpdateCalculationTravel");
		String returnJourneysPerWeek = this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().getTravel_journeys_in();
	    String numberOfWeeks = this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().getTravel_weeks_in();
	    String costPerReturnJourney = this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().getTravel_costs_in();
	    
	    //log("returnJourneysPerWeek: " + returnJourneysPerWeek);
	    //log("numberOfWeeks: " + numberOfWeeks);
	    //log("costPerReturnJourney: " + costPerReturnJourney);
	    
	    String maxAmountTotal = multiplyAndRound(returnJourneysPerWeek, numberOfWeeks, costPerReturnJourney);
	    this.getUpdateAllowanceDetails().getParameters().getUpdateAllowanceDetails().setMax_amt_in(maxAmountTotal);
	}	

	
	public String maxAmountUpdateCalculation() {
	    //log("maxAmountUpdateCalculation");
	    
		if (this.getNmphSelected() == true) {
			this.maxAmountUpdateCalculationNMPH();
		}
		else if (this.getTravelSelected() == true) {
			this.maxAmountUpdateCalculationTravel();
		}	    	    
		return null;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsaAppStatusProvider()  {
		if (dsaAppStatusProvider == null) {
		    dsaAppStatusProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{DsaAppStatusProvider}");
		}
	
	    resolveDataBinding(DSAAPPSTATUSPROVIDER_PROPERTY_BINDINGS, dsaAppStatusProvider, "dsaAppStatusProvider", false, false);
		return dsaAppStatusProvider;
	}
	
}
