/**
 * 
 */
package com.webmethods.caf.award;

import java.util.ArrayList;
import java.util.Arrays;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 * 
 */

@ManagedBean(name = "AwardDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "Award/default", beanType = BeanType.PAGE)
public class AwardDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 * 
	 * Maintainers must change this value if and only if the new version of this
	 * class is not compatible with old versions. See Sun docs for <a
	 * href=http:/
	 * /java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.award.Award award = null;
	private com.webmethods.caf.award.ClientSideError clientSideError = null;
	private java.lang.Boolean invalidRemark;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.String stud_ref_no;
	private java.lang.String stud_session_id;
	private java.lang.String stud_crse_year_id;

	private java.lang.Boolean checkManPayments; 

	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawardmenuinfo_wsd.GetAwardMenuInfo_WSC getAwardMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.ValidateDupAwardNotice_WSC validateDuplicateAwardNotice = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.processduplicaterequest_wsd.ProcessDuplicateRequest_WSC processDuplicateRequest = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.SetDebtInfo_WSC setDebtInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtinfo_wsd.GetDebtInfo_WSC getDebtInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.calculateawardwrapper_wsd.CalculateAwardWrapper_WSC calculateAwardWrapper = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getsuspendinfo_wsd.GetSuspendInfo_WSC getSuspendInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.GetValidationInfo_WSC getValidationInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.GetAwarded_WSC getAwarded = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.SetAwarded_WSC setAwarded = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getnmsbdebtinfo_wsd.GetNmsbDebtInfo_WSC getNmsbDebtInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.SetTotalDeferredDebt_WSC setTotalDeferredDebt = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.SetNmsbTotalDeferredDebt_WSC setNmsbTotalDeferredDebt = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawardgeneralinfo_wsd.GetAwardGeneralInfo_WSC getAwardGeneralInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.SetAwardGiven_WSC setAwardGiven = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgeneralinfo_wsd.SetAwardGeneralInfo_WSC setAwardGeneralInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.GetPaymentTypeCount_WSC getPaymentTypeCount = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider awardDDProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider debtstatusDDProvider = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider calcErrorMsgProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CALCERRORMSGPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{calcErrorMsgProvider.rowType}", "java.lang.String" },
			{ "#{calcErrorMsgProvider.rowVariable}", "errorMsg" }, { "#{calcErrorMsgProvider.array}", "#{AwardDefaultviewView.calculateAwardWrapper.result.errorMsg}" }, };
	private static final String[][] AWARDDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{awardDDProvider.rowVariable}", "awardDD" },
			{ "#{awardDDProvider.valueBinding}", "#{awardDD.value}" }, { "#{awardDDProvider.labelBinding}", "#{awardDD.label}" },
			{ "#{awardDDProvider.array}", "#{AwardDefaultviewView.getAwardMenuInfo.result.awardDD}" }, };
	private static final String[][] DEBTSTATUSDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{debtstatusDDProvider.rowVariable}", "debtstatusDD" },
			{ "#{debtstatusDDProvider.valueBinding}", "#{debtstatusDD.value}" }, { "#{debtstatusDDProvider.labelBinding}", "#{debtstatusDD.label}" },
			{ "#{debtstatusDDProvider.array}", "#{AwardDefaultviewView.getAwardMenuInfo.result.debtstatusDD}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETAWARDMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getAwardMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getAwardMenuInfo.autoRefresh}", "false" }, { "#{getAwardMenuInfo.socketTimeout}", "300000" },
			{ "#{getAwardMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAwardMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAwardMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getAwardMenuInfo_WSD" }, };
	private static final String[][] GETAWARDED_PROPERTY_BINDINGS = new String[][] { { "#{getAwarded.authCredentials.requiresAuth}", "true" },
			{ "#{getAwarded.autoRefresh}", "false" }, { "#{getAwarded.parameters.getAwarded.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{getAwarded.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAwarded.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAwarded.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getAwarded_WSD" }, };
	private static final String[][] GETAWARDGENERALINFO_PROPERTY_BINDINGS = new String[][] { { "#{getAwardGeneralInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getAwardGeneralInfo.autoRefresh}", "false" },
			{ "#{getAwardGeneralInfo.parameters.getawardgeneralinfo.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{getAwardGeneralInfo.parameters.getawardgeneralinfo.stud_session_id_in}", "#{AwardDefaultviewView.stud_session_id}" },
			{ "#{getAwardGeneralInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAwardGeneralInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAwardGeneralInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getAwardGeneralInfo_WSD" }, };
	private static final String[][] GETDEBTINFO_PROPERTY_BINDINGS = new String[][] { { "#{getDebtInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getDebtInfo.autoRefresh}", "false" }, { "#{getDebtInfo.parameters.getDebtInfo.stud_ref_no_in}", "#{AwardDefaultviewView.stud_ref_no}" },
			{ "#{getDebtInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDebtInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDebtInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getDebtInfo_WSD" }, };
	private static final String[][] SETDEBTINFO_PROPERTY_BINDINGS = new String[][] { { "#{setDebtInfo.authCredentials.requiresAuth}", "true" },
			{ "#{setDebtInfo.parameters.setDebtInfo.stud_ref_no_in}", "#{AwardDefaultviewView.stud_ref_no}" },
			{ "#{setDebtInfo.parameters.setDebtInfo.deferred_amount}", "#{AwardDefaultviewView.getDebtInfo.result.deferred_amount}" },
			{ "#{setDebtInfo.parameters.setDebtInfo.debt_status}", "#{AwardDefaultviewView.getDebtInfo.result.debt_status}" },
			{ "#{setDebtInfo.parameters.setDebtInfo.debt_amount}", "#{AwardDefaultviewView.getDebtInfo.result.debt_amount}" },
			{ "#{setDebtInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setDebtInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setDebtInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setDebtInfo_WSD" }, };
	private static final String[][] GETSUSPENDINFO_PROPERTY_BINDINGS = new String[][] { { "#{getSuspendInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getSuspendInfo.autoRefresh}", "false" }, { "#{getSuspendInfo.parameters.getSuspendInfo.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{getSuspendInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getSuspendInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getSuspendInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getSuspendInfo_WSD" }, };
	private static final String[][] GETVALIDATIONINFO_PROPERTY_BINDINGS = new String[][] { { "#{getValidationInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getValidationInfo.autoRefresh}", "false" },
			{ "#{getValidationInfo.parameters.getValidationInfo.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{getValidationInfo.socketTimeout}", "300000" }, { "#{getValidationInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getValidationInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getValidationInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getValidationInfo_WSD" }, };
	private static final String[][] CALCULATEAWARDWRAPPER_PROPERTY_BINDINGS = new String[][] { { "#{calculateAwardWrapper.authCredentials.requiresAuth}", "true" },
			{ "#{calculateAwardWrapper.autoRefresh}", "false" }, { "#{calculateAwardWrapper.socketTimeout}", "300000" },
			{ "#{calculateAwardWrapper.parameters.calculateAwardWrapper.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{calculateAwardWrapper.parameters.calculateAwardWrapper.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{calculateAwardWrapper.reuseSession}", "false" }, { "#{calculateAwardWrapper.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{calculateAwardWrapper.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{calculateAwardWrapper.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:calculateAwardWrapper_WSD" }, };
	private static final String[][] SETTOTALDEFERREDDEBT_PROPERTY_BINDINGS = new String[][] { { "#{setTotalDeferredDebt.authCredentials.requiresAuth}", "true" },
			{ "#{setTotalDeferredDebt.autoRefresh}", "false" }, { "#{setTotalDeferredDebt.parameters.setTotalDeferredDebt.stud_ref_no}", "#{AwardDefaultviewView.stud_ref_no}" },
			{ "#{setTotalDeferredDebt.parameters.setTotalDeferredDebt.deferred_debt}", "#{AwardDefaultviewView.getDebtInfo.result.deferred_amount}" },
			{ "#{setTotalDeferredDebt.parameters.setTotalDeferredDebt.total_debt}", "#{AwardDefaultviewView.getDebtInfo.result.total_debt}" },
			{ "#{setTotalDeferredDebt.parameters.setTotalDeferredDebt.debt_status}", "#{AwardDefaultviewView.getDebtInfo.result.debt_status}" },
			{ "#{setTotalDeferredDebt.parameters.setTotalDeferredDebt.user}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setTotalDeferredDebt.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setTotalDeferredDebt.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setTotalDeferredDebt.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setTotalAndDeferredDebt_WSD" }, };
	private static final String[][] GETNMSBDEBTINFO_PROPERTY_BINDINGS = new String[][] { { "#{getNmsbDebtInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getNmsbDebtInfo.autoRefresh}", "false" }, { "#{getNmsbDebtInfo.parameters.getNmsbDebtInfo.stud_ref_no_in}", "#{AwardDefaultviewView.stud_ref_no}" },
			{ "#{getNmsbDebtInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getNmsbDebtInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getNmsbDebtInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getNMSBDebtInfo_WSD" }, };
	private static final String[][] SETNMSBTOTALDEFERREDDEBT_PROPERTY_BINDINGS = new String[][] { { "#{setNmsbTotalDeferredDebt.authCredentials.requiresAuth}", "true" },
			{ "#{setNmsbTotalDeferredDebt.autoRefresh}", "false" },
			{ "#{setNmsbTotalDeferredDebt.parameters.setNmsbTotalDeferredDebt.stud_ref_no}", "#{AwardDefaultviewView.stud_ref_no}" },
			{ "#{setNmsbTotalDeferredDebt.parameters.setNmsbTotalDeferredDebt.nmsb_deferred_debt}", "#{AwardDefaultviewView.getNmsbDebtInfo.result.nmsb_deferred_amount}" },
			{ "#{setNmsbTotalDeferredDebt.parameters.setNmsbTotalDeferredDebt.nmsb_total_debt}", "#{AwardDefaultviewView.getNmsbDebtInfo.result.nmsb_total_debt}" },
			{ "#{setNmsbTotalDeferredDebt.parameters.setNmsbTotalDeferredDebt.debt_status}", "#{AwardDefaultviewView.getNmsbDebtInfo.result.debt_status}" },
			{ "#{setNmsbTotalDeferredDebt.parameters.setNmsbTotalDeferredDebt.user}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setNmsbTotalDeferredDebt.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setNmsbTotalDeferredDebt.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setNmsbTotalDeferredDebt.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setNmsbTotalAndDeferredDebt_WSD" }, };
	private static final String[][] SETAWARDGIVEN_PROPERTY_BINDINGS = new String[][] { { "#{setAwardGiven.authCredentials.requiresAuth}", "true" },
			{ "#{setAwardGiven.autoRefresh}", "false" }, { "#{setAwardGiven.parameters.setAwardGiven.AWARD}", "#{AwardDefaultviewView.getAwardGeneralInfo.result.award_given}" },
			{ "#{setAwardGiven.parameters.setAwardGiven.studCrseYearId}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{setAwardGiven.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setAwardGiven.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setAwardGiven.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setAwardGiven_WSD" }, };
	private static final String[][] SETAWARDGENERALINFO_PROPERTY_BINDINGS = new String[][] { { "#{setAwardGeneralInfo.authCredentials.requiresAuth}", "true" },
			{ "#{setAwardGeneralInfo.autoRefresh}", "false" },
			{ "#{setAwardGeneralInfo.parameters.setawardgeneralinfo.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{setAwardGeneralInfo.parameters.setawardgeneralinfo.sal_destination}", "#{AwardDefaultviewView.getAwardGeneralInfo.result.sal_destination}" },
			{ "#{setAwardGeneralInfo.parameters.setawardgeneralinfo.remark_in}", "#{AwardDefaultviewView.getAwardGeneralInfo.result.remark}" },
			{ "#{setAwardGeneralInfo.parameters.setawardgeneralinfo.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{setAwardGeneralInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{setAwardGeneralInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{setAwardGeneralInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setAwardGeneralInfo_WSD" }, };
	private static final String[][] VALIDATEDUPLICATEAWARDNOTICE_PROPERTY_BINDINGS = new String[][] { { "#{validateDuplicateAwardNotice.authCredentials.requiresAuth}", "true" },
			{ "#{validateDuplicateAwardNotice.autoRefresh}", "false" },
			{ "#{validateDuplicateAwardNotice.parameters.validateDuplicateAwardNotice.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{validateDuplicateAwardNotice.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{validateDuplicateAwardNotice.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{validateDuplicateAwardNotice.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:validateDuplicateAwardNotice_WSD" }, };
	private static final String[][] PROCESSDUPLICATEREQUEST_PROPERTY_BINDINGS = new String[][] { { "#{processDuplicateRequest.authCredentials.requiresAuth}", "true" },
			{ "#{processDuplicateRequest.autoRefresh}", "false" },
			{ "#{processDuplicateRequest.parameters.processDuplicateRequest.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" },
			{ "#{processDuplicateRequest.socketTimeout}", "300000" }, { "#{processDuplicateRequest.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{processDuplicateRequest.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{processDuplicateRequest.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:processDuplicateRequest_WSD" }, };
	private static final String[][] GETPAYMENTTYPECOUNT_PROPERTY_BINDINGS = new String[][] { { "#{getPaymentTypeCount.authCredentials.requiresAuth}", "true" },
			{ "#{getPaymentTypeCount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getPaymentTypeCount.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getPaymentTypeCount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getPaymentTypeCount_WSD" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.GetAwardStatusMessages_WSC getAwardStatusMessages = null;
	private static final String[][] GETAWARDSTATUSMESSAGES_PROPERTY_BINDINGS = new String[][] { { "#{getAwardStatusMessages.authCredentials.authenticationMethod}", "1" },
			{ "#{getAwardStatusMessages.authCredentials.requiresAuth}", "true" }, { "#{getAwardStatusMessages.autoRefresh}", "false" },
			{ "#{getAwardStatusMessages.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAwardStatusMessages.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAwardStatusMessages.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AwardStatus.WSD:getAwardStatusMessages_WSD" }, };
	private transient com.webmethods.caf.AwardStatusTypes awardStatusTypes = null;
	private static final String[][] AWARDSTATUSTYPES_PROPERTY_BINDINGS = new String[][] {};
	private transient com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.GetAwardStatus_WSC getAwardStatus = null;
	private static final String[][] GETAWARDSTATUS_PROPERTY_BINDINGS = new String[][] { { "#{getAwardStatus.authCredentials.authenticationMethod}", "1" },
			{ "#{getAwardStatus.authCredentials.requiresAuth}", "true" }, { "#{getAwardStatus.autoRefresh}", "false" },
			{ "#{getAwardStatus.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAwardStatus.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAwardStatus.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AwardStatus.WSD:getAwardStatus_WSD" },
			{ "#{getAwardStatus.parameters.getAwardStatus.stud_crse_year_id}", "#{AwardDefaultviewView.stud_crse_year_id}" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.UpdateAwardStatus_WSC updateAwardStatus = null;
	private static final String[][] UPDATEAWARDSTATUS_PROPERTY_BINDINGS = new String[][] { { "#{updateAwardStatus.authCredentials.authenticationMethod}", "1" },
			{ "#{updateAwardStatus.authCredentials.requiresAuth}", "true" }, { "#{updateAwardStatus.autoRefresh}", "false" },
			{ "#{updateAwardStatus.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AwardStatus.WSD:updateAwardStatus_WSD" },
			{ "#{updateAwardStatus.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{updateAwardStatus.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{updateAwardStatus.parameters.updateAwardStatus.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}" }, };
	private transient com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.UpdateAwardStatusNmsb_WSC updateAwardStatusNmsb = null;
	private static final String[][] UPDATEAWARDSTATUSNMSB_PROPERTY_BINDINGS = new String[][] { { "#{updateAwardStatusNmsb.authCredentials.authenticationMethod}", "1" },
			{ "#{updateAwardStatusNmsb.authCredentials.requiresAuth}", "true" }, { "#{updateAwardStatusNmsb.autoRefresh}", "false" },
			{ "#{updateAwardStatusNmsb.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.AwardStatus.WSD:updateAwardStatusNmsb_WSD" },
			{ "#{updateAwardStatusNmsb.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{updateAwardStatusNmsb.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private java.lang.Boolean isPgEdPsych;
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.GetDebtOnly_WSC getDebtOnly = null;
	private static final String[][] GETDEBTONLY_PROPERTY_BINDINGS = new String[][] {
		{"#{getDebtOnly.authCredentials.authenticationMethod}", "1"},
		{"#{getDebtOnly.authCredentials.requiresAuth}", "true"},
		{"#{getDebtOnly.autoRefresh}", "false"},
		{"#{getDebtOnly.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getDebtOnly_WSD"},
		{"#{getDebtOnly.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getDebtOnly.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getDebtOnly.parameters.getDebtOnly.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtonly_wsd.SetDebtOnly_WSC setDebtOnly = null;
	private static final String[][] SETDEBTONLY_PROPERTY_BINDINGS = new String[][] {
		{"#{setDebtOnly.authCredentials.authenticationMethod}", "1"},
		{"#{setDebtOnly.authCredentials.requiresAuth}", "true"},
		{"#{setDebtOnly.parameters.setDebtOnlyInput.debt_only_in}", "#{AwardDefaultviewView.getDebtOnly.result.debtOnly}"},
		{"#{setDebtOnly.parameters.setDebtOnlyInput.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}"},
		{"#{setDebtOnly.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setDebtOnly.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setDebtOnly.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setDebtOnly_WSD"},
		{"#{setDebtOnly.autoRefresh}", "false"},
		{"#{setDebtOnly.parameters.setDebtOnlyInput.user}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.GetTimingOfPayments_WSC getTimingOfPayments = null;
	private static final String[][] GETTIMINGOFPAYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{getTimingOfPayments.authCredentials.authenticationMethod}", "1"},
		{"#{getTimingOfPayments.authCredentials.requiresAuth}", "true"},
		{"#{getTimingOfPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTimingOfPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getTimingOfPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:getTimingOfPayments_WSD"},
		{"#{getTimingOfPayments.parameters.getTimingOfPayments.stud_session_id}", "#{AwardDefaultviewView.stud_session_id}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settimingofpayments_wsd.SetTimingOfPayments_WSC setTimingOfPayments = null;
	private static final String[][] SETTIMINGOFPAYMENTS_PROPERTY_BINDINGS = new String[][] {
		{"#{setTimingOfPayments.authCredentials.authenticationMethod}", "1"},
		{"#{setTimingOfPayments.authCredentials.requiresAuth}", "true"},
		{"#{setTimingOfPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setTimingOfPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setTimingOfPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setTimingOfPayments_WSD"},
		{"#{setTimingOfPayments.parameters.setTimingOfPayments.stud_session_id}", "#{AwardDefaultviewView.stud_session_id}"},
	};
	private java.lang.String timingOfPaymentsOption;
	private java.lang.String timingOfPaymentsLastChanged;
	private java.lang.String originalTOPOption;
	private java.lang.Boolean displayTOPWarning;
	private java.lang.Boolean displayFinalYearWarning;
	private static final String[][] SETAWARDED_PROPERTY_BINDINGS = new String[][] {
		{"#{setAwarded.authCredentials.requiresAuth}", "true"},
		{"#{setAwarded.autoRefresh}", "false"},
		{"#{setAwarded.parameters.setAwarded.stud_crse_year_id_in}", "#{AwardDefaultviewView.stud_crse_year_id}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_fee}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_fee}"},
		{"#{setAwarded.parameters.setAwarded.award.assess_loan}", "#{AwardDefaultviewView.getAwarded.result.awarded.assess_loan}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_loan}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_loan}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_bursary}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_bursary}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_dep_grant}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_dep_grant}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_lpg}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_lpg}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_lpcg}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_lpcg}"},
		{"#{setAwarded.parameters.setAwarded.award.nmsb_init_expenses}", "#{AwardDefaultviewView.getAwarded.result.awarded.nmsb_init_expenses}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_nmsb}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_nmsb}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_spa}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_spa}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_sma}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_sma}"},
		{"#{setAwarded.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setAwarded.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{setAwarded.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:setAwarded_WSD"},
		{"#{setAwarded.parameters.setAwarded.award.calc_cesb}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_cesb}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_pgedpsych_grant}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_pgedpsych_grant}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_pgedpsych_fees}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_pgedpsych_fees}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_pgedpsych_qeps}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_pgedpsych_qeps}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_sag}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_sag}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_pgedpsych_grant_phd}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_pgedpsych_grant_phd}"},
		{"#{setAwarded.parameters.setAwarded.award.calc_pgedpsych_fees_phd}", "#{AwardDefaultviewView.getAwarded.result.awarded.calc_pgedpsych_fees_phd}"},
	};
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.checkdeferreddebt_wsd.CheckDeferredDebt1 checkDeferredDebt = null;
	private static final String[][] CHECKDEFERREDDEBT_PROPERTY_BINDINGS = new String[][] {
		{"#{checkDeferredDebt.authCredentials.authenticationMethod}", "1"},
		{"#{checkDeferredDebt.authCredentials.requiresAuth}", "true"},
		{"#{checkDeferredDebt.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Award.WSD:checkDeferredDebt_WSD"},
		{"#{checkDeferredDebt.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{checkDeferredDebt.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
	};
	private java.lang.Integer numberOfErrors;
	private java.lang.String combinedErrorMessage;
	/*************************************************************************************************************************************************
			private static final String[][] STATUSLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
				{ "#{StatusListProvider.object}", "#{AwardDefaultviewView.getAwardStatusMessages.result.statusList}" }, };
			private static final String[][] STATUSLISTPROVIDER2_PROPERTY_BINDINGS = new String[][] { { "#{StatusListProvider2.rowType}", "java.lang.String" },
				{ "#{StatusListProvider2.rowVariable}", "statusList" }, { "#{StatusListProvider2.rowIdBinding}", "#{statusList}" },
				{ "#{StatusListProvider2.array}", "#{AwardDefaultviewView.getAwardStatusMessages.result.statusList}" }, };
			private static final String[][] AWARDSTATUS_PROPERTY_BINDINGS = new String[][] {};

			 **************************************************************************************************************************************************/
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.setIsClientSideMessageRequested(false);
			this.setInvalidRemark(false);
			this.setCheckManPayments(true);
			this.getGetAwardMenuInfo().refresh();
			this.setStud_crse_year_id(this.getAward().getStud_crse_year_id());
			this.getGetDebtOnly().refresh();
			this.getCalculateAwardWrapper().getResult().setErrorMsg(new String[] {});

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.award.Award getAward() {
		if (award == null) {
			award = (com.webmethods.caf.award.Award) resolveExpression("#{Award}");
		}
		return award;
	}

	public java.lang.String getStud_ref_no() {
		return stud_ref_no;
	}

	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	public java.lang.String getStud_session_id() {
		return stud_session_id;
	}

	public void setStud_session_id(java.lang.String stud_session_id) {
		this.stud_session_id = stud_session_id;
	}

	public java.lang.String getStud_crse_year_id() {
		return stud_crse_year_id;
	}

	public void setStud_crse_year_id(java.lang.String stud_crse_year_id) {
		this.stud_crse_year_id = stud_crse_year_id;
	}

	public java.lang.Boolean getInvalidRemark() {
		return invalidRemark;
	}

	public void setInvalidRemark(java.lang.Boolean invalidRemark) {
		this.invalidRemark = invalidRemark;
	}

	public java.lang.Boolean getIsClientSideMessageRequested() {
		return isClientSideMessageRequested;
	}

	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	public java.lang.Boolean getCheckManPayments() {
		return checkManPayments;
	}

	public void setCheckManPayments(java.lang.Boolean checkedManPayments) {
		this.checkManPayments = checkedManPayments;
	}

	public com.webmethods.caf.award.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.award.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawardmenuinfo_wsd.GetAwardMenuInfo_WSC getGetAwardMenuInfo() {
		if (getAwardMenuInfo == null) {
			getAwardMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawardmenuinfo_wsd.GetAwardMenuInfo_WSC) resolveExpression("#{GetAwardMenuInfo}");
		}

		resolveDataBinding(GETAWARDMENUINFO_PROPERTY_BINDINGS, getAwardMenuInfo, "getAwardMenuInfo", false, false);
		return getAwardMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.GetAwarded_WSC getGetAwarded() {
		if (getAwarded == null) {
			getAwarded = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.GetAwarded_WSC) resolveExpression("#{GetAwarded}");
		}

		resolveDataBinding(GETAWARDED_PROPERTY_BINDINGS, getAwarded, "getAwarded", false, false);
		return getAwarded;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawardgeneralinfo_wsd.GetAwardGeneralInfo_WSC getGetAwardGeneralInfo() {
		if (getAwardGeneralInfo == null) {
			getAwardGeneralInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawardgeneralinfo_wsd.GetAwardGeneralInfo_WSC) resolveExpression(
					"#{GetAwardGeneralInfo}");
		}

		resolveDataBinding(GETAWARDGENERALINFO_PROPERTY_BINDINGS, getAwardGeneralInfo, "getAwardGeneralInfo", false, false);
		return getAwardGeneralInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtinfo_wsd.GetDebtInfo_WSC getGetDebtInfo() {
		if (getDebtInfo == null) {
			getDebtInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtinfo_wsd.GetDebtInfo_WSC) resolveExpression("#{GetDebtInfo}");
		}

		resolveDataBinding(GETDEBTINFO_PROPERTY_BINDINGS, getDebtInfo, "getDebtInfo", false, false);
		return getDebtInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.SetDebtInfo_WSC getSetDebtInfo() {
		if (setDebtInfo == null) {
			setDebtInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtinfo_wsd.SetDebtInfo_WSC) resolveExpression("#{SetDebtInfo}");
		}

		resolveDataBinding(SETDEBTINFO_PROPERTY_BINDINGS, setDebtInfo, "setDebtInfo", false, false);
		return setDebtInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getsuspendinfo_wsd.GetSuspendInfo_WSC getGetSuspendInfo() {
		if (getSuspendInfo == null) {
			getSuspendInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getsuspendinfo_wsd.GetSuspendInfo_WSC) resolveExpression("#{GetSuspendInfo}");
		}

		resolveDataBinding(GETSUSPENDINFO_PROPERTY_BINDINGS, getSuspendInfo, "getSuspendInfo", false, false);
		return getSuspendInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.GetValidationInfo_WSC getGetValidationInfo() {
		if (getValidationInfo == null) {
			getValidationInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.GetValidationInfo_WSC) resolveExpression("#{GetValidationInfo}");
		}

		resolveDataBinding(GETVALIDATIONINFO_PROPERTY_BINDINGS, getValidationInfo, "getValidationInfo", false, false);
		return getValidationInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.calculateawardwrapper_wsd.CalculateAwardWrapper_WSC getCalculateAwardWrapper() {
		if (calculateAwardWrapper == null) {
			calculateAwardWrapper = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.calculateawardwrapper_wsd.CalculateAwardWrapper_WSC) resolveExpression(
					"#{CalculateAwardWrapper}");
		}

		resolveDataBinding(CALCULATEAWARDWRAPPER_PROPERTY_BINDINGS, calculateAwardWrapper, "calculateAwardWrapper", false, false);
		return calculateAwardWrapper;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.SetAwarded_WSC getSetAwarded() {
		if (setAwarded == null) {
			setAwarded = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawarded_wsd.SetAwarded_WSC) resolveExpression("#{SetAwarded}");
		}

		resolveDataBinding(SETAWARDED_PROPERTY_BINDINGS, setAwarded, "setAwarded", false, false);
		return setAwarded;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.SetTotalDeferredDebt_WSC getSetTotalDeferredDebt() {
		if (setTotalDeferredDebt == null) {
			setTotalDeferredDebt = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settotalanddeferreddebt_wsd.SetTotalDeferredDebt_WSC) resolveExpression(
					"#{SetTotalDeferredDebt}");
		}

		resolveDataBinding(SETTOTALDEFERREDDEBT_PROPERTY_BINDINGS, setTotalDeferredDebt, "setTotalDeferredDebt", false, false);
		return setTotalDeferredDebt;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getnmsbdebtinfo_wsd.GetNmsbDebtInfo_WSC getGetNmsbDebtInfo() {
		if (getNmsbDebtInfo == null) {
			getNmsbDebtInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getnmsbdebtinfo_wsd.GetNmsbDebtInfo_WSC) resolveExpression("#{GetNmsbDebtInfo}");
		}

		resolveDataBinding(GETNMSBDEBTINFO_PROPERTY_BINDINGS, getNmsbDebtInfo, "getNmsbDebtInfo", false, false);
		return getNmsbDebtInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.SetNmsbTotalDeferredDebt_WSC getSetNmsbTotalDeferredDebt() {
		if (setNmsbTotalDeferredDebt == null) {
			setNmsbTotalDeferredDebt = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setnmsbtotalanddeferreddebt_wsd.SetNmsbTotalDeferredDebt_WSC) resolveExpression(
					"#{SetNmsbTotalDeferredDebt}");
		}

		resolveDataBinding(SETNMSBTOTALDEFERREDDEBT_PROPERTY_BINDINGS, setNmsbTotalDeferredDebt, "setNmsbTotalDeferredDebt", false, false);
		return setNmsbTotalDeferredDebt;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.SetAwardGiven_WSC getSetAwardGiven() {
		if (setAwardGiven == null) {
			setAwardGiven = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgiven_wsd.SetAwardGiven_WSC) resolveExpression("#{SetAwardGiven}");
		}

		resolveDataBinding(SETAWARDGIVEN_PROPERTY_BINDINGS, setAwardGiven, "setAwardGiven", false, false);
		return setAwardGiven;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgeneralinfo_wsd.SetAwardGeneralInfo_WSC getSetAwardGeneralInfo() {
		if (setAwardGeneralInfo == null) {
			setAwardGeneralInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setawardgeneralinfo_wsd.SetAwardGeneralInfo_WSC) resolveExpression(
					"#{SetAwardGeneralInfo}");
		}

		resolveDataBinding(SETAWARDGENERALINFO_PROPERTY_BINDINGS, setAwardGeneralInfo, "setAwardGeneralInfo", false, false);
		return setAwardGeneralInfo;
	}
	
	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.ValidateDupAwardNotice_WSC getValidateDuplicateAwardNotice() {
		if (validateDuplicateAwardNotice == null) {
			validateDuplicateAwardNotice = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.validateduplicateawardnotice_wsd.ValidateDupAwardNotice_WSC) resolveExpression(
					"#{ValidateDuplicateAwardNotice}");
		}

		resolveDataBinding(VALIDATEDUPLICATEAWARDNOTICE_PROPERTY_BINDINGS, validateDuplicateAwardNotice, "validateDuplicateAwardNotice", false, false);
		return validateDuplicateAwardNotice;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.processduplicaterequest_wsd.ProcessDuplicateRequest_WSC getProcessDuplicateRequest() {
		if (processDuplicateRequest == null) {
			processDuplicateRequest = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.processduplicaterequest_wsd.ProcessDuplicateRequest_WSC) resolveExpression(
					"#{ProcessDuplicateRequest}");
		}

		resolveDataBinding(PROCESSDUPLICATEREQUEST_PROPERTY_BINDINGS, processDuplicateRequest, "processDuplicateRequest", false, false);
		return processDuplicateRequest;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.GetPaymentTypeCount_WSC getGetPaymentTypeCount() {
		if (getPaymentTypeCount == null) {
			getPaymentTypeCount = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getpaymenttypecount_wsd.GetPaymentTypeCount_WSC) resolveExpression(
					"#{GetPaymentTypeCount}");
		}

		resolveDataBinding(GETPAYMENTTYPECOUNT_PROPERTY_BINDINGS, getPaymentTypeCount, "getPaymentTypeCount", false, false);
		return getPaymentTypeCount;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDebtstatusDDProvider() {
		if (debtstatusDDProvider == null) {
			debtstatusDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{DebtstatusDDProvider}");
		}

		resolveDataBinding(DEBTSTATUSDDPROVIDER_PROPERTY_BINDINGS, debtstatusDDProvider, "debtstatusDDProvider", false, false);
		return debtstatusDDProvider;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCalcErrorMsgProvider() {
		if (calcErrorMsgProvider == null) {
			calcErrorMsgProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{calcErrorMsgProvider}");
		}

		resolveDataBinding(CALCERRORMSGPROVIDER_PROPERTY_BINDINGS, calcErrorMsgProvider, "calcErrorMsgProvider", false, false);
		return calcErrorMsgProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAwardDDProvider() {
		if (awardDDProvider == null) {
			awardDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{AwardDDProvider}");
		}

		resolveDataBinding(AWARDDDPROVIDER_PROPERTY_BINDINGS, awardDDProvider, "awardDDProvider", false, false);
		return awardDDProvider;
	}
	
	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.GetAwardStatusMessages_WSC getGetAwardStatusMessages() {
		if (getAwardStatusMessages == null) {
			getAwardStatusMessages = (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatusmessages_wsd.GetAwardStatusMessages_WSC) resolveExpression(
					"#{GetAwardStatusMessages}");
		}

		resolveDataBinding(GETAWARDSTATUSMESSAGES_PROPERTY_BINDINGS, getAwardStatusMessages, "getAwardStatusMessages", false, false);
		return getAwardStatusMessages;
	}

	public com.webmethods.caf.AwardStatusTypes getAwardStatusTypes() {
		if (awardStatusTypes == null) {
			awardStatusTypes = (com.webmethods.caf.AwardStatusTypes) resolveExpression("#{AwardStatusTypes}");
		}

		resolveDataBinding(AWARDSTATUSTYPES_PROPERTY_BINDINGS, awardStatusTypes, "awardStatusTypes", false, false);
		return awardStatusTypes;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.GetAwardStatus_WSC getGetAwardStatus() {
		if (getAwardStatus == null) {
			getAwardStatus = (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.GetAwardStatus_WSC) resolveExpression("#{GetAwardStatus}");
		}

		resolveDataBinding(GETAWARDSTATUS_PROPERTY_BINDINGS, getAwardStatus, "getAwardStatus", false, false);
		return getAwardStatus;
	}
	
	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.UpdateAwardStatusNmsb_WSC getUpdateAwardStatusNmsb() {
		if (updateAwardStatusNmsb == null) {
			updateAwardStatusNmsb = (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.UpdateAwardStatusNmsb_WSC) resolveExpression(
					"#{UpdateAwardStatusNmsb}");
		}

		resolveDataBinding(UPDATEAWARDSTATUSNMSB_PROPERTY_BINDINGS, updateAwardStatusNmsb, "updateAwardStatusNmsb", false, false);
		return updateAwardStatusNmsb;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.GetDebtOnly_WSC getGetDebtOnly()  {
		if (getDebtOnly == null) {
		    getDebtOnly = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getdebtonly_wsd.GetDebtOnly_WSC)resolveExpression("#{GetDebtOnly}");
		}
	
	    resolveDataBinding(GETDEBTONLY_PROPERTY_BINDINGS, getDebtOnly, "getDebtOnly", false, false);
		return getDebtOnly;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtonly_wsd.SetDebtOnly_WSC getSetDebtOnly()  {
		if (setDebtOnly == null) {
		    setDebtOnly = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.setdebtonly_wsd.SetDebtOnly_WSC)resolveExpression("#{SetDebtOnly}");
		}
	
	    resolveDataBinding(SETDEBTONLY_PROPERTY_BINDINGS, setDebtOnly, "setDebtOnly", false, false);
		return setDebtOnly;
	}


	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.GetTimingOfPayments_WSC getGetTimingOfPayments()  {
		if (getTimingOfPayments == null) {
		    getTimingOfPayments = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.gettimingofpayments_wsd.GetTimingOfPayments_WSC)resolveExpression("#{GetTimingOfPayments}");
		}
	
	    resolveDataBinding(GETTIMINGOFPAYMENTS_PROPERTY_BINDINGS, getTimingOfPayments, "getTimingOfPayments", false, false);
		return getTimingOfPayments;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settimingofpayments_wsd.SetTimingOfPayments_WSC getSetTimingOfPayments()  {
		if (setTimingOfPayments == null) {
		    setTimingOfPayments = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.settimingofpayments_wsd.SetTimingOfPayments_WSC)resolveExpression("#{SetTimingOfPayments}");
		}
	
	    resolveDataBinding(SETTIMINGOFPAYMENTS_PROPERTY_BINDINGS, setTimingOfPayments, "setTimingOfPayments", false, false);
		return setTimingOfPayments;
	}
	
	/**
	 * Action method This method creates a client side error with data in the
	 * ClientSideError managed bean
	 * 
	 * @return null
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	/**
	 * Action method This method invokes the award calculation service
	 * 
	 * @return null
	 */
	public String calculateAward() {
		Boolean manualPaymentsExists = false;
		/*
		 * Performs a check for manual payments Only done if boolean value
		 * checkManPayments is true If manual payments do exist then service
		 * getPaymentTypeCount returns a count of greater than 0 If a manual
		 * payment exists then award should not be calculated User is given an
		 * option to calculate the award
		 */
		
			if (this.getCheckManPayments()) {
				this.getGetPaymentTypeCount().getParameters().getGetPaymentTypeCount().setInstallment_type_in("MN");
				this.getGetPaymentTypeCount().getParameters().getGetPaymentTypeCount().setStud_ref_no_in(this.getStud_ref_no());
				this.getGetPaymentTypeCount().getParameters().getGetPaymentTypeCount().setSession_code_in(this.getStud_session_id());
				this.getGetPaymentTypeCount().refresh();

				int payCount = Integer.parseInt(this.getGetPaymentTypeCount().getResult().getPayment_count_out());
				if (payCount > 0) {
					manualPaymentsExists = true;
					this.setCheckManPayments(false);
				}
			} else {
				this.setCheckManPayments(true);
			}

			/*
			 * Calculates award if no manual payment exists or manual payment does
			 * exist and user has decided to continue with the calculation anyway
			 */
			if (!manualPaymentsExists) {
				this.checkSuspendStatuses();
				this.validateChosenAward();
				if (!this.getInvalidRemark()) {
					this.getSetAwardGeneralInfo().refresh();
					this.getSetAwarded().refresh();
					this.getCalculateAwardWrapper().refresh();
					this.getGetAwardGeneralInfo().refresh();
					this.getGetAwarded().refresh();
					this.getGetDebtInfo().refresh();
					this.getGetNmsbDebtInfo().refresh();
					if (this.getGetAwardGeneralInfo().getResult().isSal_destination()) {
						this.buildErrorMessage("The student has Award Notice suppressed");
					}
					this.checkDeferredDebtWarning();
				} else {
					this.buildErrorMessage("This case has not been updated / calculated as you have entered an invalid remark");
				}
			}
			this.getGetAwardStatus().refresh();
			this.populateAwardStatusData();
			if (this.getNumberOfErrors()>0) {
				this.sendErrorMessage();
			}
			return null;
		
		
	}

	/**
	 * Action method This method requests a duplicate award notice to be issued
	 * to the student
	 * 
	 * @return null
	 */
	public String duplicateAwardNotice() {

		this.getValidateDuplicateAwardNotice().refresh();

		if (this.getValidateDuplicateAwardNotice().getResult().isIsValid()) {
			this.getProcessDuplicateRequest().refresh();
		} else {
			this.createMessage("Duplicate Award Notice", "warning", this.getValidateDuplicateAwardNotice().getResult().getValidationMessages()[0]);
		}

		return null;
	}

	/**
	 * Action method This method invokes the service that updates the values of
	 * the debt amounts
	 * 
	 * @return null
	 */
	public String updateDebt() {

		this.getSetTotalDeferredDebt().refresh();
		this.getGetDebtInfo().refresh();

		this.getSetNmsbTotalDeferredDebt().refresh();
		this.getGetNmsbDebtInfo().refresh();

		return null;
	}

	/**
	 * Action method This method invokes the service that updates the award
	 * given field
	 * 
	 * @return null
	 */
	public String updateAwardGiven() {
		this.getSetAwardGiven().refresh();
		this.refreshServices();

		return null;
	}
	
	/**
	 * Action Event Handler for the control with id='debtOnlybutton'
	 */
	public String debtOnlybutton_action() {

		this.getSetDebtOnly().getParameters().getSetDebtOnlyInput().setDebt_only_in(this.getSetDebtOnly().getParameters().getSetDebtOnlyInput().getDebt_only_in());
		this.getSetDebtOnly().refresh();
		this.refreshServices();


		return null;
	    
	}

	/**
	 * Action method This method refreshes the portlets services
	 * 
	 * @return null
	 */
	public String refreshServices() {
		this.getGetAwardMenuInfo().refresh();
		this.getGetValidationInfo().refresh();
		this.getGetAwarded().refresh();
		this.getGetDebtInfo().refresh();
		this.getGetAwardGeneralInfo().refresh();
		this.getGetDebtOnly().refresh();

		return null;
	}

	/**
	 * Action method This method sets the checkManPayments flag
	 * 
	 * @return null
	 */
	public String resetManPayments() {
		this.setCheckManPayments(true);
		return null;
	}

	/**
	 * Action method This method invokes the service for updating the awards
	 * general info
	 * 
	 * @return null
	 */
	public String updateGeneralInfo() {
		if (!this.getInvalidRemark()) {
			this.getSetAwardGeneralInfo().refresh();
		}
		this.refreshServices();

		return null;
	}

	/**
	 * Validator for the control with id='remarkAwardNotice'
	 */
	public void remarkAwardNotice_validator(javax.faces.context.FacesContext context, javax.faces.component.UIComponent component, java.lang.Object value) {
		String remark = (String) value;
		if (remark.length() > 500) {
			this.buildErrorMessage("The remark entered is more than 500 characters. Please reduce the number of characters. No changes have been saved");
			this.setInvalidRemark(true);
		} else {
			this.setInvalidRemark(false);
		}
	}

	/**
	 * This method is responsible for updating the portlets data items from the
	 * preferences, running the main getter services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			this.setStud_crse_year_id(this.getAward().getStud_crse_year_id());
			this.setStud_ref_no(this.getAward().getStud_ref_no());
			this.setStud_session_id(this.getAward().getStud_session_id());
		} catch (Exception e) {
			log(e);
		}
		if (this.isNotAsyncCall()) {
			this.getGetAwarded().refresh();
			this.getGetAwardGeneralInfo().refresh();
			this.retrieveTimingOfPayments();
			this.getGetDebtInfo().refresh();
			this.getGetNmsbDebtInfo().refresh();
			this.getGetDebtOnly().refresh();
			this.getScreenValidationInfo();
			this.populateAwardStatusData();
		}
	}
		
	private void getScreenValidationInfo() {
		this.getGetValidationInfo().refresh();
		Boolean tmpIsPgEdPsych = this.getGetValidationInfo().getResult().getUgpgGroup().getIsPgEdPsychGrantVisible();
		if (tmpIsPgEdPsych == true) {
			this.setIsPgEdPsych(true);
		}
		else {
			this.setIsPgEdPsych(false);
		}		
	}	

	private void populateAwardStatusData() {
		// Refresh List and student award status services
		this.getGetAwardStatusMessages().refresh();
		this.getGetAwardStatus().refresh();

		// Initialise Values
		this.getAwardStatusTypes().reset();

		// Copy list from result set to Award Status types bean.
		this.getAwardStatusTypes().setStatusList(Arrays.asList(this.getGetAwardStatusMessages().getResult().getStatusList()));
		this.getAwardStatusTypes().setDescList(Arrays.asList(this.getGetAwardStatusMessages().getResult().getDescList()));

		// Update elements to look different in UI screen.
		this.getAwardStatusTypes().getStatusList().set(4, "Assessed(NMT)");
		this.getAwardStatusTypes().getStatusList().set(7, "Rejected(SYS)");

		com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.getawardstatus_wsd.studAwardStatus[] studAwardStatus = this.getGetAwardStatus().getResult()
				.getStudAwardStatus();

		try {
			// for display purpose change award status 4 and 7 to
			// ASSESSED("NMT") and REJECTED("SYS")
			for (int i = 0; i < studAwardStatus.length; i++) {
				if (studAwardStatus[i].getAward_status_message_id().equalsIgnoreCase("4")) {
					studAwardStatus[i].setStatus("Assessed(NMT)");
				}
				if (studAwardStatus[i].getAward_status_message_id().equalsIgnoreCase("7")) {
					studAwardStatus[i].setStatus("Rejected(SYS)");
				}
			}

			for (int i = 0; i < studAwardStatus.length; i++) {

				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("LOAN")) {
					this.getAwardStatusTypes().setLoan(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("FEES")) {
					this.getAwardStatusTypes().setFees(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("BURSARY")) {
					this.getAwardStatusTypes().setBursary(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("DEPENDANTS GRANT")) {
					this.getAwardStatusTypes().setDepGrant(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("LONE PARENT GRANT")) {
					this.getAwardStatusTypes().setLpGrant(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("NURSING AND MIDWIFERY BURSARY")) {
					this.getAwardStatusTypes().setNmsbBursary(studAwardStatus[i].getStatus());					
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("PARAMEDIC, NURSING AND MIDWIFERY BURSARY")) {
					this.getAwardStatusTypes().setNmsbBursary(studAwardStatus[i].getStatus());					
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("DEPENDANTS ALLOWANCE")) {
					this.getAwardStatusTypes().setNmsbDepAllow(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("SINGLE PARENTS ALLOWANCE")) {
					this.getAwardStatusTypes().setNmsbSPAllow(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("CHILDCARE ALLOWANCE FOR PARENTS")) {
					this.getAwardStatusTypes().setNmsbChildcareAllow(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("CARE EXPERIENCED BURSARY")) {
					this.getAwardStatusTypes().setCareExpBursary(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("PGEDG")) {
					this.getAwardStatusTypes().setPgEdPsychGrant(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("PGEDF")) {
					this.getAwardStatusTypes().setPgEdPsychFees(studAwardStatus[i].getStatus());
				}				
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("PGEDGP")) {
					this.getAwardStatusTypes().setPgEdPsychGrantPhd(studAwardStatus[i].getStatus());
				}
				if (studAwardStatus[i].getAward_type().equalsIgnoreCase("PGEDFP")) {
					this.getAwardStatusTypes().setPgEdPsychFeesPhd(studAwardStatus[i].getStatus());
				}				
			}
		}

		catch (Exception e) {
			log("No data to display");
		}

		this.getAwardStatusTypes().setDescription("");
		for (int i = 1; i < this.getAwardStatusTypes().getStatusList().size(); i++) {

			this.getAwardStatusTypes().setDescription(this.getAwardStatusTypes().getDescription() + this.getAwardStatusTypes().getStatusList().get(i).toUpperCase() + "\n");
			this.getAwardStatusTypes().setDescription(this.getAwardStatusTypes().getDescription() + this.getAwardStatusTypes().getDescList().get(i) + "\n");
		}

	}

	/**
	 * This method is responsible for resetting the shared messaging data and
	 * clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage("");
		this.getProcessDuplicateRequest().getResult().setError_boolean("false");
		this.getProcessDuplicateRequest().getResult().setError_text("");
		this.setIsClientSideMessageRequested(false);
		this.setCombinedErrorMessage("");
		this.setNumberOfErrors(0);
	}

	/**
	 * This methods gets the students suspend info and issues a notification if
	 * the student has any suspend present
	 */
	private void checkSuspendStatuses() {
		this.getGetSuspendInfo().refresh();
		if (this.getGetSuspendInfo().getResult().isIsSuspendPresent()) {
			this.buildErrorMessage("Please Note : All or part of this students record is suspended. ");
		}
	}

	/**
	 * This method validates the chosen awards made by the user and issues a
	 * notification if it revokes any
	 */
	private void validateChosenAward() {
		com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getawarded_wsd.Awarded awarded = this.getGetAwarded().getResult().getAwarded();
		com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.NMSBGroup nmsb = this.getGetValidationInfo().getResult().getNmsbGroup();
		com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.getvalidationinfo_wsd.UgPgGroup ugpg = this.getGetValidationInfo().getResult().getUgpgGroup();
		String validationMessages = "";
		ArrayList<String> revoking = new ArrayList<String>();
		if (!awarded.getPrev_study_ineligible()){
			/*
				if (awarded.getCalc_fee() && !ugpg.getIsTuitionFeesVisible() ) {			
					this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_fee(false);
					revoking.add("Fees");
				}*/
			
			if (awarded.getAssess_loan() && !ugpg.getIsAssesLoanVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setAssess_loan(false);
				revoking.add("Loan Assessment");
			}
			if (awarded.getCalc_loan() && !ugpg.getIsStudentLoanVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_loan(false);
				revoking.add("Student Loan");
			}
			if (awarded.getCalc_bursary() && !ugpg.getIsBursaryVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_bursary(false);
				revoking.add("Bursary");
			}
			if (awarded.getCalc_sma() && !ugpg.getIsSMAVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_sma(false);
				revoking.add("SMA");
			}
			if (awarded.getCalc_lpg() && !ugpg.getIsLPGVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_lpg(false);
				revoking.add("Lone Parent Grant");
			}
			if (awarded.getCalc_cesb() && !ugpg.getIsCESBVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_cesb(false);
				revoking.add("Care Experienced Student Bursary");
			}
			if (awarded.getCalc_sag() && !ugpg.getIsSAGVisable()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_sag(false);
				revoking.add("Summer Accommodation Grant");
			}
			if (awarded.getCalc_pgedpsych_fees() && !ugpg.getIsPgEdPsychFeesVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_pgedpsych_fees(false);
				revoking.add("MSC Fees Grant");
			}
			if (awarded.getCalc_pgedpsych_grant() && !ugpg.getIsPgEdPsychGrantVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_pgedpsych_grant(false);
				revoking.add("Educational Psychology Living Costs Grant");
			}		
			if (awarded.getCalc_pgedpsych_fees_phd() && !ugpg.getIsPgEdPsychFeesVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_pgedpsych_fees_phd(false);
				revoking.add("PhD Fees Grant");
			}
			if (awarded.getCalc_pgedpsych_grant_phd() && !ugpg.getIsPgEdPsychGrantVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_pgedpsych_grant_phd(false);
				revoking.add("PhD Educational Psychology Living Costs Grant");
			}				
			
			if (awarded.getCalc_lpcg() && !ugpg.getIsLPCGVisible() && !nmsb.getIsCAPVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_lpcg(false);
				if (this.getGetValidationInfo().getResult().getAvailableGroups().getIsUgPgGroupVisible()) {
					revoking.add("Lone Parent Child Care Grant");
				} else {
					revoking.add("Childcare Allowance For Parents");
				}
			}
			if (awarded.getCalc_dep_grant() && !ugpg.getIsDependantsAllowanceVisible() && !nmsb.getIsDependantsAllowanceVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_dep_grant(false);
				revoking.add("Dependants Grant");
			}
			if (awarded.getCalc_nmsb() && !nmsb.getIsNMSBVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_nmsb(false);
				revoking.add("NMSB");
			}
			if (awarded.getNmsb_init_expenses() && !nmsb.getIsInitialExpensesVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setNmsb_init_expenses(false);
				revoking.add("Initial Expenses");
			}
			if (awarded.getCalc_spa() && !nmsb.getIsSPAVisible()) {
				this.getSetAwarded().getParameters().getSetAwarded().getAward().setCalc_spa(false);
				revoking.add("Single Parents Allowance");
			}
		}

		if (revoking.size() == 0) {
			return;
		} else if (revoking.size() > 1) {
			for (String revoke : revoking) {
				validationMessages = validationMessages + revoke + ", ";
			}
		} else {
			validationMessages = (String) revoking.get(0);
		}
		this.buildErrorMessage("The student is not entitled to the following award types : " + validationMessages + ". They have been revoked");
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
	 * Action Event Handler for the control with id='showAwardStatusMessages'
	 */
	public String showAwardStatusMessages_action() {
		return null;
	}

	/**
	 * Action Event Handler for the control with id='updateAwardStatus'
	 */
	public String updateAwardStatus_action() {

		com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.updateAwardStatus updateAwardStatus = this.getUpdateAwardStatus().getParameters()
				.getUpdateAwardStatus();

		updateAwardStatus.setUser_id_in(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		updateAwardStatus.setStud_crse_year_id_in(this.stud_crse_year_id);

		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getFees() != null && this.getAwardStatusTypes().getFees().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setFees_in("" + i);
				break;
			}
		}

		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getLoan() != null && this.getAwardStatusTypes().getLoan().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setLoan_in("" + i);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getBursary() != null && this.getAwardStatusTypes().getBursary().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setBursary_in("" + i);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getLpGrant() != null && this.getAwardStatusTypes().getLpGrant().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setLp_grant_in("" + i);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getDepGrant() != null && this.getAwardStatusTypes().getDepGrant().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setDep_grant_in("" + i);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getCareExpBursary() != null && this.getAwardStatusTypes().getCareExpBursary().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setCare_exp_bursary_in("" + i);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getPgEdPsychGrant() != null && this.getAwardStatusTypes().getPgEdPsychGrant().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setCalc_pgedpsych_grant_in("" + i);
				// Reset PhD Award				
				updateAwardStatus.setCalc_pgedpsych_fees_phd_in(null);
				updateAwardStatus.setCalc_pgedpsych_grant_phd_in(null);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getPgEdPsychFees() != null && this.getAwardStatusTypes().getPgEdPsychFees().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setCalc_pgedpsych_fees_in("" + i);
				// Reset PhD Award				
				updateAwardStatus.setCalc_pgedpsych_fees_phd_in(null);
				updateAwardStatus.setCalc_pgedpsych_grant_phd_in(null);
				break;
			}
		}		

		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getPgEdPsychGrantPhd() != null && this.getAwardStatusTypes().getPgEdPsychGrantPhd().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setCalc_pgedpsych_grant_phd_in("" + i);
				// Reset MSc Award
				updateAwardStatus.setCalc_pgedpsych_grant_in(null);
				updateAwardStatus.setCalc_pgedpsych_fees_in(null);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getPgEdPsychFeesPhd() != null && this.getAwardStatusTypes().getPgEdPsychFeesPhd().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatus.setCalc_pgedpsych_fees_phd_in("" + i);
				// Reset MSc Award
				updateAwardStatus.setCalc_pgedpsych_grant_in(null);
				updateAwardStatus.setCalc_pgedpsych_fees_in(null);
				break;
			}
		}		
		

		this.getUpdateAwardStatus().refresh();

		return null;
	}

	public com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.UpdateAwardStatus_WSC getUpdateAwardStatus() {
		if (updateAwardStatus == null) {
			updateAwardStatus = (com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatus_wsd.UpdateAwardStatus_WSC) resolveExpression(
					"#{UpdateAwardStatus}");
		}

		resolveDataBinding(UPDATEAWARDSTATUS_PROPERTY_BINDINGS, updateAwardStatus, "updateAwardStatus", false, false);
		return updateAwardStatus;
	}

	/**
	 * Action Event Handler for the control with id='updateAwardStatusNmsb'
	 */
	public String updateAwardStatusNmsb_action() {

		com.webmethods.caf.wsclient.steps_ui_student.awardstatus.wsd.updateawardstatusnmsb_wsd.updateAwardStatusNmsb updateAwardStatusNmsb = this.getUpdateAwardStatusNmsb()
				.getParameters().getUpdateAwardStatusNmsb();

		updateAwardStatusNmsb.setUser_id_in(this.getFacesContext().getExternalContext().getUserPrincipal().getName().toUpperCase());
		updateAwardStatusNmsb.setStud_crse_year_id_in(this.stud_crse_year_id);

		// Convert Award Status Strings to associated number and store in input parameters.

		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getFees().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatusNmsb.setNmsb_fees_in("" + i);
				break;
			}
		}
		
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getNmsbBursary().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatusNmsb.setNmsbbursary_in("" + i);
				break;
			}
		}

		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getNmsbDepAllow().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatusNmsb.setNmsb_dep_allow_in("" + i);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getNmsbSPAllow().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatusNmsb.setNmsb_sp_allow_in("" + i);
				break;
			}
		}
		for (int i = 0; i < this.getAwardStatusTypes().getStatusList().size(); i++) {
			if (this.getAwardStatusTypes().getNmsbChildcareAllow().equalsIgnoreCase(this.getAwardStatusTypes().getStatusList().get(i))) {
				updateAwardStatusNmsb.setNmsb_childcare_allow_in("" + i);
				break;
			}
		}

		this.getUpdateAwardStatusNmsb().refresh();

		return null;

	}
	
	/**
	 * This utility method returns if the current request is an asynchronous request
	 * 
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

	public java.lang.Boolean getIsPgEdPsych()  {
		
		return isPgEdPsych;
	}

	public void setIsPgEdPsych(java.lang.Boolean isPgEdPsych)  {
		this.isPgEdPsych = isPgEdPsych;
	}

	public java.lang.String getTimingOfPaymentsOption()  {
		
		return timingOfPaymentsOption;
	}

	public void setTimingOfPaymentsOption(java.lang.String timingOfPaymentsOption)  {
		this.timingOfPaymentsOption = timingOfPaymentsOption;
	}

	public java.lang.String getTimingOfPaymentsLastChanged()  {
		
		return timingOfPaymentsLastChanged;
	}

	public void setTimingOfPaymentsLastChanged(java.lang.String timingOfPaymentsLastChanged)  {
		this.timingOfPaymentsLastChanged = timingOfPaymentsLastChanged;
	}

	public java.lang.Boolean getDisplayTOPWarning()  {
		
		return displayTOPWarning;
	}

	public void setDisplayTOPWarning(java.lang.Boolean displayTOPWarning)  {
		this.displayTOPWarning = displayTOPWarning;
	}

	public java.lang.String getOriginalTOPOption()  {
		
		return originalTOPOption;
	}

	public void setOriginalTOPOption(java.lang.String originalTOPOption)  {
		this.originalTOPOption = originalTOPOption;
	}	
		
	private void retrieveTimingOfPayments() {
		this.setDisplayTOPWarning(false); // Initialise flag for displaying pop-up 
		this.getGetTimingOfPayments().refresh(); // Call service to retrieve TOP values from DB
		this.setTimingOfPaymentsRadioBox(); // Populate UI variable with TOP Option
		this.setTimingOfPaymentsLastChanged(this.getGetTimingOfPayments().getResult().getTop_changed()); // Populate UI variable with TOP Last Changed
		this.setOriginalTOPOption(this.getGetTimingOfPayments().getResult().getTop_option()); // Track original value from DB to determine when it's modified
	}
	
	private void updateTimingOfPayments() {
		this.getSetTimingOfPayments().getParameters().getSetTimingOfPayments().setStud_session_id(this.getStud_session_id());
		this.getSetTimingOfPayments().getParameters().getSetTimingOfPayments().setTop_option(this.getTimingOfPaymentsRadioBox());
		this.getSetTimingOfPayments().refresh(); // Call service to update TOP values in DB	
		this.setTimingOfPaymentsLastChanged(this.getSetTimingOfPayments().getResult().getTop_changed()); // Update UI variable for TOP Last Changed
		this.setOriginalTOPOption(this.getTimingOfPaymentsOption()); // Update variable used to track when TOP option is different from DB value
	}
	
	/**
	 * Action Event Handler for the control with id='confirmChangeInstalmentScheduleButton'
	 */
	public String updateTimingOfPaymentsNoWarningsButton() {		
		this.setDisplayTOPWarning(false);		
		this.updateTimingOfPayments();
		this.retrieveTimingOfPayments();
	    return null;
	}

	/*
	 * Used to determine if the installment schedule has previously been changed from monthly to course term installments or vice versa 
	 */
	private boolean hasInstalmentSchedulePreviouslyBeenChanged() {
		// If TOP Last Changed Date has a value and a different TOP Option has been selected, return true to indicate warning to be displayed
		if (this.getTimingOfPaymentsLastChanged() != null
				&& !this.getTimingOfPaymentsOption().equalsIgnoreCase(this.getOriginalTOPOption())) {
			return true;
		}		
		return false;
	}
	
	/**
	 * Action Event Handler for the control with id='updateTimingOfPaymentsWarningsCheckButton'
	 */
	public String updateTimingOfPaymentsWarningsCheckButton() {	        
	    
	    if (hasInstalmentSchedulePreviouslyBeenChanged()) {
	    	this.setDisplayTOPWarning(true); // Display a warning message because TOP has previously been changed
	    }
	    else {
	    	this.setDisplayTOPWarning(false);
	    	
	    	if (!this.getTimingOfPaymentsOption().equalsIgnoreCase(this.getOriginalTOPOption())) {	    		
	    		updateTimingOfPaymentsNoWarningsButton(); // Update TOP without showing a warning message
	    	}	    	
	    }		
	    return null;
	}
	
	private void setTimingOfPaymentsRadioBox() {
		// If the option is null, set to D for DefaultInstallments
		if (this.getGetTimingOfPayments().getResult().getTop_option() == null) {
			this.setTimingOfPaymentsOption("D");
		} else {
			this.setTimingOfPaymentsOption(this.getGetTimingOfPayments().getResult().getTop_option());
		}
	}
	
	private String getTimingOfPaymentsRadioBox() {
		if (this.getTimingOfPaymentsOption().equalsIgnoreCase("D")) {
			return null;
		}else {
			return this.getTimingOfPaymentsOption();
		}
	}

	public java.lang.Boolean getDisplayFinalYearWarning()  {
		
		return displayFinalYearWarning;
	}

	public void setDisplayFinalYearWarning(java.lang.Boolean displayFinalYearWarning)  {
		this.displayFinalYearWarning = displayFinalYearWarning;
	}

	/**
	 * for students with 12 month schedule for whom TOP is relevant and in their final year, a warning is shown before calc
	 */
	
	public void checkFinalYearBeforeCalc(){
		if (this.getGetTimingOfPayments().getResult().getFinal_year().equals("Y")&&this.getValidationInfo.getResult().getUgpgGroup().getIsTOPVisible().equals(true)) {
			this.setDisplayFinalYearWarning(true);
		}else {
			this.calculateAward();
		}
	}

	/**
	 * Action Event Handler for the control with id='ignoreFinalYearWarningButton'
	 */
	public String ignoreFinalYearWarningButton_action() {
		this.setDisplayFinalYearWarning(false);
	    this.calculateAward();
	    
	    return null;
	}

	/**
	 * Action Event Handler for the control with id='finalYearNoButton'
	 */
	public String finalYearNoButton_action() {
		this.setDisplayFinalYearWarning(false);
	    
	    return null;
	}
	
public void buildErrorMessage (String newMessage) {
		
		this.setNumberOfErrors(this.getNumberOfErrors() + 1);
		
		this.setCombinedErrorMessage(this.getCombinedErrorMessage() + this.getNumberOfErrors() + ") " + newMessage );
		
	}
	
	public void sendErrorMessage () {
		
		if (this.getNumberOfErrors()>1) {
			this.createMessage("Award", "warning", "This award has generated " + this.getNumberOfErrors() + " errors. " + this.getCombinedErrorMessage());
		}else {
			this.createMessage("Award", "warning", this.getCombinedErrorMessage());
		}
	}

	public void checkDeferredDebtWarning () {
		this.getCheckDeferredDebt().getParameters().getCheckDeferredDebt().setStudRefNo(this.getStud_ref_no());
		this.getCheckDeferredDebt().getParameters().getCheckDeferredDebt().setStudCrseYrId(this.getStud_crse_year_id());
		this.checkDeferredDebt.refresh();
		if (this.checkDeferredDebt.getResult().getHasPotentialUnrecoveredDebt().equals(true)) {
			this.buildErrorMessage("An error may have occurred with the calculation - check instalments page on all course records to ensure student awarded correctly. If unsure check with manager.");
		}
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.checkdeferreddebt_wsd.CheckDeferredDebt1 getCheckDeferredDebt()  {
		if (checkDeferredDebt == null) {
		    checkDeferredDebt = (com.webmethods.caf.is.wsclient.steps_ui_student.award.wsd.checkdeferreddebt_wsd.CheckDeferredDebt1)resolveExpression("#{CheckDeferredDebt}");
		}
	
	    resolveDataBinding(CHECKDEFERREDDEBT_PROPERTY_BINDINGS, checkDeferredDebt, "checkDeferredDebt", false, false);
		return checkDeferredDebt;
	}

	public java.lang.Integer getNumberOfErrors()  {
		
		return numberOfErrors;
	}

	public void setNumberOfErrors(java.lang.Integer numberOfErrors)  {
		this.numberOfErrors = numberOfErrors;
	}

	public java.lang.String getCombinedErrorMessage()  {
		
		return combinedErrorMessage;
	}

	public void setCombinedErrorMessage(java.lang.String combinedErrorMessage)  {
		this.combinedErrorMessage = combinedErrorMessage;
	}
	
}