/**
 * 
 */
package com.webmethods.caf.loan;

import com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.LoanContact;
import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class LoanDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private com.webmethods.caf.loan.Loan loan = null;
	private java.lang.String stud_ref_no;
	private java.lang.String stud_crse_year_id;
	private com.webmethods.caf.loan.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private com.webmethods.caf.loan.AddressRequestBean addressRequestBean = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.GetCompleteLoanDetails_WSC getCompleteLoanDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.InsertLoanContact_WSC insertLoanContact = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setfeeloandetails_wsd.SetFeeLoanDetails_WSC setFeeLoanDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.SetLoanContact_WSC setLoanContact = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.SetLoanDetails_WSC setLoanDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.SetSLC_WSC setSLC = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.ValidateLoan_WSC validateLoan = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloancontact_wsd.ValidateLoanContact_WSC validateLoanContact = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getloanmenuinfo_wsd.GetLoanMenuInfo_WSC getLoanMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getStudCrseYearPkeys = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC addressLookupWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC firstLineAddressWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.ValidateFeeLoan_WSC validateFeeLoan = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.ValidateSLC_WSC validateSLC = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.deleteloancontact_wsd.DeleteLoanContact_WSC deleteLoanContact = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider contactRelationDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider feeLoanDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider loanStatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider noNinoDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider otherLoanDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residentialPremisesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider loanContactValidationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider loanValidationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider feeLoanValidationMessagesProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider slcValidationMessagesProvider = null;
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ADDRESSREQUESTBEAN_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ResidentialPremisesProvider.rowVariable}", "residentialPremise" },
			{ "#{ResidentialPremisesProvider.valueBinding}", "#{residentialPremise}" }, { "#{ResidentialPremisesProvider.labelBinding}", "#{residentialPremise}" },
			{ "#{ResidentialPremisesProvider.array}", "#{LoanDefaultviewView.firstLineAddressWrapper.result.residentialPremises}" }, };
	private static final String[][] OTHERLOANDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{otherLoanDDProvider.rowVariable}", "otherloanDD" },
			{ "#{otherLoanDDProvider.valueBinding}", "#{otherloanDD.value}" }, { "#{otherLoanDDProvider.labelBinding}", "#{otherloanDD.label}" },
			{ "#{otherLoanDDProvider.array}", "#{LoanDefaultviewView.getLoanMenuInfo.result.otherloanDD}" }, };
	private static final String[][] NONINODDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{noNinoDDProvider.rowVariable}", "noninoDD" },
			{ "#{noNinoDDProvider.valueBinding}", "#{noninoDD.value}" }, { "#{noNinoDDProvider.labelBinding}", "#{noninoDD.label}" },
			{ "#{noNinoDDProvider.array}", "#{LoanDefaultviewView.getLoanMenuInfo.result.noninoDD}" }, };
	private static final String[][] LOANSTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{loanStatusDDProvider.rowVariable}", "loanstatusDD" },
			{ "#{loanStatusDDProvider.valueBinding}", "#{loanstatusDD.value}" }, { "#{loanStatusDDProvider.labelBinding}", "#{loanstatusDD.label}" },
			{ "#{loanStatusDDProvider.array}", "#{LoanDefaultviewView.getLoanMenuInfo.result.loanstatusDD}" }, };
	private static final String[][] FEELOANDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{feeLoanDDProvider.rowVariable}", "feeloanDD" },
			{ "#{feeLoanDDProvider.valueBinding}", "#{feeloanDD.value}" }, { "#{feeLoanDDProvider.labelBinding}", "#{feeloanDD.label}" },
			{ "#{feeLoanDDProvider.array}", "#{LoanDefaultviewView.getLoanMenuInfo.result.feeloanDD}" }, };
	private static final String[][] CONTACTRELATIONDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{contactRelationDDProvider.rowVariable}", "contactrelDD" },
			{ "#{contactRelationDDProvider.valueBinding}", "#{contactrelDD.value}" }, { "#{contactRelationDDProvider.labelBinding}", "#{contactrelDD.label}" },
			{ "#{contactRelationDDProvider.array}", "#{LoanDefaultviewView.getLoanMenuInfo.result.contactrelDD}" }, };
	private static final String[][] LOANCONTACTVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{LoanContactValidationMessagesProvider.rowType}", "java.lang.String" }, { "#{LoanContactValidationMessagesProvider.rowVariable}", "loanContactValidationMessage" },
			{ "#{LoanContactValidationMessagesProvider.array}", "#{LoanDefaultviewView.validateLoanContact.result.loanContactValidationMessages}" }, };
	private static final String[][] LOANVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{LoanValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{LoanValidationMessagesProvider.rowVariable}", "loanValidationMessage" },
			{ "#{LoanValidationMessagesProvider.array}", "#{LoanDefaultviewView.validateLoan.result.loanValidationMessages}" }, };
	private static final String[][] FEELOANVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{FeeLoanValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{FeeLoanValidationMessagesProvider.rowVariable}", "feeLoanValidationMessage" },
			{ "#{FeeLoanValidationMessagesProvider.array}", "#{LoanDefaultviewView.validateFeeLoan.result.feeLoanValidationMessages}" }, };
	private static final String[][] SLCVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{SlcValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{SlcValidationMessagesProvider.rowVariable}", "loanValidationMessage" },
			{ "#{SlcValidationMessagesProvider.array}", "#{LoanDefaultviewView.validateSLC.result.loanValidationMessages}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS = new String[][] { { "#{getStudCrseYearPkeys.authCredentials.requiresAuth}", "true" },
			{ "#{getStudCrseYearPkeys.parameters.getStudCrseYearPkeys.stud_crse_year_id_in}", "#{LoanDefaultviewView.stud_crse_year_id}" },
			{ "#{getStudCrseYearPkeys.autoRefresh}", "false" }, { "#{getStudCrseYearPkeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudCrseYearPkeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudCrseYearPkeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudCrseYearPKeys_WSD" }, };
	private static final String[][] ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{addressLookupWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{addressLookupWrapper.autoRefresh}", "false" }, { "#{addressLookupWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addressLookupWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{addressLookupWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:addressLookupWrapper_WSD" }, };
	private static final String[][] FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{firstLineAddressWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{firstLineAddressWrapper.autoRefresh}", "false" }, { "#{firstLineAddressWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{firstLineAddressWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{firstLineAddressWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:firstLineAddressWrapper_WSD" }, };
	private static final String[][] GETLOANMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getLoanMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getLoanMenuInfo.autoRefresh}", "false" }, { "#{getLoanMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getLoanMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getLoanMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:getLoanMenuInfo_WSD" }, };
	private static final String[][] GETCOMPLETELOANDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getCompleteLoanDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getCompleteLoanDetails.parameters.getCompleteLoanDetails.stud_crse_year_id}", "#{LoanDefaultviewView.stud_crse_year_id}" },
			{ "#{getCompleteLoanDetails.autoRefresh}", "false" }, { "#{getCompleteLoanDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCompleteLoanDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getCompleteLoanDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:getCompleteLoanDetails_WSD" }, };
	private static final String[][] VALIDATELOANCONTACT_PROPERTY_BINDINGS = new String[][] { { "#{validateLoanContact.authCredentials.requiresAuth}", "true" },
			{ "#{validateLoanContact.parameters.validateLoanContact.stud_ref_no}", "#{LoanDefaultviewView.stud_ref_no}" }, { "#{validateLoanContact.autoRefresh}", "false" },
			{ "#{validateLoanContact.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateLoanContact.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateLoanContact.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:validateLoanContact_WSD" }, };
	private static final String[][] SETLOANCONTACT_PROPERTY_BINDINGS = new String[][] { { "#{setLoanContact.authCredentials.requiresAuth}", "true" },
			{ "#{setLoanContact.parameters.setLoanContact.stud_ref_no}", "#{LoanDefaultviewView.stud_ref_no}" },
			{ "#{setLoanContact.parameters.setLoanContact.employee}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setLoanContact.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setLoanContact.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setLoanContact.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:setLoanContact_WSD" }, };
	private static final String[][] INSERTLOANCONTACT_PROPERTY_BINDINGS = new String[][] { { "#{insertLoanContact.authCredentials.requiresAuth}", "true" },
			{ "#{insertLoanContact.parameters.insertLoanContact.stud_ref_no}", "#{LoanDefaultviewView.stud_ref_no}" },
			{ "#{insertLoanContact.parameters.insertLoanContact.employee}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{insertLoanContact.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertLoanContact.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertLoanContact.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:insertLoanContact_WSD" }, };
	private static final String[][] VALIDATELOAN_PROPERTY_BINDINGS = new String[][] { { "#{validateLoan.authCredentials.requiresAuth}", "true" },
			{ "#{validateLoan.parameters.validateLoan.stud_crse_year_id}", "#{LoanDefaultviewView.stud_crse_year_id}" }, { "#{validateLoan.autoRefresh}", "false" },
			{ "#{validateLoan.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateLoan.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateLoan.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:validateLoan_WSD" }, };
	private static final String[][] SETLOANDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setLoanDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setLoanDetails.parameters.setLoanDetails.stud_crse_year_id}", "#{LoanDefaultviewView.stud_crse_year_id}" },
			{ "#{setLoanDetails.parameters.setLoanDetails.employee}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setLoanDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setLoanDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setLoanDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:setLoanDetails_WSD" }, };
	private static final String[][] VALIDATEFEELOAN_PROPERTY_BINDINGS = new String[][] { { "#{validateFeeLoan.authCredentials.requiresAuth}", "true" },
			{ "#{validateFeeLoan.parameters.validateFeeLoan.stud_crse_year_id}", "#{LoanDefaultviewView.stud_crse_year_id}" }, { "#{validateFeeLoan.autoRefresh}", "false" },
			{ "#{validateFeeLoan.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateFeeLoan.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateFeeLoan.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:validateFeeLoan_WSD" }, };
	private static final String[][] SETFEELOANDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setFeeLoanDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setFeeLoanDetails.parameters.setFeeLoanDetails.stud_crse_year_id}", "#{LoanDefaultviewView.stud_crse_year_id}" },
			{ "#{setFeeLoanDetails.parameters.setFeeLoanDetails.employee}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setFeeLoanDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setFeeLoanDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setFeeLoanDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:setFeeLoanDetails_WSD" }, };
	private static final String[][] VALIDATESLC_PROPERTY_BINDINGS = new String[][] { { "#{validateSLC.authCredentials.requiresAuth}", "true" },
			{ "#{validateSLC.parameters.validateSLC.stud_crse_year_id}", "#{LoanDefaultviewView.stud_crse_year_id}" }, { "#{validateSLC.autoRefresh}", "false" },
			{ "#{validateSLC.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateSLC.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateSLC.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:validateSLC_WSD" }, };
	private static final String[][] SETSLC_PROPERTY_BINDINGS = new String[][] { { "#{setSLC.authCredentials.requiresAuth}", "true" },
			{ "#{setSLC.parameters.setSLC.stud_crse_year_id}", "#{LoanDefaultviewView.stud_crse_year_id}" },
			{ "#{setSLC.parameters.setSLC.employee}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setSLC.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" }, { "#{setSLC.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setSLC.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:setSLC_WSD" }, };
	private static final String[][] DELETELOANCONTACT_PROPERTY_BINDINGS = new String[][] { { "#{deleteLoanContact.authCredentials.requiresAuth}", "true" },
			{ "#{deleteLoanContact.parameters.deleteLoanContact.stud_ref_no}", "#{LoanDefaultviewView.stud_ref_no}" },
			{ "#{deleteLoanContact.parameters.deleteLoanContact.employee}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{deleteLoanContact.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{deleteLoanContact.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{deleteLoanContact.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:deleteLoanContact_WSD" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.loan.wsd.setslcfeeloan_wsd.SetSLCFeeLoan_WSC setSLCFeeLoan = null;
	private static final String[][] SETSLCFEELOAN_PROPERTY_BINDINGS = new String[][] { { "#{setSLCFeeLoan.authCredentials.authenticationMethod}", "1" },
			{ "#{setSLCFeeLoan.authCredentials.requiresAuth}", "true" },
			{ "#{setSLCFeeLoan.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Loan.WSD:setSLCFeeLoan_WSD" },
			{ "#{setSLCFeeLoan.autoRefresh}", "false" }, { "#{setSLCFeeLoan.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setSLCFeeLoan.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setSLCFeeLoan.parameters.setSLCFeeLoan.stud_crse_year_id_}", "#{LoanDefaultviewView.stud_crse_year_id}" },
			{ "#{setSLCFeeLoan.parameters.setSLCFeeLoan.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.invokeInitializingServices();
			this.resetValidation();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.loan.Loan getLoan() {
		if (loan == null) {
			loan = (com.webmethods.caf.loan.Loan) resolveExpression("#{Loan}");
		}
		return loan;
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

	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public com.webmethods.caf.loan.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.loan.ClientSideError) resolveExpression("#{clientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.loan.AddressRequestBean getAddressRequestBean() {
		if (addressRequestBean == null) {
			addressRequestBean = (com.webmethods.caf.loan.AddressRequestBean) resolveExpression("#{addressRequestBean}");
		}

		resolveDataBinding(ADDRESSREQUESTBEAN_PROPERTY_BINDINGS, addressRequestBean, "addressRequestBean", false, false);
		return addressRequestBean;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getGetStudCrseYearPkeys() {
		if (getStudCrseYearPkeys == null) {
			getStudCrseYearPkeys = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC) resolveExpression(
					"#{GetStudCrseYearPkeys}");
		}

		resolveDataBinding(GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS, getStudCrseYearPkeys, "getStudCrseYearPkeys", false, false);
		return getStudCrseYearPkeys;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC getAddressLookupWrapper() {
		if (addressLookupWrapper == null) {
			addressLookupWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC) resolveExpression(
					"#{AddressLookupWrapper}");
		}

		resolveDataBinding(ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS, addressLookupWrapper, "addressLookupWrapper", false, false);
		return addressLookupWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC getFirstLineAddressWrapper() {
		if (firstLineAddressWrapper == null) {
			firstLineAddressWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC) resolveExpression(
					"#{FirstLineAddressWrapper}");
		}

		resolveDataBinding(FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS, firstLineAddressWrapper, "firstLineAddressWrapper", false, false);
		return firstLineAddressWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getloanmenuinfo_wsd.GetLoanMenuInfo_WSC getGetLoanMenuInfo() {
		if (getLoanMenuInfo == null) {
			getLoanMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getloanmenuinfo_wsd.GetLoanMenuInfo_WSC) resolveExpression("#{GetLoanMenuInfo}");
		}

		resolveDataBinding(GETLOANMENUINFO_PROPERTY_BINDINGS, getLoanMenuInfo, "getLoanMenuInfo", false, false);
		return getLoanMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.GetCompleteLoanDetails_WSC getGetCompleteLoanDetails() {
		if (getCompleteLoanDetails == null) {
			getCompleteLoanDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.GetCompleteLoanDetails_WSC) resolveExpression(
					"#{GetCompleteLoanDetails}");
		}

		resolveDataBinding(GETCOMPLETELOANDETAILS_PROPERTY_BINDINGS, getCompleteLoanDetails, "getCompleteLoanDetails", false, false);
		return getCompleteLoanDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloancontact_wsd.ValidateLoanContact_WSC getValidateLoanContact() {
		if (validateLoanContact == null) {
			validateLoanContact = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloancontact_wsd.ValidateLoanContact_WSC) resolveExpression(
					"#{ValidateLoanContact}");
		}

		resolveDataBinding(VALIDATELOANCONTACT_PROPERTY_BINDINGS, validateLoanContact, "validateLoanContact", false, false);
		return validateLoanContact;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.SetLoanContact_WSC getSetLoanContact() {
		if (setLoanContact == null) {
			setLoanContact = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.SetLoanContact_WSC) resolveExpression("#{SetLoanContact}");
		}

		resolveDataBinding(SETLOANCONTACT_PROPERTY_BINDINGS, setLoanContact, "setLoanContact", false, false);
		return setLoanContact;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.InsertLoanContact_WSC getInsertLoanContact() {
		if (insertLoanContact == null) {
			insertLoanContact = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.InsertLoanContact_WSC) resolveExpression("#{InsertLoanContact}");
		}

		resolveDataBinding(INSERTLOANCONTACT_PROPERTY_BINDINGS, insertLoanContact, "insertLoanContact", false, false);
		return insertLoanContact;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.ValidateLoan_WSC getValidateLoan() {
		if (validateLoan == null) {
			validateLoan = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.ValidateLoan_WSC) resolveExpression("#{ValidateLoan}");
		}

		resolveDataBinding(VALIDATELOAN_PROPERTY_BINDINGS, validateLoan, "validateLoan", false, false);
		return validateLoan;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.SetLoanDetails_WSC getSetLoanDetails() {
		if (setLoanDetails == null) {
			setLoanDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.SetLoanDetails_WSC) resolveExpression("#{SetLoanDetails}");
		}

		resolveDataBinding(SETLOANDETAILS_PROPERTY_BINDINGS, setLoanDetails, "setLoanDetails", false, false);
		return setLoanDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.ValidateFeeLoan_WSC getValidateFeeLoan() {
		if (validateFeeLoan == null) {
			validateFeeLoan = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.ValidateFeeLoan_WSC) resolveExpression("#{ValidateFeeLoan}");
		}

		resolveDataBinding(VALIDATEFEELOAN_PROPERTY_BINDINGS, validateFeeLoan, "validateFeeLoan", false, false);
		return validateFeeLoan;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setfeeloandetails_wsd.SetFeeLoanDetails_WSC getSetFeeLoanDetails() {
		if (setFeeLoanDetails == null) {
			setFeeLoanDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setfeeloandetails_wsd.SetFeeLoanDetails_WSC) resolveExpression("#{SetFeeLoanDetails}");
		}

		resolveDataBinding(SETFEELOANDETAILS_PROPERTY_BINDINGS, setFeeLoanDetails, "setFeeLoanDetails", false, false);
		return setFeeLoanDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.ValidateSLC_WSC getValidateSLC() {
		if (validateSLC == null) {
			validateSLC = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.ValidateSLC_WSC) resolveExpression("#{ValidateSLC}");
		}

		resolveDataBinding(VALIDATESLC_PROPERTY_BINDINGS, validateSLC, "validateSLC", false, false);
		return validateSLC;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.SetSLC_WSC getSetSLC() {
		if (setSLC == null) {
			setSLC = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.SetSLC_WSC) resolveExpression("#{SetSLC}");
		}

		resolveDataBinding(SETSLC_PROPERTY_BINDINGS, setSLC, "setSLC", false, false);
		return setSLC;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidentialPremisesProvider() {
		if (residentialPremisesProvider == null) {
			residentialPremisesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{ResidentialPremisesProvider}");
		}

		resolveDataBinding(RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS, residentialPremisesProvider, "residentialPremisesProvider", false, false);
		return residentialPremisesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getContactRelationDDProvider() {
		if (contactRelationDDProvider == null) {
			contactRelationDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{ContactRelationDDProvider}");
		}

		resolveDataBinding(CONTACTRELATIONDDPROVIDER_PROPERTY_BINDINGS, contactRelationDDProvider, "contactRelationDDProvider", false, false);
		return contactRelationDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getFeeLoanDDProvider() {
		if (feeLoanDDProvider == null) {
			feeLoanDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{FeeLoanDDProvider}");
		}

		resolveDataBinding(FEELOANDDPROVIDER_PROPERTY_BINDINGS, feeLoanDDProvider, "feeLoanDDProvider", false, false);
		return feeLoanDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getLoanStatusDDProvider() {
		if (loanStatusDDProvider == null) {
			loanStatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{LoanStatusDDProvider}");
		}

		resolveDataBinding(LOANSTATUSDDPROVIDER_PROPERTY_BINDINGS, loanStatusDDProvider, "loanStatusDDProvider", false, false);
		return loanStatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getNoNinoDDProvider() {
		if (noNinoDDProvider == null) {
			noNinoDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{NoNinoDDProvider}");
		}

		resolveDataBinding(NONINODDPROVIDER_PROPERTY_BINDINGS, noNinoDDProvider, "noNinoDDProvider", false, false);
		return noNinoDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getOtherLoanDDProvider() {
		if (otherLoanDDProvider == null) {
			otherLoanDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{OtherLoanDDProvider}");
		}

		resolveDataBinding(OTHERLOANDDPROVIDER_PROPERTY_BINDINGS, otherLoanDDProvider, "otherLoanDDProvider", false, false);
		return otherLoanDDProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getLoanContactValidationMessagesProvider() {
		if (loanContactValidationMessagesProvider == null) {
			loanContactValidationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{LoanContactValidationMessagesProvider}");
		}

		resolveDataBinding(LOANCONTACTVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, loanContactValidationMessagesProvider, "loanContactValidationMessagesProvider", false, false);
		return loanContactValidationMessagesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getLoanValidationMessagesProvider() {
		if (loanValidationMessagesProvider == null) {
			loanValidationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{LoanValidationMessagesProvider}");
		}

		resolveDataBinding(LOANVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, loanValidationMessagesProvider, "loanValidationMessagesProvider", false, false);
		return loanValidationMessagesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getFeeLoanValidationMessagesProvider() {
		if (feeLoanValidationMessagesProvider == null) {
			feeLoanValidationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{FeeLoanValidationMessagesProvider}");
		}

		resolveDataBinding(FEELOANVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, feeLoanValidationMessagesProvider, "feeLoanValidationMessagesProvider", false, false);
		return feeLoanValidationMessagesProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSlcValidationMessagesProvider() {
		if (slcValidationMessagesProvider == null) {
			slcValidationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{SlcValidationMessagesProvider}");
		}

		resolveDataBinding(SLCVALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, slcValidationMessagesProvider, "slcValidationMessagesProvider", false, false);
		return slcValidationMessagesProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.deleteloancontact_wsd.DeleteLoanContact_WSC getDeleteLoanContact() {
		if (deleteLoanContact == null) {
			deleteLoanContact = (com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.deleteloancontact_wsd.DeleteLoanContact_WSC) resolveExpression("#{DeleteLoanContact}");
		}

		resolveDataBinding(DELETELOANCONTACT_PROPERTY_BINDINGS, deleteLoanContact, "deleteLoanContact", false, false);
		return deleteLoanContact;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.loan.wsd.setslcfeeloan_wsd.SetSLCFeeLoan_WSC getSetSLCFeeLoan() {
		if (setSLCFeeLoan == null) {
			setSLCFeeLoan = (com.webmethods.caf.wsclient.steps_ui_student.loan.wsd.setslcfeeloan_wsd.SetSLCFeeLoan_WSC) resolveExpression("#{SetSLCFeeLoan}");
		}

		resolveDataBinding(SETSLCFEELOAN_PROPERTY_BINDINGS, setSLCFeeLoan, "setSLCFeeLoan", false, false);
		return setSLCFeeLoan;
	}

	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	public String fetchFirstLineAddress() {
		String loanContact = this.getLoanContact();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.LoanContact amendingLoanContact;
		if (loanContact.equalsIgnoreCase("1")) {
			amendingLoanContact = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails().getLoanContactOne();
		} else {
			amendingLoanContact = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails().getLoanContactTwo();
		}
		this.getAddressRequestBean().setPostCode(amendingLoanContact.getPostcode());
		this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode(this.getAddressRequestBean().getPostCode());
		this.getFirstLineAddressWrapper().refresh();

		return null;
	}

	public String fetchCompleteAddress() {
		String loanContact = this.getLoanContact();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.LoanContact amendingLoanContact;
		String postcode = "";
		String premise = "";
		if (loanContact.equals("1")) {
			amendingLoanContact = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails().getLoanContactOne();
			premise = this.getAddressRequestBean().getPremiseContactOne();
		} else {
			amendingLoanContact = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails().getLoanContactTwo();
			premise = this.getAddressRequestBean().getPremiseContactTwo();
		}
		postcode = amendingLoanContact.getPostcode();
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(postcode);
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(premise);
		this.getAddressLookupWrapper().refresh();

		amendingLoanContact.setAddrl1(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine1());
		amendingLoanContact.setAddrl2(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine2());
		amendingLoanContact.setAddrl3(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine3());

		return null;
	}

	public String updateLoanContacts() {

		String loanContact = this.getLoanContact();
		LoanContact contact = getContactDetails(loanContact);
		validateLoanContact(loanContact, contact, "UPDATE");

		if (this.getValidateLoanContact().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateLoanContact().getResult().isIsValidLoanContact()) {
				this.updateSetLoanContact(contact, loanContact);
				this.getSetLoanContact().refresh();
				this.getGetCompleteLoanDetails().refresh();
			}
		}

		return null;
	}

	public String addLoanContact() {

		String loanContact = this.getLoanContact();
		LoanContact contact = getContactDetails(loanContact);
		validateLoanContact(loanContact, contact, "ADD");

		if (this.getValidateLoanContact().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateLoanContact().getResult().isIsValidLoanContact()) {
				this.updateInsertLoanContact(contact, loanContact);
				this.getInsertLoanContact().refresh();
				this.getGetCompleteLoanDetails().refresh();
			}
		}

		return null;
	}

	public String delLoanContact() {
		this.getDeleteLoanContact().getParameters().getDeleteLoanContact().setContactNumber(this.getLoanContact());
		this.getDeleteLoanContact().refresh();
		this.getGetCompleteLoanDetails().refresh();
		return null;
	}

	public String updateLoanDetails() {
		this.updateValidateLoan();
		this.getValidateLoan().refresh();
		if (this.getValidateLoan().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateLoan().getResult().isIsValidLoan()) {
				this.updateSetLoanDetails();
				this.getSetLoanDetails().refresh();

			}
		}
		this.getGetCompleteLoanDetails().refresh();
		return null;
	}

	public String updateFeeLoanDetails() {
		this.updateValidateFeeLoan();
		this.getValidateFeeLoan().refresh();
		if (this.getValidateFeeLoan().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateFeeLoan().getResult().isIsValidFeeLoan()) {
				this.updateSetFeeLoan();
				this.getSetFeeLoanDetails().refresh();
			}
		}
		this.getGetCompleteLoanDetails().refresh();
		return null;
	}

	public String resubmitLoan() {
		this.updateValidateSLC();
		this.getValidateSLC().refresh();
		if (this.getValidateSLC().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateSLC().getResult().isIsValidLoan()) {
				this.updateSetSLC();
				this.getSetSLC().refresh();
			}
		}
		this.getGetCompleteLoanDetails().refresh();
		return null;
	}

	public String resubmitFeeLoan() {
		// Validation on client-side completed already - see FeeLoanAppStatus drop-down
		this.updateSetSLCFeeLoan();
		this.getSetSLCFeeLoan().refresh();

		return null;
	}

	public String clearValidationMessage() {
		this.resetValidation();
		return null;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();

		this.updateVariables();

		if (this.isNotAsyncCall()) {
			this.getGetCompleteLoanDetails().refresh();
		}

	}

	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
		this.resetServiceErrors();
		this.getAddressRequestBean().setShowAddressScript("");
	}

	private void validateLoanContact(String loanContact, LoanContact contact, String action) {
		this.updateValidateLoanContact(contact, loanContact, action);
		this.getValidateLoanContact().refresh();
	}

	private LoanContact getContactDetails(String loanContact) {

		LoanContact contact;

		if (loanContact.equalsIgnoreCase("1")) {
			contact = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails().getLoanContactOne();
		} else {
			contact = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails().getLoanContactTwo();
		}
		return contact;
	}

	private void updateValidateLoanContact(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.LoanContact contact, String loanContact,
			String action) {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloancontact_wsd.LoanContact validationLoanContact = this.getValidateLoanContact().getParameters()
				.getValidateLoanContact().getContact();
		this.getValidateLoanContact().getParameters().getValidateLoanContact().setContactNumber(loanContact);
		validationLoanContact.setContact_name(contact.getContact_name());
		validationLoanContact.setRelationship(contact.getRelationship());
		validationLoanContact.setAddrl1(contact.getAddrl1());
		validationLoanContact.setAddrl2(contact.getAddrl2());
		validationLoanContact.setAddrl3(contact.getAddrl3());
		validationLoanContact.setPostcode(contact.getPostcode());
		validationLoanContact.setTele_no(contact.getTele_no());
		this.getValidateLoanContact().getParameters().getValidateLoanContact().setAction(action);
	}

	private void updateInsertLoanContact(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.LoanContact contact, String loanContact) {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.insertloancontact_wsd.LoanContact newLoanContact = this.getInsertLoanContact().getParameters()
				.getInsertLoanContact().getContact();
		this.getInsertLoanContact().getParameters().getInsertLoanContact().setContactNumber(loanContact);
		newLoanContact.setContact_name(contact.getContact_name());
		newLoanContact.setRelationship(contact.getRelationship());
		newLoanContact.setAddrl1(contact.getAddrl1());
		newLoanContact.setAddrl2(contact.getAddrl2());
		newLoanContact.setAddrl3(contact.getAddrl3());
		newLoanContact.setPostcode(contact.getPostcode());
		newLoanContact.setTele_no(contact.getTele_no());
	}

	private void updateSetLoanContact(com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.LoanContact contact, String loanContact) {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloancontact_wsd.LoanContact amendingLoanContact = this.getSetLoanContact().getParameters().getSetLoanContact()
				.getContact();
		this.getSetLoanContact().getParameters().getSetLoanContact().setContactNumber(loanContact);
		amendingLoanContact.setContact_name(contact.getContact_name());
		amendingLoanContact.setRelationship(contact.getRelationship());
		amendingLoanContact.setAddrl1(contact.getAddrl1());
		amendingLoanContact.setAddrl2(contact.getAddrl2());
		amendingLoanContact.setAddrl3(contact.getAddrl3());
		amendingLoanContact.setPostcode(contact.getPostcode());
		amendingLoanContact.setTele_no(contact.getTele_no());
	}

	private void updateValidateLoan() {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.Loan loanDetails = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails()
				.getStudentLoanDetails();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateloan_wsd.Loan validationLoan = this.getValidateLoan().getParameters().getValidateLoan().getLoanDetails();
		validationLoan.setBankrupt(loanDetails.getBankrupt());
		validationLoan.setLoan_amount(loanDetails.getLoan_amount());
		validationLoan.setLoan_given(loanDetails.getLoan_given());
		validationLoan.setLoan_sign_date(loanDetails.getLoan_sign_date());
		validationLoan.setMaximum_loan(loanDetails.getMaximum_loan());
		validationLoan.setNino(loanDetails.getNino());
		validationLoan.setNo_nino_reason(loanDetails.getNo_nino_reason());
	}

	private void updateSetLoanDetails() {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.Loan loanDetails = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails()
				.getStudentLoanDetails();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setloandetails_wsd.Loan amendedLoan = this.getSetLoanDetails().getParameters().getSetLoanDetails()
				.getLoanDetails();
		amendedLoan.setBankrupt(loanDetails.getBankrupt());
		amendedLoan.setLoan_amount(loanDetails.getLoan_amount());
		amendedLoan.setLoan_given(loanDetails.getLoan_given());
		amendedLoan.setLoan_sign_date(loanDetails.getLoan_sign_date());
		amendedLoan.setMaximum_loan(loanDetails.getMaximum_loan());
		amendedLoan.setNino(loanDetails.getNino());
		amendedLoan.setNo_nino_reason(loanDetails.getNo_nino_reason());
	}

	private void updateValidateFeeLoan() {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.FeeLoan feeLoanDetails = this.getGetCompleteLoanDetails().getResult()
				.getCompleteLoanDetails().getFeeLoanDetails();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validatefeeloan_wsd.FeeLoan validationFeeLoan = this.getValidateFeeLoan().getParameters().getValidateFeeLoan()
				.getFeeLoanDetails();
		validationFeeLoan.setCommence_session(feeLoanDetails.getCommence_session());
		validationFeeLoan.setFee_loan_amt(feeLoanDetails.getFee_loan_amt());
		validationFeeLoan.setFee_loan_charged(feeLoanDetails.getFee_loan_charged());
		validationFeeLoan.setFee_loan_given(feeLoanDetails.getFee_loan_given());
		validationFeeLoan.setFee_loan_sign_date(feeLoanDetails.getFee_loan_sign_date());
		validationFeeLoan.setMax_fee_loan(feeLoanDetails.getMax_fee_loan());
	}

	private void updateSetFeeLoan() {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.FeeLoan feeLoanDetails = this.getGetCompleteLoanDetails().getResult()
				.getCompleteLoanDetails().getFeeLoanDetails();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setfeeloandetails_wsd.FeeLoan amendedFeeLoan = this.getSetFeeLoanDetails().getParameters().getSetFeeLoanDetails()
				.getFeeLoanDetails();
		amendedFeeLoan.setCommence_session(feeLoanDetails.getCommence_session());
		amendedFeeLoan.setFee_loan_amt(feeLoanDetails.getFee_loan_amt());
		amendedFeeLoan.setFee_loan_charged(feeLoanDetails.getFee_loan_charged());
		amendedFeeLoan.setFee_loan_given(feeLoanDetails.getFee_loan_given());
		amendedFeeLoan.setFee_loan_sign_date(feeLoanDetails.getFee_loan_sign_date());
		amendedFeeLoan.setMax_fee_loan(feeLoanDetails.getMax_fee_loan());
	}

	private void updateValidateSLC() {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.SLC slc = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails()
				.getSLCDetails();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.validateslc_wsd.SLC validationSLC = this.getValidateSLC().getParameters().getValidateSLC().getSLCDetails();
		validationSLC.setLoan_app_status(slc.getLoan_app_status());
		validationSLC.setLoan_ass_status(slc.getLoan_ass_status());
	}

	private void updateSetSLC() {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.SLC slc = this.getGetCompleteLoanDetails().getResult().getCompleteLoanDetails()
				.getSLCDetails();
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.setslc_wsd.SLC amendedSLC = this.getSetSLC().getParameters().getSetSLC().getSLCDetails();
		amendedSLC.setLoan_app_status(slc.getLoan_app_status());
		amendedSLC.setLoan_ass_status(slc.getLoan_ass_status());
	}

	private void updateSetSLCFeeLoan() {
		com.webmethods.caf.is.wsclient.steps_ui_student.loan.wsd.getcompleteloandetails_wsd.SLCFeeLoan slcFeeLoan = this.getGetCompleteLoanDetails().getResult()
				.getCompleteLoanDetails().getSLCFeeLoanDetails();
		com.webmethods.caf.wsclient.steps_ui_student.loan.wsd.setslcfeeloan_wsd.SLCFeeLoan amendedSLCFeeLoan = this.getSetSLCFeeLoan().getParameters().getSetSLCFeeLoan()
				.getSLCFeeLoanDetails();
		amendedSLCFeeLoan.setFee_loan_status(slcFeeLoan.getFee_loan_status());
	}

	/**
	 * @return loanContact
	 */
	private String getLoanContact() {
		return PortalServlet.getCurrentRequest().getParameter("loanContact");
	}

	private void invokeInitializingServices() {
		String scy = "";
		this.getGetLoanMenuInfo().refresh();
		try {
			scy = this.getLoan().getStud_crse_year_id();
		} catch (Exception e) {
			log(e);
		}
		this.getGetStudCrseYearPkeys().getParameters().getGetStudCrseYearPkeys().setStud_crse_year_id_in(scy);
		this.getGetStudCrseYearPkeys().refresh();
		this.setStud_ref_no(this.getGetStudCrseYearPkeys().getResult().getStud_ref_no());
	}

	private void resetValidation() {
		this.getValidateLoanContact().getResult().setIsValidLoanContact(true);
		this.getValidateLoanContact().getResult().setLoanContactValidationMessages(new String[] {});
		this.getValidateLoan().getResult().setIsValidLoan(true);
		this.getValidateLoan().getResult().setLoanValidationMessages(new String[] {});
		this.getValidateFeeLoan().getResult().setIsValidFeeLoan(true);
		this.getValidateFeeLoan().getResult().setFeeLoanValidationMessages(new String[] {});
		this.getValidateSLC().getResult().setIsValidLoan(true);
		this.getValidateSLC().getResult().setLoanValidationMessages(new String[] {});
	}

	private void resetServiceErrors() {
		this.getFirstLineAddressWrapper().getResult().setError_boolean("false");
		this.getFirstLineAddressWrapper().getResult().setError_text("");
		this.getAddressLookupWrapper().getResult().setError_boolean("false");
		this.getAddressLookupWrapper().getResult().setError_text("");
		this.getGetLoanMenuInfo().getResult().setError_boolean("false");
		this.getGetLoanMenuInfo().getResult().setError_text("");
		this.getGetCompleteLoanDetails().getResult().setError_boolean("false");
		this.getGetCompleteLoanDetails().getResult().setError_text("");
		this.getSetLoanContact().getResult().setError_boolean("false");
		this.getSetLoanContact().getResult().setError_text("");
		this.getInsertLoanContact().getResult().setError_boolean("false");
		this.getInsertLoanContact().getResult().setError_text("");
		this.getDeleteLoanContact().getResult().setError_boolean("false");
		this.getDeleteLoanContact().getResult().setError_text("");
		this.getValidateLoanContact().getResult().setError_boolean("false");
		this.getValidateLoanContact().getResult().setError_text("");
		this.getSetLoanDetails().getResult().setError_boolean("false");
		this.getSetLoanDetails().getResult().setError_text("");
		this.getValidateLoan().getResult().setError_boolean("false");
		this.getValidateLoan().getResult().setError_text("");
		this.getSetFeeLoanDetails().getResult().setError_boolean("false");
		this.getSetFeeLoanDetails().getResult().setError_text("");
		this.getValidateFeeLoan().getResult().setError_boolean("false");
		this.getValidateFeeLoan().getResult().setError_text("");
		this.getSetSLC().getResult().setError_boolean("false");
		this.getSetSLC().getResult().setError_text("");
		this.getSetSLCFeeLoan().getResult().setError_boolean("false");
		this.getSetSLCFeeLoan().getResult().setError_text("");
		this.getValidateSLC().getResult().setError_boolean("false");
		this.getValidateSLC().getResult().setError_text("");
	}

	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	private void updateVariables() {
		try {
			this.setStud_crse_year_id(this.getLoan().getStud_crse_year_id());
		} catch (Exception e) {
			log(e);
		}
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

	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

}