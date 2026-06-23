package com.webmethods.caf.studentdetails;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


import com.webmethods.portal.framework.impl.PortalServlet;

/**
 * @author Paddy
 *
 */

public class StudentDetailsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studentdetails.StudentDetails studentDetails = null;
	private com.webmethods.caf.studentdetails.SuspendDetails suspendDetails = null;
	private com.webmethods.caf.studentdetails.PersonalDetails personalDetails = null;
	private com.webmethods.caf.studentdetails.ContactDetails contactDetails = null;
	private com.webmethods.caf.studentdetails.BankDetails bankDetails = null;
	private com.webmethods.caf.studentdetails.StudentAddresses studentAddresses = null;
	private com.webmethods.caf.studentdetails.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.String stud_ref_no;
	private java.lang.String studSessionId;
	private com.webmethods.caf.studentdetails.AddressRequestBean addressRequestBean = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC firstLineAddressWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC addressLookupWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.Std_WSC getCompleteStudentDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.PerDets_WSC validatePersonalDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatecontactdetails_wsd.VContDets_WSC validateContactDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatebankdetails_wsd.ValidBankDets_WSC validateBankDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.SetPersonalDets_WSC setPersonalDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.SetContactDetails_WSC setContactDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setbankdetails_wsd.SetBankDetails_WSC setBankDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.sethomeaddress_wsd.SetHomeAddress_WSC setHomeAddress = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserthomeaddress_wsd.InsertHomeAddress_WSC insertHomeAddress = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.settermaddress_wsd.SetTermAddress_WSC setTermAddress = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserttermaddress_wsd.InsertTermAddress_WSC insertTermAddress = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setsuspend_wsd.SetSuspend_WSC setSuspend = null;
	private java.util.ArrayList<java.lang.String> validationMessages = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider validationMessagesProvider = null;
	private java.lang.Boolean isValidationMessagesPresent;
	private com.webmethods.caf.studentdetails.SynchroniseDetails synchroniseDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.clearbankdetails_wsd.ClearBankDetails_WSC clearBankDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.MenuWSC getStudentDetailsMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.ValidHomeAddr_WSC validateHomeAddress = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.ValidTermAddr_WSC validateTermAddress = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider duplicateBankDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residenceTypeDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residenceDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider nationalityDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider maritalStatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider locationDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residentialPremisesProvider = null;
	//private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider euSettledStatusesDDProvider = null; //******************************MT
	
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SUSPENDDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] PERSONALDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CONTACTDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] BANKDETAILS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTADDRESSES_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ADDRESSREQUESTBEAN_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] VALIDATIONMESSAGES_PROPERTY_BINDINGS = new String[][] {};
	
	
	private static final String[][] VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ValidationMessagesProvider.rowType}", "java.lang.String" },
			{ "#{ValidationMessagesProvider.rowVariable}", "validationMessage" },
			{ "#{ValidationMessagesProvider.list}", "#{StudentDetailsDefaultviewView.validationMessages}" }, };
	private static final String[][] SYNCHRONISEDETAILS_PROPERTY_BINDINGS = new String[][] {};
	
	
	private static final String[][] DUPLICATEBANKDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{duplicateBankDDProvider.rowVariable}", "bankdupDD" },
			{ "#{duplicateBankDDProvider.valueBinding}", "#{bankdupDD.value}" }, { "#{duplicateBankDDProvider.labelBinding}", "#{bankdupDD.label}" },
			{ "#{duplicateBankDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.bankdupDD}" }, };
	private static final String[][] RESIDENCETYPEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{residenceTypeDDProvider.rowVariable}", "residencetypeDD" },
			{ "#{residenceTypeDDProvider.valueBinding}", "#{residencetypeDD.value}" }, { "#{residenceTypeDDProvider.labelBinding}", "#{residencetypeDD.label}" },
			{ "#{residenceTypeDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.residencetypeDD}" }, };
	private static final String[][] RESIDENCEDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{residenceDDProvider.rowVariable}", "residenceDD" },
			{ "#{residenceDDProvider.valueBinding}", "#{residenceDD.value}" }, { "#{residenceDDProvider.labelBinding}", "#{residenceDD.label}" },
			{ "#{residenceDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.residenceDD}" }, };
	private static final String[][] NATIONALITYDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{nationalityDDProvider.rowVariable}", "nationalityDD" },
			{ "#{nationalityDDProvider.valueBinding}", "#{nationalityDD.value}" }, { "#{nationalityDDProvider.labelBinding}", "#{nationalityDD.label}" },
			{ "#{nationalityDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.nationalityDD}" }, };
	private static final String[][] MARITALSTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{maritalStatusDDProvider.rowVariable}", "maritalstatusDD" },
			{ "#{maritalStatusDDProvider.valueBinding}", "#{maritalstatusDD.value}" }, { "#{maritalStatusDDProvider.labelBinding}", "#{maritalstatusDD.label}" },
			{ "#{maritalStatusDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.maritalstatusDD}" }, };
	private static final String[][] LOCATIONDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{locationDDProvider.rowVariable}", "locationDD" },
			{ "#{locationDDProvider.valueBinding}", "#{locationDD.value}" }, { "#{locationDDProvider.labelBinding}", "#{locationDD.label}" },
			{ "#{locationDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.locationDD}" }, };
	private static final String[][] RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{ResidentialPremisesProvider.rowVariable}", "residentialPremise" },
			{ "#{ResidentialPremisesProvider.valueBinding}", "#{residentialPremise}" }, { "#{ResidentialPremisesProvider.labelBinding}", "#{residentialPremise}" },
			{ "#{ResidentialPremisesProvider.array}", "#{StudentDetailsDefaultviewView.firstLineAddressWrapper.result.residentialPremises}" }, };
	
	//******************************MT
	//private static final String[][] EUSETTLEDSTATUSESDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{euSettledStatusesDDProvider.rowVariable}", "euSettledStatusesDD" },
	//		{ "#{euSettledStatusesDDProvider.valueBinding}", "#{euSettledStatusesDD.value}" }, { "#{euSettledStatusesDDProvider.labelBinding}", "#{euSettledStatusesDD.label}" },
	//		{ "#{euSettledStatusesDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.nationalityDD}" }, };
			
			
			
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{firstLineAddressWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{firstLineAddressWrapper.autoRefresh}", "false" },
			{ "#{firstLineAddressWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:firstLineAddressWrapper_WSD" },
			{ "#{firstLineAddressWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{firstLineAddressWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{addressLookupWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{addressLookupWrapper.autoRefresh}", "false" },
			{ "#{addressLookupWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:addressLookupWrapper_WSD" },
			{ "#{addressLookupWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{addressLookupWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETCOMPLETESTUDENTDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getCompleteStudentDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getCompleteStudentDetails.autoRefresh}", "false" },
			{ "#{getCompleteStudentDetails.parameters.getCompleteStudentDetails.stud_session_id}", "#{StudentDetailsDefaultviewView.studSessionId}" },
			{ "#{getCompleteStudentDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:getCompleteStudentDetails_WSD" },
			{ "#{getCompleteStudentDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCompleteStudentDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDENTDETAILSMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getStudentDetailsMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentDetailsMenuInfo.autoRefresh}", "false" },
			{ "#{getStudentDetailsMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:getStudentDetailsMenuInfo_WSD" },
			{ "#{getStudentDetailsMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentDetailsMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] VALIDATEPERSONALDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{validatePersonalDetails.authCredentials.requiresAuth}", "true" },
			{ "#{validatePersonalDetails.autoRefresh}", "false" },
			{ "#{validatePersonalDetails.parameters.validatePersonalDetails.stud_session_id}", "#{StudentDetailsDefaultviewView.studSessionId}" },
			{ "#{validatePersonalDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:validatePersonalDetails_WSD" },
			{ "#{validatePersonalDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validatePersonalDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] VALIDATECONTACTDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{validateContactDetails.authCredentials.requiresAuth}", "true" },
			{ "#{validateContactDetails.autoRefresh}", "false" },
			{ "#{validateContactDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:validateContactDetails_WSD" },
			{ "#{validateContactDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateContactDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] VALIDATEBANKDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{validateBankDetails.authCredentials.requiresAuth}", "true" },
			{ "#{validateBankDetails.autoRefresh}", "false" },
			{ "#{validateBankDetails.parameters.validateBankDetails.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{validateBankDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:validateBankDetails_WSD" },
			{ "#{validateBankDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateBankDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] VALIDATEHOMEADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{validateHomeAddress.authCredentials.requiresAuth}", "true" },
			{ "#{validateHomeAddress.autoRefresh}", "false" },
			{ "#{validateHomeAddress.parameters.validateHomeAddress.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{validateHomeAddress.parameters.validateHomeAddress.transactionType}", "#{StudentDetailsDefaultviewView.addressRequestBean.addressTransaction.transactionType}" },
			{ "#{validateHomeAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateHomeAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateHomeAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:validateHomeAddress_WSD" }, };
	private static final String[][] VALIDATETERMADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{validateTermAddress.authCredentials.requiresAuth}", "true" },
			{ "#{validateTermAddress.autoRefresh}", "false" },
			{ "#{validateTermAddress.parameters.validateTermAddress.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{validateTermAddress.parameters.validateTermAddress.transactionType}", "#{StudentDetailsDefaultviewView.addressRequestBean.addressTransaction.transactionType}" },
			{ "#{validateTermAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateTermAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateTermAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:validateTermAddress_WSD" }, };
	private static final String[][] SETCONTACTDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setContactDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setContactDetails.parameters.setContactDetails.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{setContactDetails.parameters.setContactDetails.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{setContactDetails.autoRefresh}", "false" },
			{ "#{setContactDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setContactDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setContactDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:setContactDetails_WSD" }, };
	private static final String[][] SETBANKDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setBankDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setBankDetails.parameters.setBankDetails.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{setBankDetails.parameters.setBankDetails.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{setBankDetails.autoRefresh}", "false" },
			{ "#{setBankDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setBankDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setBankDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:setBankDetails_WSD" }, };
	private static final String[][] CLEARBANKDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{clearBankDetails.authCredentials.requiresAuth}", "true" },
			{ "#{clearBankDetails.parameters.clearBankDetails.stud_ref_no_in}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{clearBankDetails.parameters.clearBankDetails.user_in}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{clearBankDetails.autoRefresh}", "false" },
			{ "#{clearBankDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{clearBankDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{clearBankDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:clearBankDetails_WSD" }, };
	private static final String[][] SETHOMEADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{setHomeAddress.authCredentials.requiresAuth}", "true" },
			{ "#{setHomeAddress.parameters.setHomeAddress.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{setHomeAddress.parameters.setHomeAddress.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{setHomeAddress.autoRefresh}", "false" },
			{ "#{setHomeAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setHomeAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setHomeAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:setHomeAddress_WSD" }, };
	private static final String[][] INSERTHOMEADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{insertHomeAddress.authCredentials.requiresAuth}", "true" },
			{ "#{insertHomeAddress.parameters.insertHomeAddress.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{insertHomeAddress.parameters.insertHomeAddress.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{insertHomeAddress.autoRefresh}", "false" },
			{ "#{insertHomeAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertHomeAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertHomeAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:insertHomeAddress_WSD" }, };
	private static final String[][] SETTERMADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{setTermAddress.authCredentials.requiresAuth}", "true" },
			{ "#{setTermAddress.parameters.setTermAddress.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{setTermAddress.parameters.setTermAddress.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{setTermAddress.autoRefresh}", "false" },
			{ "#{setTermAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setTermAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setTermAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:setTermAddress_WSD" }, };
	private static final String[][] INSERTTERMADDRESS_PROPERTY_BINDINGS = new String[][] { { "#{insertTermAddress.authCredentials.requiresAuth}", "true" },
			{ "#{insertTermAddress.parameters.insertTermAddress.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{insertTermAddress.parameters.insertTermAddress.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{insertTermAddress.autoRefresh}", "false" },
			{ "#{insertTermAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{insertTermAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{insertTermAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:insertTermAddress_WSD" }, };
	private static final String[][] SETSUSPEND_PROPERTY_BINDINGS = new String[][] { { "#{setSuspend.authCredentials.requiresAuth}", "true" },
			{ "#{setSuspend.parameters.setSuspend.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{setSuspend.parameters.setSuspend.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, { "#{setSuspend.autoRefresh}", "false" },
			{ "#{setSuspend.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setSuspend.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setSuspend.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:setSuspend_WSD" }, };
	private static final String[][] SETPERSONALDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{setPersonalDetails.authCredentials.requiresAuth}", "true" },
			{ "#{setPersonalDetails.parameters.setPersonalDetails.employee}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setPersonalDetails.autoRefresh}", "false" },
			{ "#{setPersonalDetails.parameters.setPersonalDetails.stud_session_id}", "#{StudentDetailsDefaultviewView.studSessionId}" },
			{ "#{setPersonalDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setPersonalDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setPersonalDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:setPersonalDetails_WSD" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.GetOnlineAccount_WSC getOnlineAccount = null;
	private static final String[][] GETONLINEACCOUNT_PROPERTY_BINDINGS = new String[][] { { "#{getOnlineAccount.authCredentials.authenticationMethod}", "1" },
			{ "#{getOnlineAccount.authCredentials.requiresAuth}", "true" }, { "#{getOnlineAccount.autoRefresh}", "false" },
			{ "#{getOnlineAccount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getOnlineAccount.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getOnlineAccount.parameters.getOnlineAccount.stud_ref_no_in}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{getOnlineAccount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:getOnilneAccount_WSD" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC getDeceasedFlag = null;
	private transient com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.setdeceasedflag_wsd.SetDeceasedFlag_WSC setDeceasedFlag = null;
	private static final String[][] GETDECEASEDFLAG_PROPERTY_BINDINGS = new String[][] { { "#{getDeceasedFlag.authCredentials.authenticationMethod}", "1" },
			{ "#{getDeceasedFlag.authCredentials.requiresAuth}", "true" }, { "#{getDeceasedFlag.autoRefresh}", "false" },
			{ "#{getDeceasedFlag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDeceasedFlag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDeceasedFlag.parameters.getDeceasedFlag.stud_ref_no}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{getDeceasedFlag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:getDeceasedFlag_WSD" }, };
	private static final String[][] SETDECEASEDFLAG_PROPERTY_BINDINGS = new String[][] { { "#{setDeceasedFlag.authCredentials.authenticationMethod}", "1" },
			{ "#{setDeceasedFlag.authCredentials.requiresAuth}", "true" }, { "#{setDeceasedFlag.autoRefresh}", "false" },
			{ "#{setDeceasedFlag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:setDeceasedFlag_WSD" },
			{ "#{setDeceasedFlag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setDeceasedFlag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setDeceasedFlag.parameters.setDeceasedFlag.stud_ref_no_in}", "#{StudentDetailsDefaultviewView.stud_ref_no}" },
			{ "#{setDeceasedFlag.parameters.setDeceasedFlag.employee}", "#{facesContext.externalContext.userPrincipal.name}" }, };
	private transient com.webmethods.caf.DeceasedDetails deceasedDetails = null;
	private java.util.ArrayList<java.lang.String[]> notiTypes = null;
	private static final String[][] NOTITYPES_PROPERTY_BINDINGS = new String[][] {};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider notiTypeProvider = null;
	private static final String[][] NOTITYPEPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{notiTypeProvider.rowVariable}", "notiType" },
			{ "#{notiTypeProvider.valueBinding}", "#{notiType[0]}" }, { "#{notiTypeProvider.labelBinding}", "#{notiType[1]}" },
			{ "#{notiTypeProvider.list}", "#{StudentDetailsDefaultviewView.notiTypes}" }, };
	private static final String[][] DECEASEDDETAILS_PROPERTY_BINDINGS = new String[][] {
			{ "#{deceasedDetails.deceasedFlag}", "#{StudentDetailsDefaultviewView.getDeceasedFlag.result.deceased_flag}" },
			{ "#{deceasedDetails.stud_crse_year_id}", "#{StudentDetailsDefaultviewView.getDeceasedFlag.result.stud_crse_year_id}" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.GetTermDates_WSC getTermDates = null;
	private static final String[][] GETTERMDATES_PROPERTY_BINDINGS = new String[][] { { "#{getTermDates.authCredentials.authenticationMethod}", "1" },
			{ "#{getTermDates.authCredentials.requiresAuth}", "true" }, { "#{getTermDates.autoRefresh}", "false" },
			{ "#{getTermDates.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getTermDates_WSD" },
			{ "#{getTermDates.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getTermDates.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getTermDates.parameters.getTermDates.stud_crse_year_id_in}", "#{StudentDetailsDefaultviewView.deceasedDetails.stud_crse_year_id}" }, };
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider termsDatesProvider = null;
	private static final String[][] TERMSDATESPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{TermsDatesProvider.rowType}", "com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.Term" },
			{ "#{TermsDatesProvider.rowVariable}", "term" }, { "#{TermsDatesProvider.array}", "#{StudentDetailsDefaultviewView.getTermDates.result.termDates.terms}" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.GetStudentIncomeInfo_WSC getStudentIncomeInfo = null;
	private static final String[][] GETSTUDENTINCOMEINFO_PROPERTY_BINDINGS = new String[][] { { "#{getStudentIncomeInfo.authCredentials.authenticationMethod}", "1" },
			{ "#{getStudentIncomeInfo.authCredentials.requiresAuth}", "true" }, { "#{getStudentIncomeInfo.autoRefresh}", "false" },
			{ "#{getStudentIncomeInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentIncomeInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentIncomeInfo.parameters.getStudentIncomeInfo.studSessionId}", "#{StudentDetailsDefaultviewView.studSessionId}" },
			{ "#{getStudentIncomeInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Income.WSD:getStudentIncomeInfo_WSD" }, };
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC getLatestStudAddress = null;
	private static final String[][] GETLATESTSTUDADDRESS_PROPERTY_BINDINGS = new String[][] {
		{"#{getLatestStudAddress.authCredentials.authenticationMethod}", "1"},
		{"#{getLatestStudAddress.authCredentials.requiresAuth}", "true"},
		{"#{getLatestStudAddress.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getLatestStudAddress_WSD"},
		{"#{getLatestStudAddress.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getLatestStudAddress.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider euSettledStatusesDDProvider = null;
	private static final String[][] EUSETTLEDSTATUSESDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{euSettledStatusesDDProvider.rowVariable}", "euSettledStatusesDD"},
		{"#{euSettledStatusesDDProvider.valueBinding}", "#{euSettledStatusesDD.value}"},
		{"#{euSettledStatusesDDProvider.labelBinding}", "#{euSettledStatusesDD.label}"},
		{"#{euSettledStatusesDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.euSettledStatusesDD}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider euResidenceTypesDDProvider = null;
	private static final String[][] EURESIDENCETYPESDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{euResidenceTypesDDProvider.rowVariable}", "euResidenceTypesDD"},
		{"#{euResidenceTypesDDProvider.valueBinding}", "#{euResidenceTypesDD.value}"},
		{"#{euResidenceTypesDDProvider.labelBinding}", "#{euResidenceTypesDD.label}"},
		{"#{euResidenceTypesDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo.result.euResidenceTypesDD}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.GetStudentDetailsMenuInfo_resStatus getStudentDetailsMenuInfo_resStatus = null;
	private static final String[][] GETSTUDENTDETAILSMENUINFO_RESSTATUS_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudentDetailsMenuInfo_resStatus.authCredentials.authenticationMethod}", "1"},
		{"#{getStudentDetailsMenuInfo_resStatus.authCredentials.requiresAuth}", "true"},
		{"#{getStudentDetailsMenuInfo_resStatus.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentDetails.WSD:getResStatus_WSD"},
		{"#{getStudentDetailsMenuInfo_resStatus.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudentDetailsMenuInfo_resStatus.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudentDetailsMenuInfo_resStatus.parameters.getStudentDetailsMenuInfo.studRefNo}", "#{StudentDetailsDefaultviewView.stud_ref_no}"},
		{"#{getStudentDetailsMenuInfo_resStatus.autoRefresh}", "false"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider residencecategoryDDProvider = null;
	private static final String[][] RESIDENCECATEGORYDDPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{residencecategoryDDProvider.rowVariable}", "residencecategoryDD"},
		{"#{residencecategoryDDProvider.valueBinding}", "#{residencecategoryDD.value}"},
		{"#{residencecategoryDDProvider.labelBinding}", "#{residencecategoryDD.label}"},
		{"#{residencecategoryDDProvider.array}", "#{StudentDetailsDefaultviewView.getStudentDetailsMenuInfo_resStatus.result.residencecategoryDD}"},
	};
	/*
	 * private static final String[][] GETCOMPLETECOURSEDETAILS_PROPERTY_BINDINGS = new String[][] {
	 * {"#{getCompleteCourseDetails.authCredentials.authenticationMethod}", "1"},
	 * {"#{getCompleteCourseDetails.authCredentials.requiresAuth}", "true"}, {"#{getCompleteCourseDetails.autoRefresh}",
	 * "false"}, {"#{getCompleteCourseDetails.endpointAddress}",
	 * "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.CourseDetails.WSD:getCompleteCourseDetails_WSD"
	 * }, {"#{getCompleteCourseDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	 * {"#{getCompleteCourseDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	 * {"#{getCompleteCourseDetails.parameters.getCompleteCourseDetails.stud_crse_year_id_in}",
	 * "#{StudentDetailsDefaultviewView.deceasedDetails.stud_crse_year_id}"}, };
	 */
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.getGetStudentDetailsMenuInfo().refresh();
			this.initialiseBeans();
			this.clearValidationMessages();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}
	
	/**
	 * This method is responsible for updating the portlets data items from the preferences, running the main student
	 * information getters service if the last request was synchronise and synchronising the student beans where
	 * appropriate.
	 */
	@Override
	protected void beforeRenderResponse() {
		
		super.beforeRenderResponse();
		this.updateVariables();
		if (this.isNotAsyncCall()) {
			this.refreshStudent();
		}
		this.syncStudent();
		this.getGetOnlineAccount().refresh();
		this.getGetDeceasedFlag().refresh();
		this.prepareDeceasedDetails();
		this.getGetStudentIncomeInfo().refresh();
		this.getGetStudentDetailsMenuInfo_resStatus().refresh();


		
	}

	public com.webmethods.caf.studentdetails.StudentDetails getStudentDetails() {
		if (studentDetails == null) {
			studentDetails = (com.webmethods.caf.studentdetails.StudentDetails) resolveExpression("#{StudentDetails}");
		}
		return studentDetails;
	}

	public java.lang.String getStud_ref_no() {

		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getStudSessionId() {

		return studSessionId;
	}

	public void setStudSessionId(java.lang.String studSessionId) {
		this.studSessionId = studSessionId;
	}

	public com.webmethods.caf.studentdetails.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.studentdetails.ClientSideError) resolveExpression("#{ClientSideError}");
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

	public com.webmethods.caf.studentdetails.SynchroniseDetails getSynchroniseDetails() {
		if (synchroniseDetails == null) {
			synchroniseDetails = (com.webmethods.caf.studentdetails.SynchroniseDetails) resolveExpression("#{SynchroniseDetails}");
		}

		resolveDataBinding(SYNCHRONISEDETAILS_PROPERTY_BINDINGS, synchroniseDetails, "synchroniseDetails", false, false);
		return synchroniseDetails;
	}

	public com.webmethods.caf.studentdetails.SuspendDetails getSuspendDetails() {
		if (suspendDetails == null) {
			suspendDetails = (com.webmethods.caf.studentdetails.SuspendDetails) resolveExpression("#{SuspendDetails}");
		}

		resolveDataBinding(SUSPENDDETAILS_PROPERTY_BINDINGS, suspendDetails, "suspendDetails", false, false);
		return suspendDetails;
	}

	public com.webmethods.caf.studentdetails.PersonalDetails getPersonalDetails() {
		if (personalDetails == null) {
			personalDetails = (com.webmethods.caf.studentdetails.PersonalDetails) resolveExpression("#{PersonalDetails}");
		}

		resolveDataBinding(PERSONALDETAILS_PROPERTY_BINDINGS, personalDetails, "personalDetails", false, false);
		return personalDetails;
	}

	public com.webmethods.caf.studentdetails.ContactDetails getContactDetails() {
		if (contactDetails == null) {
			contactDetails = (com.webmethods.caf.studentdetails.ContactDetails) resolveExpression("#{ContactDetails}");
		}

		resolveDataBinding(CONTACTDETAILS_PROPERTY_BINDINGS, contactDetails, "contactDetails", false, false);
		return contactDetails;
	}

	public com.webmethods.caf.studentdetails.BankDetails getBankDetails() {
		if (bankDetails == null) {
			bankDetails = (com.webmethods.caf.studentdetails.BankDetails) resolveExpression("#{BankDetails}");
		}

		resolveDataBinding(BANKDETAILS_PROPERTY_BINDINGS, bankDetails, "bankDetails", false, false);
		return bankDetails;
	}

	public com.webmethods.caf.studentdetails.StudentAddresses getStudentAddresses() {
		if (studentAddresses == null) {
			studentAddresses = (com.webmethods.caf.studentdetails.StudentAddresses) resolveExpression("#{StudentAddresses}");
		}

		resolveDataBinding(STUDENTADDRESSES_PROPERTY_BINDINGS, studentAddresses, "studentAddresses", false, false);
		return studentAddresses;
	}

	public com.webmethods.caf.studentdetails.AddressRequestBean getAddressRequestBean() {
		if (addressRequestBean == null) {
			addressRequestBean = (com.webmethods.caf.studentdetails.AddressRequestBean) resolveExpression("#{AddressRequestBean}");
		}

		resolveDataBinding(ADDRESSREQUESTBEAN_PROPERTY_BINDINGS, addressRequestBean, "addressRequestBean", false, false);
		return addressRequestBean;
	}

	public java.util.ArrayList<java.lang.String> getValidationMessages() {
		if (validationMessages == null) {
			validationMessages = new java.util.ArrayList<java.lang.String>();
		}

		resolveDataBinding(VALIDATIONMESSAGES_PROPERTY_BINDINGS, validationMessages, "validationMessages", false, false);
		return validationMessages;
	}

	public void setValidationMessages(java.util.ArrayList<java.lang.String> validationMessages) {
		this.validationMessages = validationMessages;
	}

	public java.lang.Boolean getIsValidationMessagesPresent() {

		return isValidationMessagesPresent;
	}

	public void setIsValidationMessagesPresent(java.lang.Boolean isValidationMessagesPresent) {
		this.isValidationMessagesPresent = isValidationMessagesPresent;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC getFirstLineAddressWrapper() {
		if (firstLineAddressWrapper == null) {
			firstLineAddressWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.firstlineaddresswrapper_wsd.FirstLineAddressWrapper_WSC) resolveExpression(
					"#{FirstLineAddressWrapper}");
		}

		resolveDataBinding(FIRSTLINEADDRESSWRAPPER_PROPERTY_BINDINGS, firstLineAddressWrapper, "firstLineAddressWrapper", false, false);
		return firstLineAddressWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC getAddressLookupWrapper() {
		if (addressLookupWrapper == null) {
			addressLookupWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.addresslookupwrapper_wsd.AddressLookupWrapper_WSC) resolveExpression(
					"#{AddressLookupWrapper}");
		}

		resolveDataBinding(ADDRESSLOOKUPWRAPPER_PROPERTY_BINDINGS, addressLookupWrapper, "addressLookupWrapper", false, false);
		return addressLookupWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.Std_WSC getGetCompleteStudentDetails() {
		if (getCompleteStudentDetails == null) {
			getCompleteStudentDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.Std_WSC) resolveExpression(
					"#{GetCompleteStudentDetails}");
		}

		resolveDataBinding(GETCOMPLETESTUDENTDETAILS_PROPERTY_BINDINGS, getCompleteStudentDetails, "getCompleteStudentDetails", false, false);
		return getCompleteStudentDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.MenuWSC getGetStudentDetailsMenuInfo() {
		if (getStudentDetailsMenuInfo == null) {
			getStudentDetailsMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getstudentdetailsmenuinfo_wsd.MenuWSC) resolveExpression(
					"#{GetStudentDetailsMenuInfo}");
		}

		resolveDataBinding(GETSTUDENTDETAILSMENUINFO_PROPERTY_BINDINGS, getStudentDetailsMenuInfo, "getStudentDetailsMenuInfo", false, false);
		return getStudentDetailsMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.PerDets_WSC getValidatePersonalDetails() {
		if (validatePersonalDetails == null) {
			validatePersonalDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.PerDets_WSC) resolveExpression(
					"#{ValidatePersonalDetails}");
		}

		resolveDataBinding(VALIDATEPERSONALDETAILS_PROPERTY_BINDINGS, validatePersonalDetails, "validatePersonalDetails", false, false);
		return validatePersonalDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatecontactdetails_wsd.VContDets_WSC getValidateContactDetails() {
		if (validateContactDetails == null) {
			validateContactDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatecontactdetails_wsd.VContDets_WSC) resolveExpression(
					"#{ValidateContactDetails}");
		}

		resolveDataBinding(VALIDATECONTACTDETAILS_PROPERTY_BINDINGS, validateContactDetails, "validateContactDetails", false, false);
		return validateContactDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatebankdetails_wsd.ValidBankDets_WSC getValidateBankDetails() {
		if (validateBankDetails == null) {
			validateBankDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatebankdetails_wsd.ValidBankDets_WSC) resolveExpression(
					"#{ValidateBankDetails}");
		}

		resolveDataBinding(VALIDATEBANKDETAILS_PROPERTY_BINDINGS, validateBankDetails, "validateBankDetails", false, false);
		return validateBankDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.ValidHomeAddr_WSC getValidateHomeAddress() {
		if (validateHomeAddress == null) {
			validateHomeAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.ValidHomeAddr_WSC) resolveExpression(
					"#{ValidateHomeAddress}");
		}

		resolveDataBinding(VALIDATEHOMEADDRESS_PROPERTY_BINDINGS, validateHomeAddress, "validateHomeAddress", false, false);
		return validateHomeAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.ValidTermAddr_WSC getValidateTermAddress() {
		if (validateTermAddress == null) {
			validateTermAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.ValidTermAddr_WSC) resolveExpression(
					"#{ValidateTermAddress}");
		}

		resolveDataBinding(VALIDATETERMADDRESS_PROPERTY_BINDINGS, validateTermAddress, "validateTermAddress", false, false);
		return validateTermAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.SetPersonalDets_WSC getSetPersonalDetails() {
		if (setPersonalDetails == null) {
			setPersonalDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.SetPersonalDets_WSC) resolveExpression(
					"#{SetPersonalDetails}");
		}

		resolveDataBinding(SETPERSONALDETAILS_PROPERTY_BINDINGS, setPersonalDetails, "setPersonalDetails", false, false);
		return setPersonalDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.SetContactDetails_WSC getSetContactDetails() {
		if (setContactDetails == null) {
			setContactDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.SetContactDetails_WSC) resolveExpression(
					"#{SetContactDetails}");
		}

		resolveDataBinding(SETCONTACTDETAILS_PROPERTY_BINDINGS, setContactDetails, "setContactDetails", false, false);
		return setContactDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setbankdetails_wsd.SetBankDetails_WSC getSetBankDetails() {
		if (setBankDetails == null) {
			setBankDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setbankdetails_wsd.SetBankDetails_WSC) resolveExpression("#{SetBankDetails}");
		}

		resolveDataBinding(SETBANKDETAILS_PROPERTY_BINDINGS, setBankDetails, "setBankDetails", false, false);
		return setBankDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.clearbankdetails_wsd.ClearBankDetails_WSC getClearBankDetails() {
		if (clearBankDetails == null) {
			clearBankDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.clearbankdetails_wsd.ClearBankDetails_WSC) resolveExpression(
					"#{ClearBankDetails}");
		}

		resolveDataBinding(CLEARBANKDETAILS_PROPERTY_BINDINGS, clearBankDetails, "clearBankDetails", false, false);
		return clearBankDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.sethomeaddress_wsd.SetHomeAddress_WSC getSetHomeAddress() {
		if (setHomeAddress == null) {
			setHomeAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.sethomeaddress_wsd.SetHomeAddress_WSC) resolveExpression("#{SetHomeAddress}");
		}

		resolveDataBinding(SETHOMEADDRESS_PROPERTY_BINDINGS, setHomeAddress, "setHomeAddress", false, false);
		return setHomeAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserthomeaddress_wsd.InsertHomeAddress_WSC getInsertHomeAddress() {
		if (insertHomeAddress == null) {
			insertHomeAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserthomeaddress_wsd.InsertHomeAddress_WSC) resolveExpression(
					"#{InsertHomeAddress}");
		}

		resolveDataBinding(INSERTHOMEADDRESS_PROPERTY_BINDINGS, insertHomeAddress, "insertHomeAddress", false, false);
		return insertHomeAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.settermaddress_wsd.SetTermAddress_WSC getSetTermAddress() {
		if (setTermAddress == null) {
			setTermAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.settermaddress_wsd.SetTermAddress_WSC) resolveExpression("#{SetTermAddress}");
		}

		resolveDataBinding(SETTERMADDRESS_PROPERTY_BINDINGS, setTermAddress, "setTermAddress", false, false);
		return setTermAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserttermaddress_wsd.InsertTermAddress_WSC getInsertTermAddress() {
		if (insertTermAddress == null) {
			insertTermAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserttermaddress_wsd.InsertTermAddress_WSC) resolveExpression(
					"#{InsertTermAddress}");
		}

		resolveDataBinding(INSERTTERMADDRESS_PROPERTY_BINDINGS, insertTermAddress, "insertTermAddress", false, false);
		return insertTermAddress;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setsuspend_wsd.SetSuspend_WSC getSetSuspend() {
		if (setSuspend == null) {
			setSuspend = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setsuspend_wsd.SetSuspend_WSC) resolveExpression("#{SetSuspend}");
		}

		resolveDataBinding(SETSUSPEND_PROPERTY_BINDINGS, setSuspend, "setSuspend", false, false);
		return setSuspend;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidentialPremisesProvider() {
		if (residentialPremisesProvider == null) {
			residentialPremisesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{ResidentialPremisesProvider}");
		}

		resolveDataBinding(RESIDENTIALPREMISESPROVIDER_PROPERTY_BINDINGS, residentialPremisesProvider, "residentialPremisesProvider", false, false);
		return residentialPremisesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDuplicateBankDDProvider() {
		if (duplicateBankDDProvider == null) {
			duplicateBankDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DuplicateBankDDProvider}");
		}

		resolveDataBinding(DUPLICATEBANKDDPROVIDER_PROPERTY_BINDINGS, duplicateBankDDProvider, "duplicateBankDDProvider", false, false);
		return duplicateBankDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidenceTypeDDProvider() {
		if (residenceTypeDDProvider == null) {
			residenceTypeDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{ResidenceTypeDDProvider}");
		}

		resolveDataBinding(RESIDENCETYPEDDPROVIDER_PROPERTY_BINDINGS, residenceTypeDDProvider, "residenceTypeDDProvider", false, false);
		return residenceTypeDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidenceDDProvider() {
		if (residenceDDProvider == null) {
			residenceDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{ResidenceDDProvider}");
		}

		resolveDataBinding(RESIDENCEDDPROVIDER_PROPERTY_BINDINGS, residenceDDProvider, "residenceDDProvider", false, false);
		return residenceDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getNationalityDDProvider() {
		if (nationalityDDProvider == null) {
			nationalityDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{NationalityDDProvider}");
		}

		resolveDataBinding(NATIONALITYDDPROVIDER_PROPERTY_BINDINGS, nationalityDDProvider, "nationalityDDProvider", false, false);
		return nationalityDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getMaritalStatusDDProvider() {
		if (maritalStatusDDProvider == null) {
			maritalStatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{MaritalStatusDDProvider}");
		}

		resolveDataBinding(MARITALSTATUSDDPROVIDER_PROPERTY_BINDINGS, maritalStatusDDProvider, "maritalStatusDDProvider", false, false);
		return maritalStatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getLocationDDProvider() {
		if (locationDDProvider == null) {
			locationDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{LocationDDProvider}");
		}

		resolveDataBinding(LOCATIONDDPROVIDER_PROPERTY_BINDINGS, locationDDProvider, "locationDDProvider", false, false);
		return locationDDProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getValidationMessagesProvider() {
		if (validationMessagesProvider == null) {
			validationMessagesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{ValidationMessagesProvider}");
		}

		resolveDataBinding(VALIDATIONMESSAGESPROVIDER_PROPERTY_BINDINGS, validationMessagesProvider, "validationMessagesProvider", false, false);
		return validationMessagesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getNotiTypeProvider() {
		if (notiTypeProvider == null) {
			notiTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{NotiTypeProvider}");
		}

		resolveDataBinding(NOTITYPEPROVIDER_PROPERTY_BINDINGS, notiTypeProvider, "notiTypeProvider", false, false);
		return notiTypeProvider;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.GetTermDates_WSC getGetTermDates() {
		if (getTermDates == null) {
			getTermDates = (com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.GetTermDates_WSC) resolveExpression("#{GetTermDates}");
		}

		resolveDataBinding(GETTERMDATES_PROPERTY_BINDINGS, getTermDates, "getTermDates", false, false);
		return getTermDates;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getTermsDatesProvider() {
		if (termsDatesProvider == null) {
			termsDatesProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{TermsDatesProvider}");
		}

		resolveDataBinding(TERMSDATESPROVIDER_PROPERTY_BINDINGS, termsDatesProvider, "termsDatesProvider", false, false);
		return termsDatesProvider;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.GetStudentIncomeInfo_WSC getGetStudentIncomeInfo() {
		if (getStudentIncomeInfo == null) {
			getStudentIncomeInfo = (com.webmethods.caf.wsclient.steps_ui_student.income.wsd.getstudentincomeinfo_wsd.GetStudentIncomeInfo_WSC) resolveExpression(
					"#{GetStudentIncomeInfo}");
		}

		resolveDataBinding(GETSTUDENTINCOMEINFO_PROPERTY_BINDINGS, getStudentIncomeInfo, "getStudentIncomeInfo", false, false);
		return getStudentIncomeInfo;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.GetOnlineAccount_WSC getGetOnlineAccount() {
		if (getOnlineAccount == null) {
			getOnlineAccount = (com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getonilneaccount_wsd.GetOnlineAccount_WSC) resolveExpression("#{GetOnlineAccount}");
		}

		resolveDataBinding(GETONLINEACCOUNT_PROPERTY_BINDINGS, getOnlineAccount, "getOnlineAccount", false, false);
		return getOnlineAccount;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC getGetDeceasedFlag() {
		if (getDeceasedFlag == null) {
			getDeceasedFlag = (com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.getdeceasedflag_wsd.GetDeceasedFlag_WSC) resolveExpression("#{GetDeceasedFlag}");
		}

		resolveDataBinding(GETDECEASEDFLAG_PROPERTY_BINDINGS, getDeceasedFlag, "getDeceasedFlag", false, false);
		return getDeceasedFlag;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.setdeceasedflag_wsd.SetDeceasedFlag_WSC getSetDeceasedFlag() {
		if (setDeceasedFlag == null) {
			setDeceasedFlag = (com.webmethods.caf.wsclient.steps_ui_student.studentdetails.wsd.setdeceasedflag_wsd.SetDeceasedFlag_WSC) resolveExpression("#{SetDeceasedFlag}");
		}

		resolveDataBinding(SETDECEASEDFLAG_PROPERTY_BINDINGS, setDeceasedFlag, "setDeceasedFlag", false, false);
		return setDeceasedFlag;
	}

	public com.webmethods.caf.DeceasedDetails getDeceasedDetails() {
		if (deceasedDetails == null) {
			deceasedDetails = (com.webmethods.caf.DeceasedDetails) resolveExpression("#{DeceasedDetails}");
		}

		resolveDataBinding(DECEASEDDETAILS_PROPERTY_BINDINGS, deceasedDetails, "deceasedDetails", false, false);
		return deceasedDetails;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC getGetLatestStudAddress()  {
		if (getLatestStudAddress == null) {
		    getLatestStudAddress = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getlateststudaddress_wsd.GetLatestStudAddress_WSC)resolveExpression("#{GetLatestStudAddress}");
		}
	
	    resolveDataBinding(GETLATESTSTUDADDRESS_PROPERTY_BINDINGS, getLatestStudAddress, "getLatestStudAddress", false, false);
		return getLatestStudAddress;
	}

	/**
	 * Action method This method creates a client side error with data in the ClientSideError managed bean
	 * 
	 * @return null
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	/**
	 * Action method This method will return a list of premises at a selected postcode for use with the address finder
	 * functionality
	 * 
	 * @return null
	 */
	public String fetchFirstLineAddress() {
		this.getAddressLookupWrapper().refresh();
		this.getAddressRequestBean().setPostCode(this.getAddressRequestBean().getNewAddressRequest().getNewAddress().getPostCode());
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(this.getAddressRequestBean().getPostCode());
		this.getFirstLineAddressWrapper().getParameters().getFirstLineAddressWrapperInput().setPostCode(this.getAddressRequestBean().getPostCode());

		this.getFirstLineAddressWrapper().refresh();

		return null;
	}

	/**
	 * Action method This method will return full address of a premises at a selected postcode for use with the address
	 * finder functionality
	 * 
	 * @return null
	 */
	public String fetchCompleteAddress() {
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPostCode(this.getAddressRequestBean().getPostCode());
		this.getAddressLookupWrapper().getParameters().getAddressLookupWrapper().setPremise(this.getAddressRequestBean().getPremise());
		this.getAddressLookupWrapper().refresh();

		this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setHouseNameNo(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine1());
		this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL1(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine2());
		this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL2(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine3());
		this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL3(this.getAddressLookupWrapper().getResult().getAddress().getAddressLine4());
		this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL4("");

		return null;
	}

	/**
	 * Action method This method is responsible for updating the SusendDetails data to the update service and invoking
	 * it..
	 */
	public String confirmSuspendGrass() {
		this.updateSetSuspend();
		this.getSetSuspend().refresh();
		this.refreshStudent();

		return null;
	}

	/**
	 * Action method. This method is responsible for updating the PersonalDetails and ContactDetails data to the setter
	 * services and invoking them.
	 */
	public String updateStudentDetails() {
		this.getValidationMessages().clear();
		this.setIsValidationMessagesPresent(false);
		this.updatePersonalDetails();
		this.updateContactDetails();
		this.refreshStudent();

		return null;
	}

	/**
	 * Action method. This method is responsible for validating and updating the BankDetails data to the setter service
	 * and invoking them
	 */
	public String updateBankDetails() {
		this.setIsValidationMessagesPresent(false);
		this.updateValidateBank();
		if ("".equals(this.getBankDetails().getAccountNumber()) && "".equals(this.getBankDetails().getSortCode())) {
			// Defect 186 StepsDefects - blank details do nothing - error message raised in javascript
		} else {
			this.getValidateBankDetails().refresh();

			if (this.getValidateBankDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {

				if (this.getValidateBankDetails().getResult().isIsValid()) {
					this.updateSetBankDetails();
					this.getSetBankDetails().refresh();
					if (this.getSetBankDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
						this.getSynchroniseDetails().setBankDetails(true);
					} else {
						this.getSynchroniseDetails().setBankDetails(false);
					}
				} else {
					this.setIsValidationMessagesPresent(true);
					for (String message : this.getValidateBankDetails().getResult().getValidationMessages()) {
						this.getValidationMessages().add(message);
					}
					this.getSynchroniseDetails().setBankDetails(false);
				}
			} else {
				this.getSynchroniseDetails().setBankDetails(false);
			}
			// this.refreshStudent();
		}
		this.refreshStudent();
		return null;
	}

	/**
	 * Action method. This method is responsible for clearing the current bank details from the managed bean and
	 * invoking the ClearBankDetails service.
	 */
	public String clearBankDets() {
		this.clearValidationMessages();
		this.getBankDetails().clearBankDetails();
		this.getClearBankDetails().refresh();
		this.refreshStudent();

		return null;
	}

	/**
	 * Action method. This method is responsible for initialising the managed beans and data for the Add New Address
	 * modal dialog.
	 */
	public String requestNewAddress() {
		this.getAddressRequestBean().release();
		String whichAddress = this.getWhichAddress();
		if (whichAddress.equalsIgnoreCase("HOME")) {
			this.getAddressRequestBean().setAddressPanel("Home");
		} else if (whichAddress.equalsIgnoreCase("TERM")) {
			this.getAddressRequestBean().setAddressPanel("Term");
		} else {
			this.createMessage("Student Details", "error", "Cannot determine which address you are updating");
		}

		return null;
	}

	/**
	 * Action method. This method is responsible for validating and updating the Home and Term address data for new
	 * addresses.
	 */
	public String addNewAddress() {
		this.getAddressRequestBean().getAddressTransaction().setTransactionType("INSERT");
		String whichAddress = this.getAddressRequestBean().getAddressPanel();
		String addressNumber = null;
		HomeAddress newHomeAddress = new HomeAddress();
		TermAddress newTermAddress = new TermAddress();
		this.initialiseAddressTransaction();
		this.processAddressTransaction(whichAddress, addressNumber, newHomeAddress, newTermAddress);
		return null;
	}

	/**
	 * Action method. This method is responsible for validating and updating amended details on to particular Home and
	 * Term addresses.
	 */
	public String updateAddress() {
		this.getAddressRequestBean().getAddressTransaction().setTransactionType("UPDATE");
		String whichAddress = this.getWhichAddress();
		String addressNumber = this.getAddressNumber();
		HomeAddress newHomeAddress;
		TermAddress newTermAddress;
		if (whichAddress.equalsIgnoreCase("HOME")) {
			newHomeAddress = this.getStudentAddresses().getHomeAddresses().get(Integer.parseInt(addressNumber));
			newTermAddress = new TermAddress();
		} else { // if (whichAddress.equalsIgnoreCase("TERM"))
			newHomeAddress = new HomeAddress();
			newTermAddress = this.getStudentAddresses().getTermAddresses().get(Integer.parseInt(addressNumber));
		}
		this.getAddressRequestBean().setAddressPanel(whichAddress);
		this.initialiseAddressTransaction();
		this.processAddressTransaction(whichAddress, addressNumber, newHomeAddress, newTermAddress);
		return null;
	}

	/**
	 * Action method. This method is responsible for clearing any validation messages held from the last action
	 * tranaction.
	 */
	public String clearValidationMessages() {
		this.getValidationMessages().clear();
		this.setIsValidationMessagesPresent(false);
		this.getSynchroniseDetails().release();
		return null;
	}



	private void prepareDeceasedDetails() {
		this.prepareNotiTypesList();
		this.getDeceasedDetails().setDateofdeath(this.getGetDeceasedFlag().getResult().getWithdraw_date_out());
		this.getDeceasedDetails().setStud_crse_year_id(this.getGetDeceasedFlag().getResult().getStud_crse_year_id());

		this.getGetTermDates().refresh();
	}

	private void prepareNotiTypesList() {

		this.getNotiTypes().clear();
		this.getNotiTypes().add(new String[] { "", "Please Select" });
		this.getNotiTypes().add(new String[] { "Family/Friends", "Family/Friends" });
		this.getNotiTypes().add(new String[] { "HEI", "HEI" });
		this.getNotiTypes().add(new String[] { "Media/Press", "Media/Press" });

	}

	/**
	 * This method is responsible for resetting the shared messaging data and clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
		this.resetServiceErrors();

	}

	/**
	 * This method is responsible for moving the PersonalDetails data between the set and validate services, invoking
	 * them and synchronising the PersonalDetails managed bean where appropriate.
	 */
	private void updatePersonalDetails() {
		this.updateValidatePersonal();

		this.getValidatePersonalDetails().refresh();
		if (this.getValidatePersonalDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidatePersonalDetails().getResult().isIsValid()) {
				this.updateSetPersonalDetails();
				this.getSetPersonalDetails().refresh();
				if (this.getSetPersonalDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.getSynchroniseDetails().setPersonalDetails(true);
				} else {
					this.getSynchroniseDetails().setPersonalDetails(false);
				}
			} else {
				this.setIsValidationMessagesPresent(true);
				for (String message : this.getValidatePersonalDetails().getResult().getValidationMessages()) {
					this.getValidationMessages().add(message);
				}
				this.getSynchroniseDetails().setPersonalDetails(false);
			}
		} else {
			this.getSynchroniseDetails().setPersonalDetails(false);
		}
	}

	/**
	 * This method is responsible for moving the ContactDetails data between the set and validate services, invoking
	 * them and synchronising the ContactDetails managed bean where appropriate.
	 */
	private void updateContactDetails() {
		this.updateValidateContact();
		this.getValidateContactDetails().refresh();
		if (this.getValidateContactDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
			if (this.getValidateContactDetails().getResult().isIsValid()) {
				this.updateSetContactDetails();
				this.getSetContactDetails().refresh();
				if (this.getSetContactDetails().getResult().getError_boolean().equalsIgnoreCase("false")) {
					this.getSynchroniseDetails().setContactDetails(true);
				} else {
					this.getSynchroniseDetails().setContactDetails(false);
				}
			} else {
				this.setIsValidationMessagesPresent(true);
				for (String message : this.getValidateContactDetails().getResult().getValidationMessages()) {
					this.getValidationMessages().add(message);
				}
				this.getSynchroniseDetails().setContactDetails(false);
			}
		} else {
			this.getSynchroniseDetails().setContactDetails(false);
		}
	}

	/**
	 * This method is responsible for resetting the managed beans involved in an address transaction.
	 */
	private void initialiseAddressTransaction() {
		this.getSynchroniseDetails().setHomeAddress(true);
		this.getSynchroniseDetails().setTermAddress(true);
		this.getAddressRequestBean().setIsValid(false);
		this.setIsValidationMessagesPresent(false);
	}

	/**
	 * This method is responsible for moving the Address data (Home and Term) between the set and validate services,
	 * invoking them and synchronising the Address managed bean where appropriate.
	 * 
	 * @param whichAddress
	 * @param addressNumber
	 * @param newHomeAddress
	 * @param newTermAddress
	 */
	private void processAddressTransaction(String whichAddress, String addressNumber, HomeAddress newHomeAddress, TermAddress newTermAddress) {
		if (whichAddress.equalsIgnoreCase("HOME") || whichAddress.equalsIgnoreCase("TERM")) {
			this.validateAddress(newHomeAddress, newTermAddress, whichAddress);
			if (!this.getAddressRequestBean().getAddressTransaction().getHasValidationErrored()) {
				if (this.getAddressRequestBean().getAddressTransaction().getIsNewAddressValid()) {
					this.performAddressTransaction(whichAddress, addressNumber, newHomeAddress, newTermAddress);
				} else {
					this.updateValidationMessagesForAddress();
				}
			} else {
				if (whichAddress.equalsIgnoreCase("HOME")) {
					this.getSynchroniseDetails().setHomeAddress(false);
				} else { // whichAddress.equalsIgnoreCase("TERM")
					this.getSynchroniseDetails().setTermAddress(false);
				}
			}
			this.refreshStudent();
		} else {
			this.createMessage("Student Details", "error", "Cannot determine which address you are updating");
		}
	}

	/**
	 * This method is responsible for performing the chosen transaction on the address data.
	 * 
	 * @param whichAddress
	 * @param addressNumber
	 * @param newHomeAddress
	 * @param newTermAddress
	 */
	private void performAddressTransaction(String whichAddress, String addressNumber, HomeAddress newHomeAddress, TermAddress newTermAddress) {
		if (this.getAddressRequestBean().getAddressTransaction().getTransactionType().equalsIgnoreCase("INSERT")) {
			if (whichAddress.equalsIgnoreCase("HOME")) {
				this.insertHomeAddress(newHomeAddress);
			} else { // whichAddress.equalsIgnoreCase("TERM")
				this.insertTermAddress(newTermAddress);
			}
		} else { // if
					// (this.getAddressRequestBean().getAddressTransaction().getTransactionType().equalsIgnoreCase("UPDATE"))
			if (whichAddress.equalsIgnoreCase("HOME")) {
				this.updateHomeAddress(addressNumber);
			} else { // whichAddress.equalsIgnoreCase("TERM")
				this.updateTermAddress(addressNumber);
			}
		}
		this.getAddressRequestBean().setIsValid(true);
		this.setIsValidationMessagesPresent(false);
	}

	/**
	 * This method is responsible for moving the Address data to the appropriate validation service and invo0king it..
	 * 
	 * @param newHomeAddress
	 * @param newTermAddress
	 * @param whichAddress
	 */
	private void validateAddress(HomeAddress newHomeAddress, TermAddress newTermAddress, String whichAddress) {
		this.getAddressRequestBean().getAddressTransaction().setIsNewAddressValid(true);
		this.getAddressRequestBean().getAddressTransaction().setHasValidationErrored(false);
		if (whichAddress.equalsIgnoreCase("HOME")) {
			this.validateHomeAddress(newHomeAddress);
			this.getAddressRequestBean().getAddressTransaction().setIsNewAddressValid(this.getValidateHomeAddress().getResult().isIsValid());
			this.getAddressRequestBean().getAddressTransaction().setHasValidationErrored(this.getValidateHomeAddress().getResult().getError_boolean().equalsIgnoreCase("true"));
		} else if (whichAddress.equalsIgnoreCase("TERM")) {
			this.validateTermAddress(newTermAddress);
			this.getAddressRequestBean().getAddressTransaction().setIsNewAddressValid(this.getValidateTermAddress().getResult().isIsValid());
			this.getAddressRequestBean().getAddressTransaction().setHasValidationErrored(this.getValidateTermAddress().getResult().getError_boolean().equalsIgnoreCase("true"));
		}
	}

	/**
	 * This method is responsible for invoking the validateHomeAddress service and updating the AddressTransaction bean
	 * with the results.
	 * 
	 * @param newHomeAddress
	 */
	private void validateHomeAddress(HomeAddress newHomeAddress) {
		if (this.getAddressRequestBean().getAddressTransaction().getTransactionType().equalsIgnoreCase("INSERT")) {
			newHomeAddress.setOutsideUK(this.getAddressRequestBean().getNewAddressRequest().getOutUK());
			newHomeAddress.setHomeAddressDetails(this.getAddressRequestBean().getNewAddressRequest().getNewAddress());
		}
		this.updateValidateHomeAddress(newHomeAddress);
		this.getValidateHomeAddress().refresh();
	}

	/**
	 * This method is responsible for invoking the validateTermAddress service and updating the AddressTransaction bean
	 * with the results.
	 * 
	 * @param newTermAddress
	 */
	private void validateTermAddress(TermAddress newTermAddress) {
		if (this.getAddressRequestBean().getAddressTransaction().getTransactionType().equalsIgnoreCase("INSERT")) {
			newTermAddress.setLocation(this.getAddressRequestBean().getNewAddressRequest().getLocation());
			newTermAddress.setTermAddressDetails(this.getAddressRequestBean().getNewAddressRequest().getNewAddress());
		}
		this.updateValidateTermAddress(newTermAddress);
		this.getValidateTermAddress().refresh();
	}

	/**
	 * This method is responsible for updating any generated validation messages to the common validationMessages String
	 * list and setting the isValidationMessages flag appropriately.
	 */
	private void updateValidationMessagesForAddress() {
		String[] newValidationMessages;
		this.getAddressRequestBean().setIsValid(false);
		if (this.getAddressRequestBean().getAddressPanel().equalsIgnoreCase("HOME")) {
			newValidationMessages = this.getValidateHomeAddress().getResult().getValidationMessages();
			this.getSynchroniseDetails().setHomeAddress(false);
		} else { // this.getAddressRequestBean().getAddressPanel().equalsIgnoreCase("TERM")
			newValidationMessages = this.getValidateTermAddress().getResult().getValidationMessages();
			this.getSynchroniseDetails().setTermAddress(false);
		}

		this.setIsValidationMessagesPresent(true);
		for (String message : newValidationMessages) {
			this.getValidationMessages().add(message);
		}
	}

	/**
	 * This method is responsible for invoking the setHomeAddress service and marking the synchronise flag to false.
	 * 
	 * @param addressNumber
	 */
	private void updateHomeAddress(String addressNumber) {
		this.updateSetHomeAddress(this.getStudentAddresses().getHomeAddresses().get(Integer.parseInt(addressNumber)), Integer.parseInt(addressNumber));
		this.getSetHomeAddress().refresh();
		if (this.getSetHomeAddress().getResult().getError_boolean().equalsIgnoreCase("true")) {
			this.getSynchroniseDetails().setHomeAddress(false);
		}
	}

	/**
	 * This method is responsible for invoking the insertHomeAddress service and marking the synchronise flag to false.
	 * 
	 * @param newHomeAddress
	 */
	private void insertHomeAddress(HomeAddress newHomeAddress) {
		this.updateInsertHomeAddress(newHomeAddress);
		this.getInsertHomeAddress().refresh();
		if (this.getInsertHomeAddress().getResult().getError_boolean().equalsIgnoreCase("true")) {
			this.getSynchroniseDetails().setHomeAddress(false);
		} else {
			this.getAddressRequestBean().setIsValid(true);
			this.getAddressRequestBean().getNewAddressRequest().setIsApplied(true);
			this.getSynchroniseDetails().setHomeAddress(true);
		}
	}

	/**
	 * This method is responsible for invoking the setTermAddress service and marking the synchronise flag to false.
	 * 
	 * @param addressNumber
	 */
	private void updateTermAddress(String addressNumber) {
		this.updateSetTermAddress(this.getStudentAddresses().getTermAddresses().get(Integer.parseInt(addressNumber)), Integer.parseInt(addressNumber));
		this.getSetTermAddress().refresh();
		if (this.getSetTermAddress().getResult().getError_boolean().equalsIgnoreCase("true")) {
			this.getSynchroniseDetails().setTermAddress(false);
		}
	}

	/**
	 * This method is responsible for invoking the insertTermAddress service and marking the synchronise flag to false.
	 * 
	 * @param newTermAddress
	 */
	private void insertTermAddress(TermAddress newTermAddress) {
		this.updateInsertTermAddress(newTermAddress);
		this.getInsertTermAddress().refresh();
		if (this.getInsertTermAddress().getResult().getError_boolean().equalsIgnoreCase("true")) {
			this.getSynchroniseDetails().setTermAddress(false);
		} else {
			this.getAddressRequestBean().setIsValid(true);
			this.getAddressRequestBean().getNewAddressRequest().setIsApplied(true);
			this.getSynchroniseDetails().setTermAddress(true);
		}
	}

	/**
	 * This method is responsible for copying data from the PersonalDetails managed bean to the validate service
	 * parameters.
	 */
	private void updateValidatePersonal() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatepersonaldetails_wsd.PersonalDetails personalDetails = this.getValidatePersonalDetails()
				.getParameters().getValidatePersonalDetails().getPersonal();
		personalDetails.setNino(this.getPersonalDetails().getNino());
		personalDetails.setResidenceStatus(this.getPersonalDetails().getResidenceStatus());
		personalDetails.setTitle(this.getPersonalDetails().getTitle());
		personalDetails.setInitial(this.getPersonalDetails().getInitial());
		personalDetails.setForenames(this.getPersonalDetails().getForename());
		personalDetails.setSurname(this.getPersonalDetails().getSurname());
		personalDetails.setBirthForenames(this.getPersonalDetails().getBirthForename());
		personalDetails.setBirthSurname(this.getPersonalDetails().getBirthSurname());
		personalDetails.setDob(this.getPersonalDetails().getDob());
		personalDetails.setSex(this.getPersonalDetails().getSex());
		personalDetails.setMaritalStatus(this.getPersonalDetails().getMaritalStatus());
		personalDetails.setMarriageDate(this.getPersonalDetails().getMarriageDate());
		personalDetails.setCountryOfBirth(this.getPersonalDetails().getCountryOfBirth());
		personalDetails.setCountryOfResidence(this.getPersonalDetails().getCountryOfResidence());
		personalDetails.setNationality(this.getPersonalDetails().getNationality());
		personalDetails.setBirthDistrict(this.getPersonalDetails().getBirthDistrict());
		personalDetails.setEUFlag(this.getPersonalDetails().getIsEUStudent());
		personalDetails.setBirthCertificateChecked(this.getPersonalDetails().getBirthCertificateChecked());
		personalDetails.setPlusOneUsed(this.getPersonalDetails().getPlusOneUsed());
		personalDetails.setCareExpRepeat(this.getPersonalDetails().getCareExpRepeat());
		personalDetails.setDualNationality(this.getPersonalDetails().getDualNationality());
	    personalDetails.setComplexResidency(this.getPersonalDetails().getComplexResidency());
	    personalDetails.setEu_settled_status_confirmed(this.getPersonalDetails().getEuSettledStatusConfirmed());
	    personalDetails.setEu_settled_status(this.getPersonalDetails().getEuSettledStatus());
	    personalDetails.setGraduateApprentice(this.getPersonalDetails().getGaStudent());
	    personalDetails.setEu_residence_type(this.getPersonalDetails().getEuResidenceType());
	}

	/**
	 * This method is responsible for copying data from the ContactDetails managed bean to the validate service
	 * parameters.
	 */
	private void updateValidateContact() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatecontactdetails_wsd.ContactDetails contactDetails = this.getValidateContactDetails()
				.getParameters().getValidateContactDetails().getContact();
		contactDetails.setMobileNumber(this.getContactDetails().getMobileNumber());
		contactDetails.setEmail(this.getContactDetails().getEmailAddress());
		contactDetails.setCorrespondenceSLC(this.getContactDetails().getCorrespondenceSLC());
	}

	/**
	 * This method is responsible for copying data from the BankDetails managed bean to the validate service parameters.
	 */
	private void updateValidateBank() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatebankdetails_wsd.BankDetails bankDetails = this.getValidateBankDetails().getParameters()
				.getValidateBankDetails().getBank();
		bankDetails.setAccountNumber(this.getBankDetails().getAccountNumber());
		bankDetails.setSortCode(this.getBankDetails().getSortCode());
		bankDetails.setDuplicatebankDetails(this.getBankDetails().getDuplicateBankDetails());
		bankDetails.setDuplicateReason(this.getBankDetails().getDuplicateReason());
	}

	/**
	 * This method is responsible for copying data from the HomeAddress managed bean to the validate service parameters.
	 * 
	 * @param studHomeAddress
	 */
	private void updateValidateHomeAddress(HomeAddress studHomeAddress) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatehomeaddress_wsd.HomeAddress homeAddress = this.getValidateHomeAddress().getParameters()
				.getValidateHomeAddress().getHome();
		homeAddress.setOutsideUK(studHomeAddress.getOutsideUK());
		homeAddress.getHomeAddrDetails().setStartDate(studHomeAddress.getHomeAddressDetails().getStartDate());
		homeAddress.getHomeAddrDetails().setEndDate(studHomeAddress.getHomeAddressDetails().getEndDate());
		homeAddress.getHomeAddrDetails().setHouseNameNo(studHomeAddress.getHomeAddressDetails().getHouseNameNo());
		homeAddress.getHomeAddrDetails().setAddrL1(studHomeAddress.getHomeAddressDetails().getAddrL1());
		homeAddress.getHomeAddrDetails().setAddrL2(studHomeAddress.getHomeAddressDetails().getAddrL2());
		homeAddress.getHomeAddrDetails().setAddrL3(studHomeAddress.getHomeAddressDetails().getAddrL3());
		homeAddress.getHomeAddrDetails().setAddrL4(studHomeAddress.getHomeAddressDetails().getAddrL4());
		homeAddress.getHomeAddrDetails().setPostcode(studHomeAddress.getHomeAddressDetails().getPostCode());
		homeAddress.getHomeAddrDetails().setTelephoneNumber(studHomeAddress.getHomeAddressDetails().getTelephoneNumber());
	}

	/**
	 * This method is responsible for copying data from the termAddress managed bean to the validate service parameters.
	 * 
	 * @param studTermAddress
	 */
	private void updateValidateTermAddress(TermAddress studTermAddress) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.validatetermaddress_wsd.TermAddress termAddress = this.getValidateTermAddress().getParameters()
				.getValidateTermAddress().getTerm();
		termAddress.setLocation(studTermAddress.getLocation());
		termAddress.getTermAddrDetails().setStartDate(studTermAddress.getTermAddressDetails().getStartDate());
		termAddress.getTermAddrDetails().setEndDate(studTermAddress.getTermAddressDetails().getEndDate());
		termAddress.getTermAddrDetails().setHouseNameNo(studTermAddress.getTermAddressDetails().getHouseNameNo());
		termAddress.getTermAddrDetails().setAddrL1(studTermAddress.getTermAddressDetails().getAddrL1());
		termAddress.getTermAddrDetails().setAddrL2(studTermAddress.getTermAddressDetails().getAddrL2());
		termAddress.getTermAddrDetails().setAddrL3(studTermAddress.getTermAddressDetails().getAddrL3());
		termAddress.getTermAddrDetails().setAddrL4(studTermAddress.getTermAddressDetails().getAddrL4());
		termAddress.getTermAddrDetails().setPostcode(studTermAddress.getTermAddressDetails().getPostCode());
		termAddress.getTermAddrDetails().setTelephoneNumber(studTermAddress.getTermAddressDetails().getTelephoneNumber());
	}

	/**
	 * This method is responsible for copying data from the PersonalDetails managed bean to the set service parameters.
	 */
	private void updateSetPersonalDetails() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setpersonaldetails_wsd.PersonalDetails personalDetails = this.getSetPersonalDetails().getParameters()
				.getSetPersonalDetails().getPersonal();
		personalDetails.setNino(this.getPersonalDetails().getNino());
		personalDetails.setResidenceStatus(this.getPersonalDetails().getResidenceStatus());
		personalDetails.setTitle(this.getPersonalDetails().getTitle());
		personalDetails.setInitial(this.getPersonalDetails().getInitial());
		personalDetails.setForenames(this.getPersonalDetails().getForename());
		personalDetails.setSurname(this.getPersonalDetails().getSurname());
		personalDetails.setBirthForenames(this.getPersonalDetails().getBirthForename());
		personalDetails.setBirthSurname(this.getPersonalDetails().getBirthSurname());
		personalDetails.setDob(this.getPersonalDetails().getDob());
		personalDetails.setSex(this.getPersonalDetails().getSex());
		personalDetails.setMaritalStatus(this.getPersonalDetails().getMaritalStatus());
		personalDetails.setMarriageDate(this.getPersonalDetails().getMarriageDate());
		personalDetails.setCountryOfBirth(this.getPersonalDetails().getCountryOfBirth());
		personalDetails.setCountryOfResidence(this.getPersonalDetails().getCountryOfResidence());
		personalDetails.setNationality(this.getPersonalDetails().getNationality());
		personalDetails.setBirthDistrict(this.getPersonalDetails().getBirthDistrict());
		personalDetails.setEUFlag(this.getPersonalDetails().getIsEUStudent());
		personalDetails.setBirthCertificateChecked(this.getPersonalDetails().getBirthCertificateChecked());
		personalDetails.setPlusOneUsed(this.getPersonalDetails().getPlusOneUsed());
		personalDetails.setCareExpRepeat(this.getPersonalDetails().getCareExpRepeat());
		personalDetails.setDualNationality(this.getPersonalDetails().getDualNationality());
		personalDetails.setComplexResidency(this.getPersonalDetails().getComplexResidency());
		personalDetails.setEu_settled_status_confirmed(this.getPersonalDetails().getEuSettledStatusConfirmed());
	    personalDetails.setEu_settled_status(this.getPersonalDetails().getEuSettledStatus());
	    personalDetails.setGaStudent(this.getPersonalDetails().getGaStudent());
	    personalDetails.setEu_residence_type(this.getPersonalDetails().getEuResidenceType());
	}

	/**
	 * This method is responsible for copying data from the ContactDetails managed bean to the set service parameters.
	 */
	private void updateSetContactDetails() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setcontactdetails_wsd.ContactDetails contactDetails = this.getSetContactDetails().getParameters()
				.getSetContactDetails().getContact();
		contactDetails.setMobileNumber(this.getContactDetails().getMobileNumber());
		contactDetails.setEmail(this.getContactDetails().getEmailAddress());
		contactDetails.setCorrespondenceSLC(this.getContactDetails().getCorrespondenceSLC());
	}

	/**
	 * This method is responsible for copying data from the BankDetails managed bean to the set service parameters.
	 */
	private void updateSetBankDetails() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setbankdetails_wsd.BankDetails bankDetails = this.getSetBankDetails().getParameters().getSetBankDetails()
				.getBank();
		bankDetails.setAccountNumber(this.getBankDetails().getAccountNumber());
		bankDetails.setSortCode(this.getBankDetails().getSortCode());
		bankDetails.setDuplicatebankDetails(this.getBankDetails().getDuplicateBankDetails());
		bankDetails.setDuplicateReason(this.getBankDetails().getDuplicateReason());
	}

	/**
	 * This method is responsible for copying data from the HomeAddress managed bean to the set service parameters.
	 * 
	 * @param studHomeAddress
	 * @param addressNumber
	 */
	private void updateSetHomeAddress(com.webmethods.caf.studentdetails.HomeAddress studHomeAddress, int addressNumber) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.sethomeaddress_wsd.HomeAddress homeAddress = this.getSetHomeAddress().getParameters().getSetHomeAddress()
				.getHome();
		homeAddress.setOutsideUK(studHomeAddress.getOutsideUK());
		homeAddress.getHomeAddrDetails().setStartDate(studHomeAddress.getHomeAddressDetails().getStartDate());
		homeAddress.getHomeAddrDetails().setEndDate(studHomeAddress.getHomeAddressDetails().getEndDate());
		homeAddress.getHomeAddrDetails().setHouseNameNo(studHomeAddress.getHomeAddressDetails().getHouseNameNo());
		homeAddress.getHomeAddrDetails().setAddrL1(studHomeAddress.getHomeAddressDetails().getAddrL1());
		homeAddress.getHomeAddrDetails().setAddrL2(studHomeAddress.getHomeAddressDetails().getAddrL2());
		homeAddress.getHomeAddrDetails().setAddrL3(studHomeAddress.getHomeAddressDetails().getAddrL3());
		homeAddress.getHomeAddrDetails().setAddrL4(studHomeAddress.getHomeAddressDetails().getAddrL4());
		homeAddress.getHomeAddrDetails().setPostcode(studHomeAddress.getHomeAddressDetails().getPostCode());
		homeAddress.getHomeAddrDetails().setTelephoneNumber(studHomeAddress.getHomeAddressDetails().getTelephoneNumber());
		this.getSetHomeAddress().getParameters().getSetHomeAddress().setOriginal_start_date(this.getStudentAddresses().getHomeAddressStartDates().get(addressNumber));
	}

	/**
	 * This method is responsible for copying data from the HomeAddress managed bean to the insert service parameters.
	 * 
	 * @param studHomeAddress
	 */
	private void updateInsertHomeAddress(com.webmethods.caf.studentdetails.HomeAddress studHomeAddress) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserthomeaddress_wsd.HomeAddress homeAddress = this.getInsertHomeAddress().getParameters()
				.getInsertHomeAddress().getHome();
		homeAddress.setOutsideUK(studHomeAddress.getOutsideUK());
		homeAddress.getHomeAddrDetails().setStartDate(studHomeAddress.getHomeAddressDetails().getStartDate());
		homeAddress.getHomeAddrDetails().setEndDate(studHomeAddress.getHomeAddressDetails().getEndDate());
		homeAddress.getHomeAddrDetails().setHouseNameNo(studHomeAddress.getHomeAddressDetails().getHouseNameNo());
		homeAddress.getHomeAddrDetails().setAddrL1(studHomeAddress.getHomeAddressDetails().getAddrL1());
		homeAddress.getHomeAddrDetails().setAddrL2(studHomeAddress.getHomeAddressDetails().getAddrL2());
		homeAddress.getHomeAddrDetails().setAddrL3(studHomeAddress.getHomeAddressDetails().getAddrL3());
		homeAddress.getHomeAddrDetails().setAddrL4(studHomeAddress.getHomeAddressDetails().getAddrL4());
		homeAddress.getHomeAddrDetails().setPostcode(studHomeAddress.getHomeAddressDetails().getPostCode());
		homeAddress.getHomeAddrDetails().setTelephoneNumber(studHomeAddress.getHomeAddressDetails().getTelephoneNumber());
	}

	/**
	 * This method is responsible for copying data from the TermAddress managed bean to the set service parameters.
	 * 
	 * @param studTermAddress
	 * @param addressNumber
	 */
	private void updateSetTermAddress(com.webmethods.caf.studentdetails.TermAddress studTermAddress, int addressNumber) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.settermaddress_wsd.TermAddress termAddress = this.getSetTermAddress().getParameters().getSetTermAddress()
				.getTerm();
		termAddress.setLocation(studTermAddress.getLocation());
		termAddress.getTermAddrDetails().setStartDate(studTermAddress.getTermAddressDetails().getStartDate());
		termAddress.getTermAddrDetails().setEndDate(studTermAddress.getTermAddressDetails().getEndDate());
		termAddress.getTermAddrDetails().setHouseNameNo(studTermAddress.getTermAddressDetails().getHouseNameNo());
		termAddress.getTermAddrDetails().setAddrL1(studTermAddress.getTermAddressDetails().getAddrL1());
		termAddress.getTermAddrDetails().setAddrL2(studTermAddress.getTermAddressDetails().getAddrL2());
		termAddress.getTermAddrDetails().setAddrL3(studTermAddress.getTermAddressDetails().getAddrL3());
		termAddress.getTermAddrDetails().setAddrL4(studTermAddress.getTermAddressDetails().getAddrL4());
		termAddress.getTermAddrDetails().setPostcode(studTermAddress.getTermAddressDetails().getPostCode());
		termAddress.getTermAddrDetails().setTelephoneNumber(studTermAddress.getTermAddressDetails().getTelephoneNumber());
		this.getSetTermAddress().getParameters().getSetTermAddress().setOriginal_start_date(this.getStudentAddresses().getTermAddressStartDates().get(addressNumber));
	}

	/**
	 * This method is responsible for copying data from the TermAddress managed bean to the insert service parameters.
	 * 
	 * @param studTermAddress
	 */
	private void updateInsertTermAddress(com.webmethods.caf.studentdetails.TermAddress studTermAddress) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.inserttermaddress_wsd.TermAddress termAddress = this.getInsertTermAddress().getParameters()
				.getInsertTermAddress().getTerm();
		termAddress.setLocation(studTermAddress.getLocation());
		termAddress.getTermAddrDetails().setStartDate(studTermAddress.getTermAddressDetails().getStartDate());
		termAddress.getTermAddrDetails().setEndDate(studTermAddress.getTermAddressDetails().getEndDate());
		termAddress.getTermAddrDetails().setHouseNameNo(studTermAddress.getTermAddressDetails().getHouseNameNo());
		termAddress.getTermAddrDetails().setAddrL1(studTermAddress.getTermAddressDetails().getAddrL1());
		termAddress.getTermAddrDetails().setAddrL2(studTermAddress.getTermAddressDetails().getAddrL2());
		termAddress.getTermAddrDetails().setAddrL3(studTermAddress.getTermAddressDetails().getAddrL3());
		termAddress.getTermAddrDetails().setAddrL4(studTermAddress.getTermAddressDetails().getAddrL4());
		termAddress.getTermAddrDetails().setPostcode(studTermAddress.getTermAddressDetails().getPostCode());
		termAddress.getTermAddrDetails().setTelephoneNumber(studTermAddress.getTermAddressDetails().getTelephoneNumber());
	}

	/**
	 * This method is responsible for copying data from the SuspendDetails managed bean to the set service parameters.
	 */
	private void updateSetSuspend() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.setsuspend_wsd.SuspendDetails suspendDetails = this.getSetSuspend().getParameters().getSetSuspend()
				.getSuspend();
		suspendDetails.setStudentSuspend(this.getSuspendDetails().getStudentSuspend());
		suspendDetails.setSuspendGRASS(this.getSuspendDetails().getGrassSuspend());
	}

	/**
	 * This method is responsible for invoking the portlets main getter service.
	 */
	private void refreshStudent() {
		this.getGetCompleteStudentDetails().refresh();
		this.setStud_ref_no(this.getGetCompleteStudentDetails().getResult().getStudent().getStudRefNo());

	}

	/**
	 * This method is responsible for synchronising the portlets managed beans with the data from the main getter
	 * service.
	 */
	private void syncStudent() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails = this.getGetCompleteStudentDetails()
				.getResult().getStudent();
		this.syncPersonalDetails(studDetails);
		this.syncContactDetails(studDetails);
		this.syncBankDetails(studDetails);
		this.syncSuspendDetails(studDetails);
		this.syncAddresses(studDetails);
	}

	/**
	 * This method is responsible for copying data from the main getter service to the PersonalDetails managed bean.
	 * 
	 * @param studDetails
	 */
	private void syncPersonalDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails) {
		if (this.getSynchroniseDetails().getPersonalDetails()) {
			this.getPersonalDetails().setNino(studDetails.getPersonal().getNino());
			this.getPersonalDetails().setResidenceStatus(studDetails.getPersonal().getResidenceStatus());
			this.getPersonalDetails().setTitle(studDetails.getPersonal().getTitle());
			this.getPersonalDetails().setInitial(studDetails.getPersonal().getInitial());
			this.getPersonalDetails().setForename(studDetails.getPersonal().getForenames());
			this.getPersonalDetails().setSurname(studDetails.getPersonal().getSurname());
			this.getPersonalDetails().setBirthForename(studDetails.getPersonal().getBirthForenames());
			this.getPersonalDetails().setBirthSurname(studDetails.getPersonal().getBirthSurname());
			this.getPersonalDetails().setDob(studDetails.getPersonal().getDob());
			this.getPersonalDetails().setSex(studDetails.getPersonal().getSex());
			this.getPersonalDetails().setMaritalStatus(studDetails.getPersonal().getMaritalStatus());
			this.getPersonalDetails().setMarriageDate(studDetails.getPersonal().getMarriageDate());
			this.getPersonalDetails().setBirthDistrict(studDetails.getPersonal().getBirthDistrict());
			this.getPersonalDetails().setCountryOfBirth(studDetails.getPersonal().getCountryOfBirth());
			this.getPersonalDetails().setCountryOfResidence(studDetails.getPersonal().getCountryOfResidence());
			this.getPersonalDetails().setNationality(studDetails.getPersonal().getNationality());
			this.getPersonalDetails().setIsEUStudent(studDetails.getPersonal().getEUFlag());
			this.getPersonalDetails().setGaStudent(studDetails.getPersonal().getGaStudent());
			this.getPersonalDetails().setBirthCertificateChecked(studDetails.getPersonal().getBirthCertificateChecked());
			this.getPersonalDetails().setPlusOneUsed(studDetails.getPersonal().getPlusOneUsed());
			this.getPersonalDetails().setCareExpRepeat(studDetails.getPersonal().getCareExpRepeat());
			this.getPersonalDetails().setDualNationality(studDetails.getPersonal().getDualNationality());
			this.getPersonalDetails().setComplexResidency(studDetails.getPersonal().getComplexResidency());
			this.getPersonalDetails().setEuSettledStatus(studDetails.getPersonal().getEu_settled_status());
		    this.getPersonalDetails().setEuSettledStatusConfirmed(studDetails.getPersonal().getEu_settled_status_confirmed());
		    this.getPersonalDetails().setEuResidenceType(studDetails.getPersonal().getEu_residence_type());
			this.determineEUFlagVisibility();
		}
	}

	/**
	 * This method is responsible for copying data from the main getter service to the ContactDetails managed bean.
	 * 
	 * @param studDetails
	 */
	private void syncContactDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails) {
		if (this.getSynchroniseDetails().getContactDetails()) {
			this.getContactDetails().setMobileNumber(studDetails.getContact().getMobileNumber());
			this.getContactDetails().setEmailAddress(studDetails.getContact().getEmail());
			this.getContactDetails().setCorrespondenceSLC(studDetails.getContact().getCorrespondenceSLC());
		}
	}

	/**
	 * This method is responsible for copying data from the main getter service to the BankDetails managed bean.
	 * 
	 * @param studDetails
	 */
	private void syncBankDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails) {
		if (this.getSynchroniseDetails().getBankDetails()) {
			this.getBankDetails().setAccountNumber(studDetails.getBank().getAccountNumber());
			this.getBankDetails().setSortCode(studDetails.getBank().getSortCode());
			this.getBankDetails().setDuplicateBankDetails(studDetails.getBank().getDuplicatebankDetails());
			this.getBankDetails().setDuplicateReason(studDetails.getBank().getDuplicateReason());
		}
	}

	/**
	 * This method is responsible for copying data from the main getter service to the SuspendDetails managed bean.
	 * 
	 * @param studDetails
	 */
	private void syncSuspendDetails(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails) {
		this.getSuspendDetails().setStudentSuspend(studDetails.getSuspend().getStudentSuspend());
		this.getSuspendDetails().setGrassSuspend(studDetails.getSuspend().getSuspendGRASS());
	}

	/**
	 * This method is responsible for copying data from the main getter service to the Address managed beans.
	 * 
	 * @param studDetails
	 */
	private void syncAddresses(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails) {
		this.refreshHomeAddress(studDetails);
		this.refreshTermAddress(studDetails);
	}

	/**
	 * This method is responsible for copying data from the main getter service to the HomeAddress managed beans.
	 * 
	 * @param studDetails
	 */
	private void refreshHomeAddress(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.HomeAddress[] studHomeAddresses = studDetails.getAddresses()
				.getHomeAddresses();
		if (this.getSynchroniseDetails().getHomeAddress()) {
			this.getStudentAddresses().getHomeAddresses().clear();
			this.getStudentAddresses().getHomeAddressStartDates().clear();
			Integer addressCount = 0;
			for (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.HomeAddress studHomeAddress : studHomeAddresses) {
				if (studHomeAddress.getHomeAddrDetails() != null) {
					com.webmethods.caf.studentdetails.HomeAddress homeAddress = new com.webmethods.caf.studentdetails.HomeAddress();
					homeAddress.release();
					homeAddress.setOutsideUK(studHomeAddress.getOutsideUK());
					homeAddress.getHomeAddressDetails().setAddressNumber(addressCount);
					homeAddress.getHomeAddressDetails().setStartDate(studHomeAddress.getHomeAddrDetails().getStartDate());
					this.getStudentAddresses().getHomeAddressStartDates().add(studHomeAddress.getHomeAddrDetails().getStartDate());
					homeAddress.getHomeAddressDetails().setEndDate(studHomeAddress.getHomeAddrDetails().getEndDate());
					homeAddress.getHomeAddressDetails().setHouseNameNo(studHomeAddress.getHomeAddrDetails().getHouseNameNo());
					homeAddress.getHomeAddressDetails().setAddrL1(studHomeAddress.getHomeAddrDetails().getAddrL1());
					homeAddress.getHomeAddressDetails().setAddrL2(studHomeAddress.getHomeAddrDetails().getAddrL2());
					homeAddress.getHomeAddressDetails().setAddrL3(studHomeAddress.getHomeAddrDetails().getAddrL3());
					homeAddress.getHomeAddressDetails().setAddrL4(studHomeAddress.getHomeAddrDetails().getAddrL4());
					homeAddress.getHomeAddressDetails().setPostCode(studHomeAddress.getHomeAddrDetails().getPostcode());
					homeAddress.getHomeAddressDetails().setTelephoneNumber(studHomeAddress.getHomeAddrDetails().getTelephoneNumber());
					this.getStudentAddresses().getHomeAddresses().add(homeAddress);
					addressCount++;
				}
			}
		}
	}

	/**
	 * This method is responsible for copying data from the main getter service to the TermAddress managed beans.
	 * 
	 * @param studDetails
	 */
	private void refreshTermAddress(com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.StudentDetails studDetails) {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.TermAddress[] studTermAddresses = studDetails.getAddresses()
				.getTermAddresses();
		if (this.getSynchroniseDetails().getTermAddress()) {
			this.getStudentAddresses().getTermAddresses().clear();
			this.getStudentAddresses().getTermAddressStartDates().clear();
			Integer addressCount = 0;
			for (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getcompletestudentdetails_wsd.TermAddress studTermAddress : studTermAddresses) {
				com.webmethods.caf.studentdetails.TermAddress termAddress = new com.webmethods.caf.studentdetails.TermAddress();
				termAddress.release();
				termAddress.setLocation(studTermAddress.getLocation());
				termAddress.getTermAddressDetails().setAddressNumber(addressCount);
				if (studTermAddress.getTermAddrDetails() != null) {
					termAddress.getTermAddressDetails().setStartDate(studTermAddress.getTermAddrDetails().getStartDate());
					this.getStudentAddresses().getTermAddressStartDates().add(studTermAddress.getTermAddrDetails().getStartDate());
					termAddress.getTermAddressDetails().setEndDate(studTermAddress.getTermAddrDetails().getEndDate());
					termAddress.getTermAddressDetails().setHouseNameNo(studTermAddress.getTermAddrDetails().getHouseNameNo());
					termAddress.getTermAddressDetails().setAddrL1(studTermAddress.getTermAddrDetails().getAddrL1());
					termAddress.getTermAddressDetails().setAddrL2(studTermAddress.getTermAddrDetails().getAddrL2());
					termAddress.getTermAddressDetails().setAddrL3(studTermAddress.getTermAddrDetails().getAddrL3());
					termAddress.getTermAddressDetails().setAddrL4(studTermAddress.getTermAddrDetails().getAddrL4());
					termAddress.getTermAddressDetails().setPostCode(studTermAddress.getTermAddrDetails().getPostcode());
					termAddress.getTermAddressDetails().setTelephoneNumber(studTermAddress.getTermAddrDetails().getTelephoneNumber());
					this.getStudentAddresses().getTermAddresses().add(termAddress);
					addressCount++;
				}
			}
		}
	}

	/**
	 * This method is responsible for getting the whichAddress parameter from the current request.
	 */
	private String getWhichAddress() {
		return PortalServlet.getCurrentRequest().getParameter("whichAddress");
	}

	/**
	 * This method is responsible for getting the addressNumber parameter from the current request.
	 */
	private String getAddressNumber() {
		return PortalServlet.getCurrentRequest().getParameter("addressNumber");
	}

	/**
	 * This method sets the visibility of the EU Student Flag
	 */
	private void determineEUFlagVisibility() {
		if (this.getGetCompleteStudentDetails().getResult().getSessionCode() != null && !this.getGetCompleteStudentDetails().getResult().getSessionCode().equalsIgnoreCase("")) {
			Integer session = Integer.parseInt(this.getGetCompleteStudentDetails().getResult().getSessionCode());
			if (session >= 2013) {
				this.getPersonalDetails().setIsEUFlagVisible(true);
			} else {
				this.getPersonalDetails().setIsEUFlagVisible(false);
			}
		} else {
			this.getPersonalDetails().setIsEUFlagVisible(false);
		}
	}

	/**
	 * This method is responsible for invoking the release() method on all managed beans.
	 */
	private void initialiseBeans() {
		this.getSynchroniseDetails().release();
		this.getSuspendDetails().release();
		this.getPersonalDetails().release();
		this.getContactDetails().release();
		this.getBankDetails().release();
		this.getStudentAddresses().release();
		this.getAddressRequestBean().release();
	}

	/**
	 * This method is responsible for clearing all error data from the portlets services.
	 */
	private void resetServiceErrors() {
		this.getAddressLookupWrapper().getResult().setError_boolean("false");
		this.getAddressLookupWrapper().getResult().setError_text(null);
		this.getFirstLineAddressWrapper().getResult().setError_boolean("false");
		this.getFirstLineAddressWrapper().getResult().setError_text(null);
		this.getGetCompleteStudentDetails().getResult().setError_boolean("false");
		this.getGetCompleteStudentDetails().getResult().setError_text(null);
		this.getValidatePersonalDetails().getResult().setError_boolean("false");
		this.getValidatePersonalDetails().getResult().setError_text(null);
		this.getValidateContactDetails().getResult().setError_boolean("false");
		this.getValidateContactDetails().getResult().setError_text(null);
		this.getValidateBankDetails().getResult().setError_boolean("false");
		this.getValidateBankDetails().getResult().setError_text(null);
		this.getValidateHomeAddress().getResult().setError_boolean("false");
		this.getValidateHomeAddress().getResult().setError_text(null);
		this.getValidateTermAddress().getResult().setError_boolean("false");
		this.getValidateTermAddress().getResult().setError_text(null);
		this.getSetPersonalDetails().getResult().setError_boolean("false");
		this.getSetPersonalDetails().getResult().setError_text(null);
		this.getSetContactDetails().getResult().setError_boolean("false");
		this.getSetContactDetails().getResult().setError_text(null);
		this.getSetBankDetails().getResult().setError_boolean("false");
		this.getSetBankDetails().getResult().setError_text(null);
		this.getSetHomeAddress().getResult().setError_boolean("false");
		this.getSetHomeAddress().getResult().setError_text(null);
		this.getInsertHomeAddress().getResult().setError_boolean("false");
		this.getInsertHomeAddress().getResult().setError_text(null);
		this.getSetTermAddress().getResult().setError_boolean("false");
		this.getSetTermAddress().getResult().setError_text(null);
		this.getInsertTermAddress().getResult().setError_boolean("false");
		this.getInsertTermAddress().getResult().setError_text(null);
		this.getSetSuspend().getResult().setError_boolean("false");
		this.getSetSuspend().getResult().setError_text(null);
	}

	/**
	 * This method resets the CreateErrorTag service parameters and output and sets the portlet flag to false
	 */
	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * This method is responsible for copying the value of the preference(s) to data in the portlet view.
	 */
	private void updateVariables() {
		try {
			this.setStudSessionId(this.getStudentDetails().getStudSessionId());
		} catch (Exception e) {
			log(e);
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
	 * Action Event Handler for the control with id='saveDeceasedInfo'
	 */
	public String saveDeceasedInfo_action() {

		this.validateDeceasedInfo();
		if (!this.getIsValidationMessagesPresent()) {
			this.getSetDeceasedFlag().refresh();
		}
		this.refreshStudent();
		return null;
	}

	private void validateDeceasedInfo() {

		this.setIsValidationMessagesPresent(false);
		this.getValidationMessages().clear();

		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		SimpleDateFormat newFormatter = new SimpleDateFormat("dd/MMM/yyyy");
		Date date = new Date();

		try {
			date = formatter.parse(this.getDeceasedDetails().getDateofdeath());
			this.getSetDeceasedFlag().getParameters().getSetDeceasedFlag().setDate_of_death_in(newFormatter.format(date));

		} catch (Exception e) {
		}
		this.getSetDeceasedFlag().getParameters().getSetDeceasedFlag().setDeceased_Source_in(this.getDeceasedDetails().getSourceofnoti());

		if (this.getDeceasedDetails().getSourceofnoti().equalsIgnoreCase("")) {
			this.setIsValidationMessagesPresent(true);
			this.getValidationMessages().add("No Source of Notification has been entered. Please choose an option from the menu before continuing.");
		}

		if (this.getDeceasedDetails().getDateofdeath() == null) {
			this.setIsValidationMessagesPresent(true);
			this.getValidationMessages()
					.add("No Date of Death has been entered. If no term dates are available, please select appropriate Institution/Course on the Course Details page.");
		} else if (!isWithinTermDates(date)) {
			this.setIsValidationMessagesPresent(true);
			this.getValidationMessages().add("Date entered must be within Term Dates to process Death of Student.");
		}

	}

	/**
	 * This method will check if a passed date falls within the term dates for a course held in the TermDates managed
	 * bean
	 * 
	 * @param value
	 * @return isValidDate
	 */
	private boolean isWithinTermDates(java.lang.Object value) {
		boolean isValidDate = false;
		com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.Term[] termDates = this.getGetTermDates().getResult().getTermDates().getTerms();
		Date someDate = (Date) value;
		Date startDate = null;
		Date endDate = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		for (com.webmethods.caf.wsclient.steps_ui_student.coursedetails.wsd.gettermdates_wsd.Term term : termDates) {
			try {
				startDate = formatter.parse(term.getStartDate());
				long preTermStartDate = startDate.getTime();
				preTermStartDate = preTermStartDate - 1;
				Date preStartDate = new Date(preTermStartDate);
				endDate = formatter.parse(term.getEndDate());
				long postTermEndDate = endDate.getTime();
				postTermEndDate = postTermEndDate + 1;
				Date postEndDate = new Date(postTermEndDate);

				if (someDate != null && (!someDate.equals(""))) {
					if (someDate.after(preStartDate) && someDate.before(postEndDate)) {
						isValidDate = true;
					}
				} else {
					isValidDate = true;
				}
			} catch (ParseException pe) {
				log(pe);
			} catch (NullPointerException npe) {
				// log(npe);
			}
		}
		return isValidDate;
	}

	public java.util.ArrayList<java.lang.String[]> getNotiTypes() {
		if (notiTypes == null) {
			notiTypes = new java.util.ArrayList<java.lang.String[]>();
		}

		resolveDataBinding(NOTITYPES_PROPERTY_BINDINGS, notiTypes, "notiTypes", false, false);
		return notiTypes;
	}

	public void setNotiTypes(java.util.ArrayList<java.lang.String[]> notiTypes) {
		this.notiTypes = notiTypes;
	}

	/**
	 * This utility method returns if the current request is an asynchronous request
	 * 
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}



	public String copyHomeAddress() {
		

		LocalDate date2 = LocalDate.now();
		DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String formattedDate = date2.format(formatter2);
	
		String studRefNo;
	    studRefNo = this.getStud_ref_no();
	    
	    this.getGetLatestStudAddress().getParameters().getGetLatestStudAddress().setStud_ref_no_in(studRefNo);
	    this.getGetLatestStudAddress().refresh();
	    
	    String tmpPostcode = this.getGetLatestStudAddress().getResult().getLatestStudAddress().getPOST_CODE();
	    String homeNameNum = this.getGetLatestStudAddress().getResult().getLatestStudAddress().getHOUSE_NO_NAME();
	    String AddrL1 = this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L1();
	    String AddrL2 = this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L2();
	    String AddrL3 = this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L3();
	    String AddrL4 = this.getGetLatestStudAddress().getResult().getLatestStudAddress().getADDR_L4();
	    String telNo = this .getGetLatestStudAddress().getResult().getLatestStudAddress().getTELE_NO();
	    	    
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setPostCode(tmpPostcode);
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setHouseNameNo(homeNameNum);
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL1(AddrL1);
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL2(AddrL2);
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL3(AddrL3);
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setAddrL4(AddrL4);
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setTelephoneNumber(telNo);
	    this.getAddressRequestBean().getNewAddressRequest().getNewAddress().setStartDate(formattedDate);

		return null;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getEuSettledStatusesDDProvider()  {
		if (euSettledStatusesDDProvider == null) {
		    euSettledStatusesDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{EuSettledStatusesDDProvider}");
		}
	
	    resolveDataBinding(EUSETTLEDSTATUSESDDPROVIDER_PROPERTY_BINDINGS, euSettledStatusesDDProvider, "euSettledStatusesDDProvider", false, false);
		return euSettledStatusesDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getEuResidenceTypesDDProvider()  {
		if (euResidenceTypesDDProvider == null) {
		    euResidenceTypesDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{EuResidenceTypesDDProvider}");
		}
	
	    resolveDataBinding(EURESIDENCETYPESDDPROVIDER_PROPERTY_BINDINGS, euResidenceTypesDDProvider, "euResidenceTypesDDProvider", false, false);
		return euResidenceTypesDDProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.GetStudentDetailsMenuInfo_resStatus getGetStudentDetailsMenuInfo_resStatus()  {
		if (getStudentDetailsMenuInfo_resStatus == null) {
		    getStudentDetailsMenuInfo_resStatus = (com.webmethods.caf.is.wsclient.steps_ui_student.studentdetails.wsd.getresstatus_wsd.GetStudentDetailsMenuInfo_resStatus)resolveExpression("#{GetStudentDetailsMenuInfo_resStatus}");
		}
	
	    resolveDataBinding(GETSTUDENTDETAILSMENUINFO_RESSTATUS_PROPERTY_BINDINGS, getStudentDetailsMenuInfo_resStatus, "getStudentDetailsMenuInfo_resStatus", false, false);
		return getStudentDetailsMenuInfo_resStatus;
	}

	/**
	 * Getter method for the control with id='studDetailsForm:selectItems10'
	 */
	public javax.faces.component.UISelectItems getSelectItems10()  {
		return (javax.faces.component.UISelectItems)findComponentInRoot("studDetailsForm:selectItems10");
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getResidencecategoryDDProvider()  {
		if (residencecategoryDDProvider == null) {
		    residencecategoryDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ResidencecategoryDDProvider}");
		}
	
	    resolveDataBinding(RESIDENCECATEGORYDDPROVIDER_PROPERTY_BINDINGS, residencecategoryDDProvider, "residencecategoryDDProvider", false, false);
		return residencecategoryDDProvider;
	}

}
