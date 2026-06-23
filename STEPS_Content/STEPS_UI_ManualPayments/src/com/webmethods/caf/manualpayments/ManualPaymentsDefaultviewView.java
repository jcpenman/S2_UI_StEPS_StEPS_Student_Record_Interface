/**
 * 
 */
package com.webmethods.caf.manualpayments;

import java.text.NumberFormat;

import com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.AwardInstalment;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class ManualPaymentsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.manualpayments.ManualPayments manualPayments = null;
	private java.lang.String stud_crse_year_id;
	private String userName;
	private java.lang.Boolean editableAwards;
	private com.webmethods.caf.manualpayments.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.Boolean instalmentSelected;
	private com.webmethods.caf.manualpayments.SelectedAwardInstalment selectedAwardInstalment = null;
	private com.webmethods.caf.manualpayments.ShowNetIncomeScript showNetIncomeScript = null;
	private java.lang.String selectedAwardId;
	private java.lang.Boolean adhocTypesAllowed;
	private com.webmethods.caf.manualpayments.AddInstalmentControl addInstalmentControl = null;
	private com.webmethods.caf.manualpayments.EditInstalmentControl editInstalmentControl = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsmenuinfo_wsd.MenuWSC getManualPaymentsMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addaward_wsd.AddAward_WSC addAward = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.AwardInstalment_WSC getAwardInstalments = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addawardinstalment_wsd.AddAwrdInstalment_WSC addAwardInstalment = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.SetAwardInstalmnt_WSC setAwardInstalment = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.GetInfo_WSC getManualPaymentsInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.validateawardinstalment_wsd.ValidAI_WSC validateAwardInstalment = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider paymentDatesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider termDatesProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider studentsAwardTypesProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider adhocTypeDDProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider awardInstalmentsProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{ValidationMessagesProvider.rowVariable}", "validationMessage" },
			{ "#{ValidationMessagesProvider.array}", "#{ManualPaymentsDefaultviewView.validateAwardInstalment.result.validationMessages}" }, };
	private static final String[][] SHOWNETINCOMESCRIPT_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] PAYMENTDATESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{PaymentDatesProvider.rowType}", "java.lang.String" },
			{ "#{PaymentDatesProvider.rowVariable}", "paymentDate" },
			{ "#{PaymentDatesProvider.array}", "#{ManualPaymentsDefaultviewView.getManualPaymentsInfo.result.paymentDates}" }, };
	private static final String[][] ADDINSTALMENTCONTROL_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] EDITINSTALMENTCONTROL_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] TERMDATESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{TermDatesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.Term" },
			{ "#{TermDatesProvider.rowVariable}", "term" }, { "#{TermDatesProvider.array}", "#{ManualPaymentsDefaultviewView.getManualPaymentsInfo.result.termDates.terms}" }, };
	private static final String[][] STUDENTSAWARDTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{StudentsAwardTypesProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.StudentsAwardType" },
			{ "#{StudentsAwardTypesProvider.rowVariable}", "studentsAwardType" }, { "#{StudentsAwardTypesProvider.rowIdBinding}", "#{studentsAwardType.award_id}" },
			{ "#{StudentsAwardTypesProvider.array}", "#{ManualPaymentsDefaultviewView.getManualPaymentsInfo.result.studentsAwardTypes}" }, };
	private static final String[][] AWARDINSTALMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{awardInstalmentsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.AwardInstalment" },
			{ "#{awardInstalmentsProvider.rowVariable}", "awardInstalment" }, { "#{awardInstalmentsProvider.rowIdBinding}", "#{awardInstalment.awardInstalmentId}" },
			{ "#{awardInstalmentsProvider.array}", "#{ManualPaymentsDefaultviewView.getAwardInstalments.result.awardInstalments}" }, };
	private static final String[][] ADHOCTYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{adhocTypeDDProvider.rowVariable}", "adhocTypeDD" },
			{ "#{adhocTypeDDProvider.valueBinding}", "#{adhocTypeDD.value}" }, { "#{adhocTypeDDProvider.labelBinding}", "#{adhocTypeDD.label}" },
			{ "#{adhocTypeDDProvider.array}", "#{ManualPaymentsDefaultviewView.getManualPaymentsMenuInfo.result.adhocTypeDD}" }, };
	private static final String[][] SELECTEDAWARDINSTALMENT_PROPERTY_BINDINGS = new String[][] {
			{ "#{selectedAwardInstalment.awardInstalmentId}", "#{awardInstalment.awardInstalmentId}" }, { "#{selectedAwardInstalment.paymentDueDate}", "#{awardInstalment.date}" },
			{ "#{selectedAwardInstalment.awardType}", "#{awardInstalment.awardType}" }, { "#{selectedAwardInstalment.instalmentAmount}", "#{awardInstalment.instalmentAmount}" },
			{ "#{selectedAwardInstalment.contribution}", "#{awardInstalment.contribution}" }, { "#{selectedAwardInstalment.debt}", "#{awardInstalment.debt}" },
			{ "#{selectedAwardInstalment.netAmount}", "#{awardInstalment.netAmount}" }, { "#{selectedAwardInstalment.status}", "#{awardInstalment.status}" },
			{ "#{selectedAwardInstalment.payeeReference}", "#{awardInstalment.payeeReference}" }, { "#{selectedAwardInstalment.returned}", "#{awardInstalment.returned}" },
			{ "#{selectedAwardInstalment.chaps}", "#{awardInstalment.CHAPS}" }, { "#{selectedAwardInstalment.adhocType}", "#{awardInstalment.adhocType}" }, };
	private java.lang.String selectedAwardType;
	private java.lang.Boolean showPence;
	private static final String[] types = { "SNB", "UGOA", "ISB", "YSB", "UGDA", "SNIE", "SNDA", "SNSPA", "SNCAP" };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETMANUALPAYMENTSINFO_PROPERTY_BINDINGS = new String[][] { { "#{getManualPaymentsInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getManualPaymentsInfo.parameters.getManualPaymentsInfo.stud_crse_year_id_in}", "#{ManualPaymentsDefaultviewView.stud_crse_year_id}" },
			{ "#{getManualPaymentsInfo.autoRefresh}", "false" }, { "#{getManualPaymentsInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getManualPaymentsInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getManualPaymentsInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualPayments.WSD:getManualPaymentsInfo_WSD" }, };
	private static final String[][] GETMANUALPAYMENTSMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getManualPaymentsMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getManualPaymentsMenuInfo.autoRefresh}", "false" },
			{ "#{getManualPaymentsMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualPayments.WSD:getManualPaymentsMenuInfo_WSD" },
			{ "#{getManualPaymentsMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getManualPaymentsMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETAWARDINSTALMENTS_PROPERTY_BINDINGS = new String[][] { { "#{getAwardInstalments.authCredentials.requiresAuth}", "true" },
			{ "#{getAwardInstalments.autoRefresh}", "false" }, { "#{getAwardInstalments.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAwardInstalments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAwardInstalments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualPayments.WSD:getAwardInstalments_WSD" }, };
	private static final String[][] ADDAWARD_PROPERTY_BINDINGS = new String[][] { { "#{addAward.authCredentials.requiresAuth}", "true" },
			{ "#{addAward.parameters.addAward.stud_crse_year_id_in}", "#{ManualPaymentsDefaultviewView.stud_crse_year_id}" },
			{ "#{addAward.parameters.addAward.employee_in}", "#{ManualPaymentsDefaultviewView.userName}" }, { "#{addAward.autoRefresh}", "false" },
			{ "#{addAward.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualPayments.WSD:addAward_WSD" },
			{ "#{addAward.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addAward.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] ADDAWARDINSTALMENT_PROPERTY_BINDINGS = new String[][] { { "#{addAwardInstalment.authCredentials.requiresAuth}", "true" },
			{ "#{addAwardInstalment.parameters.addAwardInstalment.employee_in}", "#{ManualPaymentsDefaultviewView.userName}" }, { "#{addAwardInstalment.autoRefresh}", "false" },
			{ "#{addAwardInstalment.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{addAwardInstalment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addAwardInstalment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualPayments.WSD:addAwardInstalment_WSD" }, };
	private static final String[][] SETAWARDINSTALMENT_PROPERTY_BINDINGS = new String[][] { { "#{setAwardInstalment.authCredentials.requiresAuth}", "true" },
			{ "#{setAwardInstalment.parameters.setAwardInstalment.employee_in}", "#{ManualPaymentsDefaultviewView.userName}" }, { "#{setAwardInstalment.autoRefresh}", "false" },
			{ "#{setAwardInstalment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualPayments.WSD:setAwardInstalment_WSD" },
			{ "#{setAwardInstalment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setAwardInstalment.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] VALIDATEAWARDINSTALMENT_PROPERTY_BINDINGS = new String[][] { { "#{validateAwardInstalment.authCredentials.requiresAuth}", "true" },
			{ "#{validateAwardInstalment.parameters.validateAwardInstalment.stud_crse_year_id_in}", "#{ManualPaymentsDefaultviewView.stud_crse_year_id}" },
			{ "#{validateAwardInstalment.parameters.validateAwardInstalment.employee_in}", "#{ManualPaymentsDefaultviewView.userName}" },
			{ "#{validateAwardInstalment.autoRefresh}", "false" },
			{ "#{validateAwardInstalment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.ManualPayments.WSD:validateAwardInstalment_WSD" },
			{ "#{validateAwardInstalment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateAwardInstalment.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.setEditableAwards(false);
			this.setInstalmentSelected(false);
			this.getShowNetIncomeScript().release();
			this.resetControlBeans();
			this.setAdhocTypesAllowed(false);
			this.setShowPence(true);

			// Extra Code Added
			this.userName = this.getFacesContext().getExternalContext().getUserPrincipal().getName();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.manualpayments.ManualPayments getManualPayments() {
		if (manualPayments == null) {
			manualPayments = (com.webmethods.caf.manualpayments.ManualPayments) resolveExpression("#{ManualPayments}");
		}
		return manualPayments;
	}

	public com.webmethods.caf.manualpayments.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.manualpayments.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public java.lang.String getStud_crse_year_id() {

		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public java.lang.String getSelectedAwardId() {

		return selectedAwardId;
	}

	public void setSelectedAwardId(java.lang.String selectedAwardId) {
		this.selectedAwardId = selectedAwardId;
	}

	public java.lang.String getSelectedAwardType() {

		return selectedAwardType;
	}

	public void setSelectedAwardType(java.lang.String selectedAwardType) {
		this.selectedAwardType = selectedAwardType;
	}

	public java.lang.Boolean getEditableAwards() {

		return editableAwards;
	}

	public void setEditableAwards(java.lang.Boolean editableAwards) {
		this.editableAwards = editableAwards;
	}

	public java.lang.Boolean getInstalmentSelected() {

		return instalmentSelected;
	}

	public void setInstalmentSelected(java.lang.Boolean instalmentSelected) {
		this.instalmentSelected = instalmentSelected;
	}

	public java.lang.Boolean getAdhocTypesAllowed() {

		return adhocTypesAllowed;
	}

	public void setAdhocTypesAllowed(java.lang.Boolean adhocTypesAllowed) {
		this.adhocTypesAllowed = adhocTypesAllowed;
	}

	public java.lang.Boolean getShowPence() {

		return showPence;
	}

	public void setShowPence(java.lang.Boolean showPence) {
		this.showPence = showPence;
	}

	public com.webmethods.caf.manualpayments.SelectedAwardInstalment getSelectedAwardInstalment() {
		if (selectedAwardInstalment == null) {
			selectedAwardInstalment = (com.webmethods.caf.manualpayments.SelectedAwardInstalment) resolveExpression("#{SelectedAwardInstalment}");
		}

		resolveDataBinding(SELECTEDAWARDINSTALMENT_PROPERTY_BINDINGS, selectedAwardInstalment, "selectedAwardInstalment", false, false);
		return selectedAwardInstalment;
	}

	public com.webmethods.caf.manualpayments.ShowNetIncomeScript getShowNetIncomeScript() {
		if (showNetIncomeScript == null) {
			showNetIncomeScript = (com.webmethods.caf.manualpayments.ShowNetIncomeScript) resolveExpression("#{showNetIncomeScript}");
		}

		resolveDataBinding(SHOWNETINCOMESCRIPT_PROPERTY_BINDINGS, showNetIncomeScript, "showNetIncomeScript", false, false);
		return showNetIncomeScript;
	}

	public com.webmethods.caf.manualpayments.AddInstalmentControl getAddInstalmentControl() {
		if (addInstalmentControl == null) {
			addInstalmentControl = (com.webmethods.caf.manualpayments.AddInstalmentControl) resolveExpression("#{AddInstalmentControl}");
		}

		resolveDataBinding(ADDINSTALMENTCONTROL_PROPERTY_BINDINGS, addInstalmentControl, "addInstalmentControl", false, false);
		return addInstalmentControl;
	}

	public com.webmethods.caf.manualpayments.EditInstalmentControl getEditInstalmentControl() {
		if (editInstalmentControl == null) {
			editInstalmentControl = (com.webmethods.caf.manualpayments.EditInstalmentControl) resolveExpression("#{EditInstalmentControl}");
		}

		resolveDataBinding(EDITINSTALMENTCONTROL_PROPERTY_BINDINGS, editInstalmentControl, "editInstalmentControl", false, false);
		return editInstalmentControl;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.GetInfo_WSC getGetManualPaymentsInfo() {
		if (getManualPaymentsInfo == null) {
			getManualPaymentsInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsinfo_wsd.GetInfo_WSC) resolveExpression(
					"#{GetManualPaymentsInfo}");
		}

		resolveDataBinding(GETMANUALPAYMENTSINFO_PROPERTY_BINDINGS, getManualPaymentsInfo, "getManualPaymentsInfo", false, false);
		return getManualPaymentsInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsmenuinfo_wsd.MenuWSC getGetManualPaymentsMenuInfo() {
		if (getManualPaymentsMenuInfo == null) {
			getManualPaymentsMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getmanualpaymentsmenuinfo_wsd.MenuWSC) resolveExpression(
					"#{GetManualPaymentsMenuInfo}");
		}

		resolveDataBinding(GETMANUALPAYMENTSMENUINFO_PROPERTY_BINDINGS, getManualPaymentsMenuInfo, "getManualPaymentsMenuInfo", false, false);
		return getManualPaymentsMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.AwardInstalment_WSC getGetAwardInstalments() {
		if (getAwardInstalments == null) {
			getAwardInstalments = (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.getawardinstalments_wsd.AwardInstalment_WSC) resolveExpression(
					"#{GetAwardInstalments}");
		}

		resolveDataBinding(GETAWARDINSTALMENTS_PROPERTY_BINDINGS, getAwardInstalments, "getAwardInstalments", false, false);
		return getAwardInstalments;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addaward_wsd.AddAward_WSC getAddAward() {
		if (addAward == null) {
			addAward = (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addaward_wsd.AddAward_WSC) resolveExpression("#{AddAward}");
		}

		resolveDataBinding(ADDAWARD_PROPERTY_BINDINGS, addAward, "addAward", false, false);
		return addAward;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addawardinstalment_wsd.AddAwrdInstalment_WSC getAddAwardInstalment() {
		if (addAwardInstalment == null) {
			addAwardInstalment = (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addawardinstalment_wsd.AddAwrdInstalment_WSC) resolveExpression(
					"#{AddAwardInstalment}");
		}

		resolveDataBinding(ADDAWARDINSTALMENT_PROPERTY_BINDINGS, addAwardInstalment, "addAwardInstalment", false, false);
		return addAwardInstalment;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.SetAwardInstalmnt_WSC getSetAwardInstalment() {
		if (setAwardInstalment == null) {
			setAwardInstalment = (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.SetAwardInstalmnt_WSC) resolveExpression(
					"#{SetAwardInstalment}");
		}

		resolveDataBinding(SETAWARDINSTALMENT_PROPERTY_BINDINGS, setAwardInstalment, "setAwardInstalment", false, false);
		return setAwardInstalment;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.validateawardinstalment_wsd.ValidAI_WSC getValidateAwardInstalment() {
		if (validateAwardInstalment == null) {
			validateAwardInstalment = (com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.validateawardinstalment_wsd.ValidAI_WSC) resolveExpression(
					"#{ValidateAwardInstalment}");
		}

		resolveDataBinding(VALIDATEAWARDINSTALMENT_PROPERTY_BINDINGS, validateAwardInstalment, "validateAwardInstalment", false, false);
		return validateAwardInstalment;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTermDatesProvider() {
		if (termDatesProvider == null) {
			termDatesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{TermDatesProvider}");
		}

		resolveDataBinding(TERMDATESPROVIDER_PROPERTY_BINDINGS, termDatesProvider, "termDatesProvider", false, false);
		return termDatesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getPaymentDatesProvider() {
		if (paymentDatesProvider == null) {
			paymentDatesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{PaymentDatesProvider}");
		}

		resolveDataBinding(PAYMENTDATESPROVIDER_PROPERTY_BINDINGS, paymentDatesProvider, "paymentDatesProvider", false, false);
		return paymentDatesProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getStudentsAwardTypesProvider() {
		if (studentsAwardTypesProvider == null) {
			studentsAwardTypesProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{StudentsAwardTypesProvider}");
		}

		resolveDataBinding(STUDENTSAWARDTYPESPROVIDER_PROPERTY_BINDINGS, studentsAwardTypesProvider, "studentsAwardTypesProvider", false, false);
		return studentsAwardTypesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAdhocTypeDDProvider() {
		if (adhocTypeDDProvider == null) {
			adhocTypeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{AdhocTypeDDProvider}");
		}

		resolveDataBinding(ADHOCTYPEDDPROVIDER_PROPERTY_BINDINGS, adhocTypeDDProvider, "adhocTypeDDProvider", false, false);
		return adhocTypeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getAwardInstalmentsProvider() {
		if (awardInstalmentsProvider == null) {
			awardInstalmentsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{AwardInstalmentsProvider}");
		}

		resolveDataBinding(AWARDINSTALMENTSPROVIDER_PROPERTY_BINDINGS, awardInstalmentsProvider, "awardInstalmentsProvider", false, false);
		return awardInstalmentsProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider() {
		if (validationMessagesProvider == null) {
			validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationMessagesProvider}");
		}

		resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	/**
	 * Action method This method creates a client side error with data in the ClientSideError managed bean
	 * 
	 * @return null
	 */
	public String createClientSideMessage() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	/**
	 * Action method This method retrieves the award instalments for the selected award type
	 * 
	 * @return null
	 */
	public String selectAwardType() {
		this.setSelectedAwardId(this.getAwardId());
		if (this.getSelectedAwardId().equalsIgnoreCase("null")) {
			this.createNewAwardRecord(); // Creates new award record for a first time adHoc payment
			this.setSelectedAwardId(this.getAddAward().getResult().getAward_id_out());
		}
		this.setSelectedAwardType(this.getAwardType());
		this.getGetAwardInstalments().getParameters().getGetAwardInstalments().setAward_id_in(this.getSelectedAwardId());
		this.getGetAwardInstalments().refresh();
		this.setInstalmentSelected(true);

		return null;
	}

	/**
	 * Action method This method creates a default blank record for the user to amend to add a new award instalment
	 * 
	 * @return null
	 */
	public String requestCreateNewInstalment() {
		this.checkShowPenceAllowed();
		this.resetAddInstalmentParameters();
		this.getShowNetIncomeScript().setShowAddAIScript(true);
		this.getAddAwardInstalment().getParameters().getAddAwardInstalment().setAward_id(this.getSelectedAwardId());
		this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().setAwardType(getSelectedAwardType());

		return null;
	}

	/**
	 * Action method This method validates and updates the data on the system
	 * 
	 * @return null
	 */
	public String createNewInstalment() {
		this.getShowNetIncomeScript().release();
		this.getAddInstalmentControl().setActiveRequest(true);
		this.determineStatusForCHAPS();

		String instalmentAmount = this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().getInstalmentAmount();
		String contribution = this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().getContribution();
		String debt = this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().getDebt();
		this.calculateNetAmount(instalmentAmount, contribution, debt, "ADD");

		if (this.checkForAddAdHocAward(instalmentAmount, contribution, debt)) { // Check adHocAward
			this.updateValidateServiceFromAddAwardInstalment();
			this.getValidateAwardInstalment().getParameters().getValidateAwardInstalment().setAward_id_in(this.getSelectedAwardId());
			this.getValidateAwardInstalment().refresh();
			if (this.getValidateAwardInstalment().getResult().getError_boolean().equalsIgnoreCase("false")) {
				if (this.getValidateAwardInstalment().getResult().isIsValid()) {
					this.getAddAwardInstalment().refresh();
					if (this.getAddAwardInstalment().getResult().getError_boolean().equalsIgnoreCase("false")) {
						this.getGetManualPaymentsInfo().refresh();
						this.getGetAwardInstalments().refresh();
						this.createMessage("Manual Payments", "prompt", "A new instalment has been successfully created");
					}
					this.getAddInstalmentControl().setSuccessfulAddInstalment(true);
				} else {
					this.checkForAddAdHocAward("0.00", "0.00", "0.00");
					this.getAddInstalmentControl().setSuccessfulAddInstalment(false);
				}
			} else {
				this.checkForAddAdHocAward("0.00", "0.00", "0.00");
				this.getAddInstalmentControl().setSuccessfulAddInstalment(false);
			}
		}
		return null;
	}

	/**
	 * Action method This method selects
	 * 
	 * @return null
	 */
	public String selectAwardInstalment() {
		AwardInstalment amendedInstalment = this.getSetAwardInstalment().getParameters().getSetAwardInstalment().getAmendedAwardInstalment();
		amendedInstalment.setAwardInstalmentId(this.getSelectedAwardInstalment().getAwardInstalmentId());
		amendedInstalment.setAwardType(this.getSelectedAwardInstalment().getAwardType());
		amendedInstalment.setAdhocType(this.getSelectedAwardInstalment().getAdhocType());
		amendedInstalment.setCHAPS(this.getSelectedAwardInstalment().getChaps());
		amendedInstalment.setContribution(this.getSelectedAwardInstalment().getContribution());
		amendedInstalment.setDate(this.getSelectedAwardInstalment().getPaymentDueDate());
		amendedInstalment.setDebt(this.getSelectedAwardInstalment().getDebt());
		amendedInstalment.setInstalmentAmount(this.getSelectedAwardInstalment().getInstalmentAmount());
		amendedInstalment.setNetAmount(this.getSelectedAwardInstalment().getNetAmount());
		amendedInstalment.setPayeeReference(this.getSelectedAwardInstalment().getPayeeReference());
		amendedInstalment.setReturned(this.getSelectedAwardInstalment().getReturned());
		amendedInstalment.setSortableDateString("");
		amendedInstalment.setStatus(this.getSelectedAwardInstalment().getStatus());
		this.getShowNetIncomeScript().setShowEditAIScript(true);
		this.checkShowPenceAllowed();

		return null;
	}

	/**
	 * Action method This method updates the submitted data on the database, if it passes validation
	 * 
	 * @return null
	 */
	public String updateAwardInstalment() {
		this.getShowNetIncomeScript().release();
		this.getEditInstalmentControl().setActiveRequest(true);
		this.updateValidateServiceFromSetAwardInstalment(); // Validation service for update only
		this.getValidateAwardInstalment().refresh();

		String instalmentAmount = this.getSetAwardInstalment().getParameters().getSetAwardInstalment().getAmendedAwardInstalment().getInstalmentAmount();
		String contribution = this.getSetAwardInstalment().getParameters().getSetAwardInstalment().getAmendedAwardInstalment().getContribution();
		String debt = this.getSetAwardInstalment().getParameters().getSetAwardInstalment().getAmendedAwardInstalment().getDebt();
		this.calculateNetAmount(instalmentAmount, contribution, debt, "EDIT");

		if (this.getValidateAwardInstalment().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateAwardInstalment().getResult().isIsValid()) {
				this.getSetAwardInstalment().refresh();

				if (this.getSetAwardInstalment().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.getGetManualPaymentsInfo().refresh();
					this.getGetAwardInstalments().refresh();
					this.createMessage("Manual Payments", "prompt", "The instalment has been updated");
				}
				this.getEditInstalmentControl().setSuccessfulEditInstalment(true);
			} else {
				this.getEditInstalmentControl().setSuccessfulEditInstalment(false);
			}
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
		this.updateVariables();
		if (this.isNotAsyncCall()) {
			this.refreshServices();
			if (this.getInstalmentSelected()) {
				this.setInstalmentSelected(false);
			}
		}
		this.checkForEditableAwards();
		this.checkAdhocTypesAllowed();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetControlBeans();
		this.resetErrorMessages();
	}

	/**
	 * Creates a new award record for an adhoc payment
	 * 
	 */
	private void createNewAwardRecord() {
		this.getAddAward().getParameters().getAddAward().setStud_crse_year_id_in(this.getStud_crse_year_id());
		this.getAddAward().getParameters().getAddAward().setDebt("0.00");
		this.getAddAward().getParameters().getAddAward().setEmployee_in(this.getUserName());
		this.getAddAward().getParameters().getAddAward().setInstalmentAmount("0.00");
		this.getAddAward().getParameters().getAddAward().setContribution("0.00");
		this.getAddAward().refresh();
	}

	/**
	 * This method will determine if the award instalment status should be updated if the payment is a CHAPS payment
	 */
	private void determineStatusForCHAPS() {
		if (this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().isCHAPS()) {
			this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().setStatus("S");
		} else {
			this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().setStatus("U");
		}
	}

	/**
	 * This method calculates the correct Net Amount on the server and applies it to the correct service
	 * 
	 * @param instalmentAmount
	 * @param contribution
	 * @param debt
	 */
	private void calculateNetAmount(String instalmentAmount, String contribution, String debt, String service) {
		// defect 170 EJW - checks before parsing
		if ("".equalsIgnoreCase(instalmentAmount) || instalmentAmount == null) {
			instalmentAmount = "0.00";
		}
		if ("".equalsIgnoreCase(contribution) || contribution == null) {
			contribution = "0.00";
		}
		if ("".equalsIgnoreCase(debt) || debt == null) {
			debt = "0.00";
		}

		Double netAmount = ((Double.parseDouble(instalmentAmount) - (Double.parseDouble(contribution) + Double.parseDouble(debt))));
		if (service.equalsIgnoreCase("ADD")) {
			this.getAddAwardInstalment().getParameters().getAddAwardInstalment().getNewAwardInstalment().setNetAmount(netAmount.toString());
		} else if (service.equalsIgnoreCase("EDIT")) {
			this.getSetAwardInstalment().getParameters().getSetAwardInstalment().getAmendedAwardInstalment().setNetAmount(this.formatCurrency(netAmount.toString()));
		} else {
			this.createMessage("Manual Payments", "error", "There has been an error determining the correct Net Amount. Please try again");
		}
	}

	/**
	 * This method is used to determine if any editable awards are present
	 */
	private void checkForEditableAwards() {
		String awardId = this.getGetManualPaymentsInfo().getResult().getStudentsAwardTypes()[0].getAward_id();
		if (awardId == null || awardId.equalsIgnoreCase("")) {
			this.setEditableAwards(false);
		} else {
			this.setEditableAwards(true);
		}
	}

	/**
	 * This method will check the data within the selectedAward bean and determine if it is a new Adhoc Award
	 * 
	 * @param instalmentAmount
	 * @param contribution
	 * @param debt
	 * @return
	 */
	private boolean checkForAddAdHocAward(String instalmentAmount, String contribution, String debt) {
		boolean proceedWithAwardInstalmentInsert = false;
		if (this.getSelectedAwardId().equalsIgnoreCase("ADHOC")) {
			this.getAddAward().getParameters().getAddAward().setInstalmentAmount(instalmentAmount);
			this.getAddAward().getParameters().getAddAward().setContribution(contribution);
			this.getAddAward().getParameters().getAddAward().setDebt(debt);
			this.getAddAward().refresh();
			if (this.getAddAward().getResult().getError_boolean().equalsIgnoreCase("true")) {
				proceedWithAwardInstalmentInsert = false;
				this.getGetManualPaymentsInfo().refresh();
			} else {
				proceedWithAwardInstalmentInsert = true;
				this.getAddAwardInstalment().getParameters().getAddAwardInstalment().setAward_id(this.getAddAward().getResult().getAward_id_out());
				this.getGetAwardInstalments().getParameters().getGetAwardInstalments().setAward_id_in(this.getAddAward().getResult().getAward_id_out());
			}
		} else {
			proceedWithAwardInstalmentInsert = true;
		}
		return proceedWithAwardInstalmentInsert;
	}

	/**
	 * This method updates the values of the parameters of the ValidateAwardInstalment service from the parameters of
	 * the SetAwardInstalment service
	 */
	private void updateValidateServiceFromSetAwardInstalment() {
		com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.validateawardinstalment_wsd.AwardInstalment validateAwardInstalment = this.getValidateAwardInstalment()
				.getParameters().getValidateAwardInstalment().getValidateAwardInstalment();
		com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.setawardinstalment_wsd.AwardInstalment amendedAwardInstalment = this.getSetAwardInstalment()
				.getParameters().getSetAwardInstalment().getAmendedAwardInstalment();

		validateAwardInstalment.setAwardInstalmentId(amendedAwardInstalment.getAwardInstalmentId());
		validateAwardInstalment.setAwardType(amendedAwardInstalment.getAwardType());
		validateAwardInstalment.setCHAPS(amendedAwardInstalment.isCHAPS());
		validateAwardInstalment.setContribution(amendedAwardInstalment.getContribution());
		validateAwardInstalment.setDate(amendedAwardInstalment.getDate());
		validateAwardInstalment.setDebt(amendedAwardInstalment.getDebt());
		validateAwardInstalment.setInstalmentAmount(amendedAwardInstalment.getInstalmentAmount());
		validateAwardInstalment.setNetAmount(amendedAwardInstalment.getNetAmount());
		validateAwardInstalment.setPayeeReference(amendedAwardInstalment.getPayeeReference());
		validateAwardInstalment.setReturned(amendedAwardInstalment.getReturned());
		validateAwardInstalment.setSortableDateString(amendedAwardInstalment.getSortableDateString());
		validateAwardInstalment.setStatus(amendedAwardInstalment.getStatus());
		validateAwardInstalment.setAdhocType(amendedAwardInstalment.getAdhocType());
		validateAwardInstalment.setAdhocTypeDescription(amendedAwardInstalment.getAdhocTypeDescription());
	}

	/**
	 * This method updates the values of the parameters of the ValidateAwardInstalment service from the parameters of
	 * the AddAwardInstalment service
	 */
	private void updateValidateServiceFromAddAwardInstalment() {
		com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.validateawardinstalment_wsd.AwardInstalment validateAwardInstalment = this.getValidateAwardInstalment()
				.getParameters().getValidateAwardInstalment().getValidateAwardInstalment();
		com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addawardinstalment_wsd.AwardInstalment newAwardInstalment = this.getAddAwardInstalment().getParameters()
				.getAddAwardInstalment().getNewAwardInstalment();

		validateAwardInstalment.setAwardInstalmentId(newAwardInstalment.getAwardInstalmentId());
		validateAwardInstalment.setAwardType(newAwardInstalment.getAwardType());
		validateAwardInstalment.setCHAPS(newAwardInstalment.isCHAPS());
		validateAwardInstalment.setContribution(newAwardInstalment.getContribution());
		validateAwardInstalment.setDate(newAwardInstalment.getDate());
		validateAwardInstalment.setDebt(newAwardInstalment.getDebt());
		validateAwardInstalment.setInstalmentAmount(newAwardInstalment.getInstalmentAmount());
		validateAwardInstalment.setNetAmount(newAwardInstalment.getNetAmount());
		validateAwardInstalment.setPayeeReference(newAwardInstalment.getPayeeReference());
		validateAwardInstalment.setReturned(newAwardInstalment.getReturned());
		validateAwardInstalment.setSortableDateString(newAwardInstalment.getSortableDateString());
		validateAwardInstalment.setStatus(newAwardInstalment.getStatus());
		validateAwardInstalment.setAdhocType(newAwardInstalment.getAdhocType());
		validateAwardInstalment.setAdhocTypeDescription(newAwardInstalment.getAdhocTypeDescription());
	}

	/**
	 * This method checks the session to determine if Adhoc types are allowed
	 */
	private void checkAdhocTypesAllowed() {
		if (this.getGetManualPaymentsInfo().getResult().getSessionCode() != null && !this.getGetManualPaymentsInfo().getResult().getSessionCode().equalsIgnoreCase("")) {
			Integer sessionCode = Integer.parseInt(this.getGetManualPaymentsInfo().getResult().getSessionCode());
			if (sessionCode <= 2012) {
				this.setAdhocTypesAllowed(false);
			} else {
				this.setAdhocTypesAllowed(true);
			}
		} else {
			this.setAdhocTypesAllowed(false);
		}
	}

	/**
	 * Returns the control parameter passed with the current request
	 * 
	 * @return awardId
	 */
	private String getAwardId() {
		return PortalServlet.getCurrentRequest().getParameter("awardId");
	}

	/**
	 * Returns the control parameter passed with the current request
	 * 
	 * @return awardId
	 */
	private String getAwardType() {
		return PortalServlet.getCurrentRequest().getParameter("awardType");
	}

	/**
	 * This method copies the value of the portlets preferences to the data items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			this.setStud_crse_year_id(this.getManualPayments().getStud_crse_year_id());
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * This method refreshes the main services that provide information to the portlet
	 */
	private void refreshServices() {

		this.getGetManualPaymentsInfo().refresh();
		this.getGetManualPaymentsMenuInfo().refresh();
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and sets the portlet flag to false
	 */
	private void resetErrorMessages() {
		this.getCreateErrorTag().getResult().setSharedMessage("");
		this.getGetManualPaymentsInfo().getResult().setError_boolean("false");
		this.getGetManualPaymentsInfo().getResult().setError_text("");
		this.getGetAwardInstalments().getResult().setError_boolean("false");
		this.getGetAwardInstalments().getResult().setError_text("");
		this.getSetAwardInstalment().getResult().setError_boolean("false");
		this.getSetAwardInstalment().getResult().setError_text("");
		this.getAddAward().getResult().setError_boolean("false");
		this.getAddAward().getResult().setError_text("");
		this.getAddAwardInstalment().getResult().setError_boolean("false");
		this.getAddAwardInstalment().getResult().setError_text("");
	}

	/**
	 * This method resets the values of the transaction control beans
	 */
	private void resetControlBeans() {
		this.getAddInstalmentControl().release();
		this.getEditInstalmentControl().release();
	}

	/**
	 * This method resets the values of the parameters of the AddAwardInstalment service
	 */
	private void resetAddInstalmentParameters() {
		com.webmethods.caf.is.wsclient.steps_ui_student.manualpayments.wsd.addawardinstalment_wsd.AwardInstalment newAwardInstalment = this.getAddAwardInstalment().getParameters()
				.getAddAwardInstalment().getNewAwardInstalment();
		newAwardInstalment.setAwardInstalmentId("");
		newAwardInstalment.setAwardType("");
		newAwardInstalment.setCHAPS(false);
		newAwardInstalment.setDate("");
		if (showPence) {
			newAwardInstalment.setContribution("0.00");
			newAwardInstalment.setDebt("0.00");
			newAwardInstalment.setInstalmentAmount("0.00");
			newAwardInstalment.setNetAmount("0.00");
		} else {
			newAwardInstalment.setContribution("0");
			newAwardInstalment.setDebt("0");
			newAwardInstalment.setInstalmentAmount("0");
			newAwardInstalment.setNetAmount("0");
		}
		newAwardInstalment.setPayeeReference("");
		newAwardInstalment.setReturned("");
		newAwardInstalment.setSortableDateString("");
		newAwardInstalment.setStatus("");
		newAwardInstalment.setAdhocType("");
		newAwardInstalment.setAdhocTypeDescription("");
	}

	/**
	 * This methods checks the award type to determine if pence is allowed
	 */
	private void checkShowPenceAllowed() {
		setShowPence(true);
		if (this.getSelectedAwardType() != null && !"".equalsIgnoreCase(this.getSelectedAwardType())) {
			String awardType = this.getSelectedAwardType();
			for (String t : types) {
				if (awardType.equalsIgnoreCase(t)) {
					setShowPence(false);
					break;
				}
			}
		}
	}

	/**
	 * This method invokes the CreateErrorTag service with the passed parameters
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
	}

	/**
	 * This utility method returns a passed numeric String in currency format
	 * 
	 * @param unformattedNumber
	 * @return String
	 */
	private String formatCurrency(String unformattedNumber) {
		if (unformattedNumber == null || unformattedNumber.equals("")) {
			unformattedNumber = "0";
		}
		Double number = new Double(unformattedNumber);

		NumberFormat numberFormat = NumberFormat.getInstance();
		numberFormat.setMinimumIntegerDigits(1);
		numberFormat.setMinimumFractionDigits(2);
		numberFormat.setMaximumFractionDigits(2);
		numberFormat.setGroupingUsed(false);
		return numberFormat.format(number);
	}

	/**
	 * This utility method returns if the current request is an asynchronous request
	 * 
	 * @return isAsync
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

}