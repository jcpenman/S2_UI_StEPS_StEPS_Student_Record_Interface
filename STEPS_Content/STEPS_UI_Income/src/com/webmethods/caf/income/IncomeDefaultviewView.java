/**
 * 
 */
package com.webmethods.caf.income;

import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class IncomeDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.income.Income income = null;
	private com.webmethods.caf.income.ClientSideError clientSideError = null;
	private java.lang.String stud_session_id;
	private com.webmethods.caf.income.BenefactorIncome benefactorOneIncome = null;
	private com.webmethods.caf.income.BenefactorIncome benefactorTwoIncome = null;
	private com.webmethods.caf.income.SynchroniseBenefactorIncome synchroniseBenefactorIncome = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.income.BenefactorIncome newBenefactorIncome = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider benefactorIncomeStatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider benefactorIncomeTypeDDProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationErrorsProvider = null;
	private com.webmethods.caf.income.NewBenefactorIncomeRequest newBenefactorIncomeRequest = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.GetIncomeMenuInfo_WSC getIncomeMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.GetIncomeInfo_WSC getIncomeInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setincome_wsd.SetIncome_WSC setIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.SetBenefactorIncome_WSC setBenefactorIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.InsertBenefactorIncome_WSC insertBenefactorIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.ValidateBenefactorIncome_WSC validateBenefactorIncome = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.SetProvisionalFlag_WSC setProvisionalFlag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.hasbenefactor_wsd.HasBenefactors_WSC hasBenefactors = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC checkProvisionalIncome = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] BENEFACTORONEINCOME_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] BENEFACTORTWOINCOME_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] SYNCHRONISEBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] NEWBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] VALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationErrorsProvider.rowType}", "java.lang.String" },
			{ "#{ValidationErrorsProvider.rowVariable}", "validationError" },
			{ "#{ValidationErrorsProvider.array}", "#{IncomeDefaultviewView.validateBenefactorIncome.result.validationErrors}" }, };
	private static final String[][] NEWBENEFACTORINCOMEREQUEST_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] BENEFACTORINCOMESTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{benefactorIncomeStatusDDProvider.rowVariable}", "benincomestatusDD" }, { "#{benefactorIncomeStatusDDProvider.valueBinding}", "#{benincomestatusDD.value}" },
			{ "#{benefactorIncomeStatusDDProvider.labelBinding}", "#{benincomestatusDD.label}" },
			{ "#{benefactorIncomeStatusDDProvider.array}", "#{IncomeDefaultviewView.getIncomeMenuInfo.result.benincomestatusDD}" }, };
	private static final String[][] BENEFACTORINCOMETYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{benefactorIncomeTypeDDProvider.rowVariable}", "benincometypeDD" },
			{ "#{benefactorIncomeTypeDDProvider.valueBinding}", "#{benincometypeDD.value}" }, { "#{benefactorIncomeTypeDDProvider.labelBinding}", "#{benincometypeDD.label}" },
			{ "#{benefactorIncomeTypeDDProvider.array}", "#{IncomeDefaultviewView.getIncomeMenuInfo.result.benincometypeDD}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETINCOMEMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getIncomeMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getIncomeMenuInfo.autoRefresh}", "false" },
			{ "#{getIncomeMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getIncomeMenuInfo_WSD" },
			{ "#{getIncomeMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getIncomeMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETINCOMEINFO_PROPERTY_BINDINGS = new String[][] { { "#{getIncomeInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getIncomeInfo.parameters.getIncomeInfo.stud_session_id_in}", "#{IncomeDefaultviewView.stud_session_id}" }, { "#{getIncomeInfo.autoRefresh}", "false" },
			{ "#{getIncomeInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getIncomeInfo_WSD" },
			{ "#{getIncomeInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getIncomeInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" }, };
	private static final String[][] HASBENEFACTORS_PROPERTY_BINDINGS = new String[][] { { "#{hasBenefactors.authCredentials.requiresAuth}", "true" },
			{ "#{hasBenefactors.autoRefresh}", "false" }, { "#{hasBenefactors.parameters.hasBenefactors.stud_session_id_in}", "#{IncomeDefaultviewView.stud_session_id}" },
			{ "#{hasBenefactors.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:hasBenefactor_WSD" },
			{ "#{hasBenefactors.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{hasBenefactors.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] SETINCOME_PROPERTY_BINDINGS = new String[][] { { "#{setIncome.authCredentials.requiresAuth}", "true" }, { "#{setIncome.autoRefresh}", "false" },
			{ "#{setIncome.parameters.setIncome.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setIncome.parameters.setIncome.stud_session_id_in}", "#{IncomeDefaultviewView.stud_session_id}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.stud_hei_bursary_consent}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.stud_hei_bursary_consent}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.parent_contrib_exempt}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.parent_contrib_exempt}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.pay_ysb}", "#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.pay_ysb}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.jobseekers_allowance}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.jobseekers_allowance}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.invalidity_benefit}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.invalidity_benefit}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.income_support}", "#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.income_support}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.incapacity_benefit}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.incapacity_benefit}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.emp_supp_allowance}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.emp_supp_allowance}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.net_income}", "#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.net_income}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.pension_income}", "#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.pension_income}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.trust_income}", "#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.trust_income}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.working_tax_credit}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.working_tax_credit}" },
			{ "#{setIncome.parameters.setIncome.amendedStudentIncome.pay_isb}", "#{IncomeDefaultviewView.getIncomeInfo.result.income.studentIncome.pay_isb}" },
			{ "#{setIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:setIncome_WSD" },
			{ "#{setIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] SETBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] { { "#{setBenefactorIncome.authCredentials.requiresAuth}", "true" },
			{ "#{setBenefactorIncome.autoRefresh}", "false" },
			{ "#{setBenefactorIncome.parameters.setBenefactorIncome.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setBenefactorIncome.parameters.setBenefactorIncome.session_code_in}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentBenefactorDetails.session_code}" },
			{ "#{setBenefactorIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:setBenefactorIncome_WSD" },
			{ "#{setBenefactorIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setBenefactorIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] INSERTBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] { { "#{insertBenefactorIncome.authCredentials.requiresAuth}", "true" },
			{ "#{insertBenefactorIncome.autoRefresh}", "false" },
			{ "#{insertBenefactorIncome.parameters.insertBenefactorIncome.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertBenefactorIncome.parameters.insertBenefactorIncome.ben_id_in}", "#{IncomeDefaultviewView.newBenefactorIncomeRequest.newBenefactorIncome_Id}" },
			{ "#{insertBenefactorIncome.parameters.insertBenefactorIncome.session_code_in}",
					"#{IncomeDefaultviewView.getIncomeInfo.result.income.studentBenefactorDetails.session_code}" },
			{ "#{insertBenefactorIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:insertBenefactorIncome_WSD" },
			{ "#{insertBenefactorIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertBenefactorIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] VALIDATEBENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] { { "#{validateBenefactorIncome.authCredentials.requiresAuth}", "true" },
			{ "#{validateBenefactorIncome.autoRefresh}", "false" },
			{ "#{validateBenefactorIncome.parameters.validateBenefactorIncome.stud_session_id_in}", "#{IncomeDefaultviewView.stud_session_id}" },
			{ "#{validateBenefactorIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:validateBenefactorIncome_WSD" },
			{ "#{validateBenefactorIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateBenefactorIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] CHECKPROVISIONALINCOME_PROPERTY_BINDINGS = new String[][] { { "#{checkProvisionalIncome.authCredentials.requiresAuth}", "true" },
			{ "#{checkProvisionalIncome.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:checkProvisionalIncome_WSD" },
			{ "#{checkProvisionalIncome.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{checkProvisionalIncome.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] SETPROVISIONALFLAG_PROPERTY_BINDINGS = new String[][] { { "#{setProvisionalFlag.authCredentials.requiresAuth}", "true" },
			{ "#{setProvisionalFlag.autoRefresh}", "false" },
			{ "#{setProvisionalFlag.parameters.setProvisionalFlag.stud_session_id_in}", "#{IncomeDefaultviewView.stud_session_id}" },
			{ "#{setProvisionalFlag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setProvisionalFlag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:setProvisionalFlag_WSD" },
			{ "#{setProvisionalFlag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.getGetIncomeMenuInfo().refresh();
			this.getSynchroniseBenefactorIncome().release();
			this.getBenefactorOneIncome().release();
			this.getBenefactorTwoIncome().release();
			this.getNewBenefactorIncome().release();
			this.resetValidationService();

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.income.Income getIncome() {
		if (income == null) {
			income = (com.webmethods.caf.income.Income) resolveExpression("#{Income}");
		}
		return income;
	}

	public java.lang.String getStud_session_id() {

		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id) {
		this.stud_session_id = stud_session_id;
	}

	public com.webmethods.caf.income.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.income.ClientSideError) resolveExpression("#{clientSideError}");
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

	public com.webmethods.caf.income.SynchroniseBenefactorIncome getSynchroniseBenefactorIncome() {
		if (synchroniseBenefactorIncome == null) {
			synchroniseBenefactorIncome = (com.webmethods.caf.income.SynchroniseBenefactorIncome) resolveExpression("#{synchroniseBenefactorIncome}");
		}

		resolveDataBinding(SYNCHRONISEBENEFACTORINCOME_PROPERTY_BINDINGS, synchroniseBenefactorIncome, "synchroniseBenefactorIncome", false, false);
		return synchroniseBenefactorIncome;
	}

	public com.webmethods.caf.income.BenefactorIncome getBenefactorOneIncome() {
		if (benefactorOneIncome == null) {
			benefactorOneIncome = (com.webmethods.caf.income.BenefactorIncome) resolveExpression("#{BenefactorOneIncome}");
		}

		resolveDataBinding(BENEFACTORONEINCOME_PROPERTY_BINDINGS, benefactorOneIncome, "benefactorOneIncome", false, false);
		return benefactorOneIncome;
	}

	public com.webmethods.caf.income.BenefactorIncome getBenefactorTwoIncome() {
		if (benefactorTwoIncome == null) {
			benefactorTwoIncome = (com.webmethods.caf.income.BenefactorIncome) resolveExpression("#{BenefactorTwoIncome}");
		}

		resolveDataBinding(BENEFACTORTWOINCOME_PROPERTY_BINDINGS, benefactorTwoIncome, "benefactorTwoIncome", false, false);
		return benefactorTwoIncome;
	}

	public com.webmethods.caf.income.BenefactorIncome getNewBenefactorIncome() {
		if (newBenefactorIncome == null) {
			newBenefactorIncome = (com.webmethods.caf.income.BenefactorIncome) resolveExpression("#{NewBenefactorIncome}");
		}

		resolveDataBinding(NEWBENEFACTORINCOME_PROPERTY_BINDINGS, newBenefactorIncome, "newBenefactorIncome", false, false);
		return newBenefactorIncome;
	}

	public com.webmethods.caf.income.NewBenefactorIncomeRequest getNewBenefactorIncomeRequest() {
		if (newBenefactorIncomeRequest == null) {
			newBenefactorIncomeRequest = (com.webmethods.caf.income.NewBenefactorIncomeRequest) resolveExpression("#{NewBenefactorIncomeRequest}");
		}

		resolveDataBinding(NEWBENEFACTORINCOMEREQUEST_PROPERTY_BINDINGS, newBenefactorIncomeRequest, "newBenefactorIncomeRequest", false, false);
		return newBenefactorIncomeRequest;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.GetIncomeMenuInfo_WSC getGetIncomeMenuInfo() {
		if (getIncomeMenuInfo == null) {
			getIncomeMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomemenuinfo_wsd.GetIncomeMenuInfo_WSC) resolveExpression("#{GetIncomeMenuInfo}");
		}

		resolveDataBinding(GETINCOMEMENUINFO_PROPERTY_BINDINGS, getIncomeMenuInfo, "getIncomeMenuInfo", false, false);
		return getIncomeMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.GetIncomeInfo_WSC getGetIncomeInfo() {
		if (getIncomeInfo == null) {
			getIncomeInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.GetIncomeInfo_WSC) resolveExpression("#{GetIncomeInfo}");
		}

		resolveDataBinding(GETINCOMEINFO_PROPERTY_BINDINGS, getIncomeInfo, "getIncomeInfo", false, false);
		return getIncomeInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.hasbenefactor_wsd.HasBenefactors_WSC getHasBenefactors() {
		if (hasBenefactors == null) {
			hasBenefactors = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.hasbenefactor_wsd.HasBenefactors_WSC) resolveExpression("#{HasBenefactors}");
		}

		resolveDataBinding(HASBENEFACTORS_PROPERTY_BINDINGS, hasBenefactors, "hasBenefactors", false, false);
		return hasBenefactors;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setincome_wsd.SetIncome_WSC getSetIncome() {
		if (setIncome == null) {
			setIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setincome_wsd.SetIncome_WSC) resolveExpression("#{SetIncome}");
		}

		resolveDataBinding(SETINCOME_PROPERTY_BINDINGS, setIncome, "setIncome", false, false);
		return setIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.SetBenefactorIncome_WSC getSetBenefactorIncome() {
		if (setBenefactorIncome == null) {
			setBenefactorIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.SetBenefactorIncome_WSC) resolveExpression(
					"#{SetBenefactorIncome}");
		}

		resolveDataBinding(SETBENEFACTORINCOME_PROPERTY_BINDINGS, setBenefactorIncome, "setBenefactorIncome", false, false);
		return setBenefactorIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.InsertBenefactorIncome_WSC getInsertBenefactorIncome() {
		if (insertBenefactorIncome == null) {
			insertBenefactorIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.InsertBenefactorIncome_WSC) resolveExpression(
					"#{InsertBenefactorIncome}");
		}

		resolveDataBinding(INSERTBENEFACTORINCOME_PROPERTY_BINDINGS, insertBenefactorIncome, "insertBenefactorIncome", false, false);
		return insertBenefactorIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.ValidateBenefactorIncome_WSC getValidateBenefactorIncome() {
		if (validateBenefactorIncome == null) {
			validateBenefactorIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.ValidateBenefactorIncome_WSC) resolveExpression(
					"#{ValidateBenefactorIncome}");
		}

		resolveDataBinding(VALIDATEBENEFACTORINCOME_PROPERTY_BINDINGS, validateBenefactorIncome, "validateBenefactorIncome", false, false);
		return validateBenefactorIncome;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.SetProvisionalFlag_WSC getSetProvisionalFlag() {
		if (setProvisionalFlag == null) {
			setProvisionalFlag = (com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setprovisionalflag_wsd.SetProvisionalFlag_WSC) resolveExpression(
					"#{SetProvisionalFlag}");
		}

		resolveDataBinding(SETPROVISIONALFLAG_PROPERTY_BINDINGS, setProvisionalFlag, "setProvisionalFlag", false, false);
		return setProvisionalFlag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC getCheckProvisionalIncome() {
		if (checkProvisionalIncome == null) {
			checkProvisionalIncome = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.checkprovisionalincome_wsd.CheckProvisionalIncome_WSC) resolveExpression(
					"#{CheckProvisionalIncome}");
		}

		resolveDataBinding(CHECKPROVISIONALINCOME_PROPERTY_BINDINGS, checkProvisionalIncome, "checkProvisionalIncome", false, false);
		return checkProvisionalIncome;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getBenefactorIncomeStatusDDProvider() {
		if (benefactorIncomeStatusDDProvider == null) {
			benefactorIncomeStatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression(
					"#{BenefactorIncomeStatusDDProvider}");
		}

		resolveDataBinding(BENEFACTORINCOMESTATUSDDPROVIDER_PROPERTY_BINDINGS, benefactorIncomeStatusDDProvider, "benefactorIncomeStatusDDProvider", false, false);
		return benefactorIncomeStatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getBenefactorIncomeTypeDDProvider() {
		if (benefactorIncomeTypeDDProvider == null) {
			benefactorIncomeTypeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{BenefactorIncomeTypeDDProvider}");
		}

		resolveDataBinding(BENEFACTORINCOMETYPEDDPROVIDER_PROPERTY_BINDINGS, benefactorIncomeTypeDDProvider, "benefactorIncomeTypeDDProvider", false, false);
		return benefactorIncomeTypeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationErrorsProvider() {
		if (validationErrorsProvider == null) {
			validationErrorsProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationErrorsProvider}");
		}

		resolveDataBinding(VALIDATIONERRORSPROVIDER_PROPERTY_BINDINGS, validationErrorsProvider, "validationErrorsProvider", false, false);
		return validationErrorsProvider;
	}

	public String createClientSideMessage() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	public String updateStudentIncome() {
		this.getSetIncome().refresh();
		this.getGetIncomeInfo().refresh();

		return null;
	}

	public String updateBenefactorIncome() {
		this.resetValidationService();
		String benefactorNumber = this.getBenefactorNumber();

		String ben_id = this.getBenId(benefactorNumber);
		BenefactorIncome benefactorIncome = this.getRelevantBenefactorIncome(benefactorNumber);

		this.getSetBenefactorIncome().getParameters().getSetBenefactorIncome().setBen_id_in(ben_id);
		this.updateBlankIncomeValues(benefactorIncome);

		this.checkAndUpdateBenefactorIncome(benefactorNumber, benefactorIncome);
		this.getGetIncomeInfo().refresh();
		this.checkProvisional();

		return null;
	}

	public String requestAddNewBenefactorIncome() {
		// Reset & release previous values
		this.resetValidationService();
		this.getNewBenefactorIncome().release();
		this.getNewBenefactorIncomeRequest().release();

		// Get & set benefactor number ( Either 1 or 2)
		String benNumber = this.getBenefactorNumber();
		this.getNewBenefactorIncomeRequest().setBenefactorNumber(benNumber);

		// Set up newBenefactorIncomeRequest bean
		if (benNumber.equals("1")) {
			this.getNewBenefactorIncomeRequest().setNewBenefactorIncome_Id(this.getGetIncomeInfo().getResult().getIncome().getStudentBenefactorDetails().getBen1_id());
		} else if (benNumber.equals("2")) {
			this.getNewBenefactorIncomeRequest().setNewBenefactorIncome_Id(this.getGetIncomeInfo().getResult().getIncome().getStudentBenefactorDetails().getBen2_id());
		} else {
			this.getNewBenefactorIncomeRequest().setNewBenefactorIncome_Id(null);
			this.createMessage("Income", "warning", "An invalid benefactor number has been passed to requestAddNewBenefactorIncome");
		}
		this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStud_session_id()); // Defect
																																	// 166
		this.getCheckProvisionalIncome().refresh();

		return null;
	}

	public String addBenefactorIncome() {

		final String BENEFACTORSTATUS = "NEW";
		BenefactorIncome benefactorIncome = this.getRelevantBenefactorIncome(BENEFACTORSTATUS);

		this.getValidateBenefactorIncome().getParameters().getValidateBenefactorIncome().setBen_id_in(this.getNewBenefactorIncomeRequest().getNewBenefactorIncome_Id());
		this.updateBlankIncomeValues(benefactorIncome);

		boolean isValidBenefactorIncome = this.validateUpdatingBenefactorIncome(BENEFACTORSTATUS);
		if (isValidBenefactorIncome) {
			if (benefactorIncome.getDocumentsReceived() && benefactorIncome.getIncomeStatus() != "F") {
				benefactorIncome.setIncomeStatus("F");
			}
			this.updateInsertBenefactorIncomeParameters(benefactorIncome);
			this.getInsertBenefactorIncome().refresh();
			if (!this.getInsertBenefactorIncome().getResult().getError_boolean().equalsIgnoreCase("true")) {
				this.updateSynchroniseVariables(this.getNewBenefactorIncomeRequest().getBenefactorNumber());
				this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStud_session_id());// Defect
																																			// 166
				this.getCheckProvisionalIncome().refresh();
				this.getNewBenefactorIncomeRequest().setToggleModal(true);
				this.getGetIncomeInfo().refresh();
				if (benefactorIncome.getIncomeStatus().equalsIgnoreCase("P")) {
					this.checkProvisional();
				}
			}
		} else {
			this.getNewBenefactorIncomeRequest().setToggleModal(false);
		}

		return null;
	}

	@Override
	protected void beforeRenderResponse() {

		super.beforeRenderResponse();
		this.updateVariables();
		if (this.isNotAsyncCall()) {
			this.getGetIncomeInfo().refresh();
		}
		if (this.getSynchroniseBenefactorIncome().getBenefactorOne())
			this.synchroniseBenefactorOneIncome();
		if (this.getSynchroniseBenefactorIncome().getBenefactorTwo())
			this.synchroniseBenefactorTwoIncome();
	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetClientSideMessaging();
		this.getSynchroniseBenefactorIncome().setBenefactorOne(true);
		this.getSynchroniseBenefactorIncome().setBenefactorTwo(true);
		this.resetServiceErrors();
	}

	private void checkProvisional() {

		// Identify if student has benefactors
		this.getHasBenefactors().getParameters().getHasBenefactors().setStud_session_id_in(this.getStud_session_id());
		this.getHasBenefactors().refresh();

		boolean benOne = this.getHasBenefactors().getResult().isBenefactorOne();
		boolean benTwo = this.getHasBenefactors().getResult().isBenefactorTwo();

		boolean isProvisionalIncome = false;

		if (benOne && benTwo) { // If student has two benefactors then set provisional income flag for both benefactors
			isProvisionalIncome = !(this.getBenefactorOneIncome().getIncomeStatus().equalsIgnoreCase("F") && this.getBenefactorTwoIncome().getIncomeStatus().equalsIgnoreCase("F"));
		} else {
			if (benOne) { // If student has a single benefactor then set provisional income flag the benefactor
				isProvisionalIncome = !(this.getBenefactorOneIncome().getIncomeStatus().equalsIgnoreCase("F"));
			}
		}

		if (isProvisionalIncome) {
			this.getSetProvisionalFlag().getParameters().getSetProvisionalFlag().setPROVISIONAL_CASE("Y");
		} else {
			this.getSetProvisionalFlag().getParameters().getSetProvisionalFlag().setPROVISIONAL_CASE("N");
		}
		this.getSetProvisionalFlag().refresh();
	}

	private void updateBlankIncomeValues(BenefactorIncome benefactorIncome) {

		final String ZEROVALUE = "0.00";

		if (benefactorIncome.getPayeIncome().equalsIgnoreCase("")) {
			benefactorIncome.setPayeIncome(ZEROVALUE);
		}
		if (benefactorIncome.getSelfEmployment().equalsIgnoreCase("")) {
			benefactorIncome.setSelfEmployment(ZEROVALUE);
		}
		if (benefactorIncome.getPropertyIncome().equalsIgnoreCase("")) {
			benefactorIncome.setPropertyIncome(ZEROVALUE);
		}
		if (benefactorIncome.getPension().equalsIgnoreCase("")) {
			benefactorIncome.setPension(ZEROVALUE);
		}
		if (benefactorIncome.getBenefit().equalsIgnoreCase("")) {
			benefactorIncome.setBenefit(ZEROVALUE);
		}
		if (benefactorIncome.getNationalSavings().equalsIgnoreCase("")) {
			benefactorIncome.setNationalSavings(ZEROVALUE);
		}
		if (benefactorIncome.getBankInterest().equalsIgnoreCase("")) {
			benefactorIncome.setBankInterest(ZEROVALUE);
		}
		if (benefactorIncome.getDividends().equalsIgnoreCase("")) {
			benefactorIncome.setDividends(ZEROVALUE);
		}
		if (benefactorIncome.getOtherIncome().equalsIgnoreCase("")) {
			benefactorIncome.setOtherIncome(ZEROVALUE);
		}
		if (benefactorIncome.getOtherDeductions().equalsIgnoreCase("")) {
			benefactorIncome.setOtherDeductions(ZEROVALUE);
		}
		if (benefactorIncome.getWorkingTaxCredit().equalsIgnoreCase("")) {
			benefactorIncome.setWorkingTaxCredit(ZEROVALUE);
		}
	}

	/**
	 * 
	 */
	private void updateSynchroniseVariables(String benefactorNumber) {
		if (this.getSetBenefactorIncome().getResult().getError_boolean().equalsIgnoreCase("true")) {
			if (benefactorNumber.equals("1")) {
				this.getSynchroniseBenefactorIncome().setBenefactorOne(false);
			} else if (benefactorNumber.equals("2")) {
				this.getSynchroniseBenefactorIncome().setBenefactorTwo(false);
			} else {
				this.createMessage("Income", "error", "An invalid Benefactor Number has been passed to updateSynchroniseVariables");
			}
		} else {
			this.getSynchroniseBenefactorIncome().setBenefactorOne(true);
			this.getSynchroniseBenefactorIncome().setBenefactorTwo(true);
		}
	}

	/**
	 * 
	 */
	private void synchroniseBenefactorOneIncome() {
		if (!"".equalsIgnoreCase(this.getGetIncomeInfo().getResult().getIncome().getStudentBenefactorDetails().getBen1_id())) {
			com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.BenefactorIncome biResults = this.getGetIncomeInfo().getResult().getIncome()
					.getBenefactorOneIncome();
			BenefactorIncome bi = this.getBenefactorOneIncome();
			updateBenefactorBeanFromIncomeInfoResults(biResults, bi);
		}
	}

	/**
	 * 
	 */
	private void synchroniseBenefactorTwoIncome() {
		if (!"".equalsIgnoreCase(this.getGetIncomeInfo().getResult().getIncome().getStudentBenefactorDetails().getBen2_id())) {
			com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.BenefactorIncome biResults = this.getGetIncomeInfo().getResult().getIncome()
					.getBenefactorTwoIncome();
			BenefactorIncome bi = this.getBenefactorTwoIncome();
			updateBenefactorBeanFromIncomeInfoResults(biResults, bi);
		}
	}

	/**
	 * Validates and updates benefactor income Accepts a benefactorIncome object and a benefactor number (1 or 2) as
	 * parameters
	 * 
	 * @param benefactorNumber
	 * @param benefactorIncome
	 */
	private void checkAndUpdateBenefactorIncome(String benefactorNumber, BenefactorIncome benefactorIncome) {
		this.getValidateBenefactorIncome().getParameters().getValidateBenefactorIncome().setBen_id_in(this.getBenId(benefactorNumber));
		boolean isValidBenefactorIncome = this.validateUpdatingBenefactorIncome(benefactorNumber);
		if (isValidBenefactorIncome) {
			// Checks if documents received has been checked and sets income status to Final.
			if (benefactorIncome.getDocumentsReceived()) {
				benefactorIncome.setIncomeStatus("F");
			}
			this.updateSetBenefactorIncomeParameters(benefactorIncome);
			this.getSetBenefactorIncome().refresh();
			this.updateSynchroniseVariables(benefactorNumber);
		} else {
			if (benefactorNumber.equals("1")) {
				this.getSynchroniseBenefactorIncome().setBenefactorOne(false);
			} else if (this.getBenefactorNumber().equals("2")) {
				this.getSynchroniseBenefactorIncome().setBenefactorTwo(false);
			} else {
				this.createMessage("Income", "warning", "An invalid benefactor number has been passed to checkAndUpdateBenefactorIncome");
				this.updateSynchroniseVariables(benefactorNumber);
			}
		}
		this.getCheckProvisionalIncome().getParameters().getCheckProvisionalIncome().setStud_session_id(this.getStud_session_id());// Defect
																																	// 116
		this.getCheckProvisionalIncome().refresh();
	}

	/**
	 * Validates benefactor income for updating. Has one parameter the benefactor number
	 * 
	 * @param benefactorNumber
	 * @return Boolean true or false
	 */
	private boolean validateUpdatingBenefactorIncome(String benefactorNumber) {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.validatebenefactorincome_wsd.BenefactorIncome validateBenefactorIncome = this.getValidateBenefactorIncome()
				.getParameters().getValidateBenefactorIncome().getBenefactorIncome();
		validateBenefactorIncome.setBank_interest(this.getRelevantBenefactorIncome(benefactorNumber).getBankInterest());
		validateBenefactorIncome.setBen_hei_bursary_consent(this.getRelevantBenefactorIncome(benefactorNumber).getBenHEIBursaryConsent());
		validateBenefactorIncome.setBenefactor_name("");
		validateBenefactorIncome.setBenefit(this.getRelevantBenefactorIncome(benefactorNumber).getBenefit());
		validateBenefactorIncome.setBenefit_cb(this.getRelevantBenefactorIncome(benefactorNumber).getBenefitRequired());
		validateBenefactorIncome.setDividend(this.getRelevantBenefactorIncome(benefactorNumber).getDividends());
		validateBenefactorIncome.setEmp_supp_allowance(this.getRelevantBenefactorIncome(benefactorNumber).getEmploymentSupportAllowance());
		validateBenefactorIncome.setIncapacity_benefit(this.getRelevantBenefactorIncome(benefactorNumber).getIncapacityBenefit());
		validateBenefactorIncome.setIncome_status(this.getRelevantBenefactorIncome(benefactorNumber).getIncomeStatus());
		validateBenefactorIncome.setIncome_support(this.getRelevantBenefactorIncome(benefactorNumber).getIncomeSupport());
		validateBenefactorIncome.setIncome_type(this.getRelevantBenefactorIncome(benefactorNumber).getIncomeType());
		validateBenefactorIncome.setInvalidity_benefit(this.getRelevantBenefactorIncome(benefactorNumber).getInvalidityBenefit());
		validateBenefactorIncome.setJobseekers_allowance(this.getRelevantBenefactorIncome(benefactorNumber).getJobseekersAllowance());
		validateBenefactorIncome.setNat_savings_income(this.getRelevantBenefactorIncome(benefactorNumber).getNationalSavings());
		validateBenefactorIncome.setOther_deduct(this.getRelevantBenefactorIncome(benefactorNumber).getOtherDeductions());
		validateBenefactorIncome.setOther_income(this.getRelevantBenefactorIncome(benefactorNumber).getOtherIncome());
		validateBenefactorIncome.setP60_req(this.getRelevantBenefactorIncome(benefactorNumber).getP60());
		validateBenefactorIncome.setPaye_income(this.getRelevantBenefactorIncome(benefactorNumber).getPayeIncome());
		validateBenefactorIncome.setPension(this.getRelevantBenefactorIncome(benefactorNumber).getPension());
		validateBenefactorIncome.setPension_cb(this.getRelevantBenefactorIncome(benefactorNumber).getPensionDocumentsRequired());
		validateBenefactorIncome.setProperty(this.getRelevantBenefactorIncome(benefactorNumber).getPropertyIncome());
		validateBenefactorIncome.setQa_received(this.getRelevantBenefactorIncome(benefactorNumber).getDocumentsReceived());
		validateBenefactorIncome.setReq_sent_date(this.getRelevantBenefactorIncome(benefactorNumber).getDocumentRequestSentDate());
		validateBenefactorIncome.setRetired(this.getRelevantBenefactorIncome(benefactorNumber).getRetired());
		validateBenefactorIncome.setSched_a_req(this.getRelevantBenefactorIncome(benefactorNumber).getPropertyIncomeDocumentsRequested());
		validateBenefactorIncome.setSched_d_req(this.getRelevantBenefactorIncome(benefactorNumber).getSelfAssessment());
		validateBenefactorIncome.setSelf_employment(this.getRelevantBenefactorIncome(benefactorNumber).getSelfEmployment());
		validateBenefactorIncome.setSuppress_reminder(this.getRelevantBenefactorIncome(benefactorNumber).getSuppressReminder());
		validateBenefactorIncome.setUnemployed(this.getRelevantBenefactorIncome(benefactorNumber).getUnemployed());
		validateBenefactorIncome.setWorking_tax_credit(this.getRelevantBenefactorIncome(benefactorNumber).getWorkingTaxCredit());
		this.getValidateBenefactorIncome().refresh();

		return this.getValidateBenefactorIncome().getResult().isIsValidIncome();
	}

	private void resetValidationService() {
		this.getValidateBenefactorIncome().getResult().setIsValidIncome(true);
		this.getValidateBenefactorIncome().getResult().setValidationErrors(new String[] {});
	}

	private void resetClientSideMessaging() {
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	private void resetServiceErrors() {
		this.getGetIncomeInfo().getResult().setError_boolean("false");
		this.getGetIncomeInfo().getResult().setError_text("");
		this.getSetIncome().getResult().setError_boolean("false");
		this.getSetIncome().getResult().setError_text("");
		this.getSetBenefactorIncome().getResult().setError_boolean("false");
		this.getSetBenefactorIncome().getResult().setError_text("");
		this.getInsertBenefactorIncome().getResult().setError_boolean("false");
		this.getInsertBenefactorIncome().getResult().setError_text("");
	}

	private void updateBenefactorBeanFromIncomeInfoResults(com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.getincomeinfo_wsd.BenefactorIncome biResults,
			BenefactorIncome bi) {
		bi.setBankInterest(biResults.getBank_interest());
		bi.setBenefit(biResults.getBenefit());
		bi.setBenefitRequired(biResults.isBenefit_cb());
		bi.setBenHEIBursaryConsent(biResults.isBen_hei_bursary_consent());
		bi.setDividends(biResults.getDividend());
		bi.setDocumentRequestSentDate(biResults.getReq_sent_date());
		bi.setDocumentsReceived(biResults.isQa_received());
		bi.setEmploymentSupportAllowance(biResults.isEmp_supp_allowance());
		bi.setIncapacityBenefit(biResults.isIncapacity_benefit());
		bi.setIncomeStatus(biResults.getIncome_status());
		bi.setIncomeSupport(biResults.isIncome_support());
		bi.setIncomeType(biResults.getIncome_type());
		bi.setInvalidityBenefit(biResults.isInvalidity_benefit());
		bi.setJobseekersAllowance(biResults.isJobseekers_allowance());
		bi.setNationalSavings(biResults.getNat_savings_income());
		bi.setOtherDeductions(biResults.getOther_deduct());
		bi.setOtherIncome(biResults.getOther_income());
		bi.setP60(biResults.isP60_req());
		bi.setPayeIncome(biResults.getPaye_income());
		bi.setPension(biResults.getPension());
		bi.setPensionDocumentsRequired(biResults.isPension_cb());
		bi.setPropertyIncome(biResults.getProperty());
		bi.setPropertyIncomeDocumentsRequested(biResults.isSched_a_req());
		bi.setRequestDeductionsEvidence(biResults.isOther_deducts_cb());
		bi.setRetired(biResults.isRetired());
		bi.setSelfAssessment(biResults.isSched_d_req());
		bi.setSelfEmployment(biResults.getSelf_employment());
		bi.setSuppressReminder(biResults.isSuppress_reminder());
		bi.setUnemployed(biResults.isUnemployed());
		bi.setWorkingTaxCredit(biResults.getWorking_tax_credit());
	}

	private void updateSetBenefactorIncomeParameters(BenefactorIncome bi) {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.setbenefactorincome_wsd.BenefactorIncome amendedIncome = this.getSetBenefactorIncome().getParameters()
				.getSetBenefactorIncome().getAmendedBenefactorIncome();
		amendedIncome.setBank_interest(bi.getBankInterest());
		amendedIncome.setBen_hei_bursary_consent(bi.getBenHEIBursaryConsent());
		amendedIncome.setBenefactor_name("");
		amendedIncome.setBenefit(bi.getBenefit());
		amendedIncome.setBenefit_cb(bi.getBenefitRequired());
		amendedIncome.setDividend(bi.getDividends());
		amendedIncome.setReq_sent_date("");
		amendedIncome.setEmp_supp_allowance(bi.getEmploymentSupportAllowance());
		amendedIncome.setIncapacity_benefit(bi.getIncapacityBenefit());
		amendedIncome.setIncome_status(bi.getIncomeStatus());
		amendedIncome.setIncome_support(bi.getIncomeSupport());
		amendedIncome.setIncome_type(bi.getIncomeType());
		amendedIncome.setInvalidity_benefit(bi.getInvalidityBenefit());
		amendedIncome.setJobseekers_allowance(bi.getJobseekersAllowance());
		amendedIncome.setNat_savings_income(bi.getNationalSavings());
		amendedIncome.setOther_deduct(bi.getOtherDeductions());
		amendedIncome.setOther_income(bi.getOtherIncome());
		amendedIncome.setP60_req(bi.getP60());
		amendedIncome.setPaye_income(bi.getPayeIncome());
		amendedIncome.setPension(bi.getPension());
		amendedIncome.setPension_cb(bi.getPensionDocumentsRequired());
		amendedIncome.setProperty(bi.getPropertyIncome());
		amendedIncome.setSched_a_req(bi.getPropertyIncomeDocumentsRequested());
		amendedIncome.setQa_received(bi.getDocumentsReceived());
		amendedIncome.setRetired(bi.getRetired());
		amendedIncome.setSched_d_req(bi.getSelfAssessment());
		amendedIncome.setSelf_employment(bi.getSelfEmployment());
		amendedIncome.setSuppress_reminder(bi.getSuppressReminder());
		amendedIncome.setUnemployed(bi.getUnemployed());
		amendedIncome.setWorking_tax_credit(bi.getWorkingTaxCredit());
		amendedIncome.setOther_deducts_cb(bi.getRequestDeductionsEvidence());
	}

	private void updateInsertBenefactorIncomeParameters(BenefactorIncome bi) {
		com.webmethods.caf.is.wsclient.steps_ui_student.income.wsd.insertbenefactorincome_wsd.BenefactorIncome amendedIncome = this.getInsertBenefactorIncome().getParameters()
				.getInsertBenefactorIncome().getNewBenefactorIncome();

		amendedIncome.setBank_interest(bi.getBankInterest());
		amendedIncome.setBen_hei_bursary_consent(bi.getBenHEIBursaryConsent());
		amendedIncome.setBenefactor_name("");
		amendedIncome.setBenefit(bi.getBenefit());
		amendedIncome.setBenefit_cb(bi.getBenefitRequired());
		amendedIncome.setDividend(bi.getDividends());
		amendedIncome.setReq_sent_date("");
		amendedIncome.setEmp_supp_allowance(bi.getEmploymentSupportAllowance());
		amendedIncome.setIncapacity_benefit(bi.getIncapacityBenefit());
		amendedIncome.setIncome_status(bi.getIncomeStatus());
		amendedIncome.setIncome_support(bi.getIncomeSupport());
		amendedIncome.setIncome_type(bi.getIncomeType());
		amendedIncome.setInvalidity_benefit(bi.getInvalidityBenefit());
		amendedIncome.setJobseekers_allowance(bi.getJobseekersAllowance());
		amendedIncome.setNat_savings_income(bi.getNationalSavings());
		amendedIncome.setOther_deduct(bi.getOtherDeductions());
		amendedIncome.setOther_income(bi.getOtherIncome());
		amendedIncome.setP60_req(bi.getP60());
		amendedIncome.setPaye_income(bi.getPayeIncome());
		amendedIncome.setPension(bi.getPension());
		amendedIncome.setPension_cb(bi.getPensionDocumentsRequired());
		amendedIncome.setProperty(bi.getPropertyIncome());
		amendedIncome.setSched_a_req(bi.getPropertyIncomeDocumentsRequested());
		amendedIncome.setQa_received(bi.getDocumentsReceived());
		amendedIncome.setRetired(bi.getRetired());
		amendedIncome.setSched_d_req(bi.getSelfAssessment());
		amendedIncome.setSelf_employment(bi.getSelfEmployment());
		amendedIncome.setSuppress_reminder(bi.getSuppressReminder());
		amendedIncome.setUnemployed(bi.getUnemployed());
		amendedIncome.setWorking_tax_credit(bi.getWorkingTaxCredit());
	}

	private void updateVariables() {
		try {
			this.setStud_session_id(this.getIncome().getStud_session_id());
		} catch (Exception e) {
			log(e);
		}
	}

	/**
	 * @param benefactorNumber
	 */
	private String getBenId(String benefactorNumber) {
		String benId = null;
		if (benefactorNumber.equalsIgnoreCase("1")) {
			benId = this.getGetIncomeInfo().getResult().getIncome().getStudentBenefactorDetails().getBen1_id();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			benId = this.getGetIncomeInfo().getResult().getIncome().getStudentBenefactorDetails().getBen2_id();
		} else {
			this.createMessage("Benefactor Details", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to convertBenNumberToBenId");
		}
		return benId;
	}

	/**
	 * @return BenefactorNumber
	 */
	private String getBenefactorNumber() {
		return PortalServlet.getCurrentRequest().getParameter("benefactorNumber");
	}

	/**
	 * @param benefactorNumber
	 */
	private BenefactorIncome getRelevantBenefactorIncome(String benefactorNumber) {
		BenefactorIncome benefactorIncome = null;
		if (benefactorNumber.equalsIgnoreCase("1")) {
			benefactorIncome = this.getBenefactorOneIncome();
		} else if (benefactorNumber.equalsIgnoreCase("2")) {
			benefactorIncome = this.getBenefactorTwoIncome();
		} else if (benefactorNumber.equalsIgnoreCase("NEW")) {
			benefactorIncome = this.getNewBenefactorIncome();
		} else {
			this.createMessage("Income", "error", "An invalid Benefactor Number " + benefactorNumber + " has been passed to getRelevantBenefactorIncome");
		}
		return benefactorIncome;
	}

	/**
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

	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}
}