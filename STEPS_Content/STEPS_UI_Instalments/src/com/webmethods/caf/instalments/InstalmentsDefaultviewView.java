package com.webmethods.caf.instalments;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.Award;

/**
 * @author Mike
 *
 */
public class InstalmentsDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.instalments.Instalments instalments = null;
	private java.lang.String stud_ref_no;
	private java.lang.String awardReportFileName;
	private java.lang.String awardReportPathName;
	private java.lang.Boolean reportGenerated;
	private java.lang.Boolean generateAwardReport;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.Boolean isAdhoc;
	private java.lang.Boolean awardPopulated = false;

	private com.webmethods.caf.instalments.ClientSideError clientSideError = null;
	private java.util.ArrayList<com.webmethods.caf.instalments.AwardInstalment> awardInstalments = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getloanawarddetails_wsd.GetLoanAwardDetails_WSC getLoanAwardDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getcontributiondetails_wsd.GetContDets_WSC getContributionDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getStudCrseYearPkeys = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_awardreport_wsd.Get_awardReport_WSC get_awardReport = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.Get_configData_WSC get_configData = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.GetAwardInstalments_WSC getAwardInstalments = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.createawardreport_wsd.CreateAwardReport_WSC createAwardReport = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider loanAwardedProvider = null;
	private com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider awardInstalmentsProvider = null;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] LOANAWARDEDPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{loanAwardedProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getloanawarddetails_wsd.LoanAwarded" },
			{ "#{loanAwardedProvider.rowVariable}", "loanAwarded" }, { "#{loanAwardedProvider.array}", "#{InstalmentsDefaultviewView.getLoanAwardDetails.result.loanAwarded}" }, };
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] AWARDINSTALMENTS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] AWARDINSTALMENTSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{awardInstalmentsProvider.rowType}", "com.webmethods.caf.instalments.AwardInstalment" }, { "#{awardInstalmentsProvider.rowVariable}", "awardInstalment" },
			{ "#{awardInstalmentsProvider.rowIdBinding}", "#{awardInstalment.rowId}" }, { "#{awardInstalmentsProvider.list}", "#{InstalmentsDefaultviewView.awardInstalments}" },
			{ "#{awardInstalmentsProvider.parentIdBinding}", "#{awardInstalment.parentRowId}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS = new String[][] { { "#{getStudCrseYearPkeys.authCredentials.requiresAuth}", "true" },
			{ "#{getStudCrseYearPkeys.parameters.getStudCrseYearPkeys.stud_crse_year_id_in}", "#{InstalmentsDefaultviewView.instalments.stud_crse_year_id}" },
			{ "#{getStudCrseYearPkeys.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Shared.WSD:getStudCrseYearPKeys_WSD" },
			{ "#{getStudCrseYearPkeys.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudCrseYearPkeys.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETLOANAWARDDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getLoanAwardDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getLoanAwardDetails.parameters.getLoanAwardDetails.stud_crse_year_id_in}", "#{InstalmentsDefaultviewView.instalments.stud_crse_year_id}" },
			{ "#{getLoanAwardDetails.autoRefresh}", "false" }, { "#{getLoanAwardDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getLoanAwardDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getLoanAwardDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Instalments.WSD:getLoanAwardDetails_WSD" }, };
	private static final String[][] GETCONTRIBUTIONDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getContributionDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getContributionDetails.autoRefresh}", "false" },
			{ "#{getContributionDetails.parameters.getContributionDetails.stud_crse_year_id_in}", "#{InstalmentsDefaultviewView.instalments.stud_crse_year_id}" },
			{ "#{getContributionDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Instalments.WSD:getContributionDetails_WSD" },
			{ "#{getContributionDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getContributionDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETAWARDINSTALMENTS_PROPERTY_BINDINGS = new String[][] { { "#{getAwardInstalments.authCredentials.requiresAuth}", "true" },
			{ "#{getAwardInstalments.parameters.getAwardInstalments.stud_crse_year_id_in}", "#{InstalmentsDefaultviewView.instalments.stud_crse_year_id}" },
			{ "#{getAwardInstalments.autoRefresh}", "false" }, { "#{getAwardInstalments.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAwardInstalments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAwardInstalments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Instalments.WSD:getAwardInstalments_WSD" }, };
	private static final String[][] GET_CONFIGDATA_PROPERTY_BINDINGS = new String[][] { { "#{get_configData.authCredentials.requiresAuth}", "true" },
			{ "#{get_configData.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Instalments.WSD:get_configData_WSD" },
			{ "#{get_configData.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{get_configData.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] CREATEAWARDREPORT_PROPERTY_BINDINGS = new String[][] { { "#{createAwardReport.authCredentials.requiresAuth}", "true" },
			{ "#{createAwardReport.parameters.createAwardReport.stud_crse_year_id}", "#{InstalmentsDefaultviewView.instalments.stud_crse_year_id}" },
			{ "#{createAwardReport.parameters.createAwardReport.templateDir}", "#{InstalmentsDefaultviewView.get_configData.result.template}" },
			{ "#{createAwardReport.parameters.createAwardReport.pdfDir}", "#{InstalmentsDefaultviewView.get_configData.result.path}" },
			{ "#{createAwardReport.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{createAwardReport.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createAwardReport.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Instalments.WSD:createAwardReport_WSD" }, };
	private static final String[][] GET_AWARDREPORT_PROPERTY_BINDINGS = new String[][] { { "#{get_awardReport.authCredentials.requiresAuth}", "true" },
			{ "#{get_awardReport.parameters.get_awardReport.stud_crse_year_id}", "#{InstalmentsDefaultviewView.instalments.stud_crse_year_id}" },
			{ "#{get_awardReport.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Instalments.WSD:get_awardReport_WSD" },
			{ "#{get_awardReport.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{get_awardReport.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {

			this.getGetStudCrseYearPkeys().refresh();
			this.setStud_ref_no(this.getGetStudCrseYearPkeys().getResult().getStud_ref_no());
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/**
	 * getInstalments() - gets instalments
	 * 
	 * @return - com.webmethods.caf.instalments.Instalments
	 */
	public com.webmethods.caf.instalments.Instalments getInstalments() {
		if (instalments == null) {
			instalments = (com.webmethods.caf.instalments.Instalments) resolveExpression("#{Instalments}");
		}
		return instalments;
	}

	/**
	 * getStud_ref_no() - gets student reference number
	 * 
	 * @return - String
	 */
	public java.lang.String getStud_ref_no() {
		return stud_ref_no;
	}

	/**
	 * setStud_ref_no() - set the student reference number
	 * 
	 * @param String
	 *            - stud_ref_no
	 */
	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	/**
	 * getAwardReportFileName() - gets award report file name
	 * 
	 * @return String - awardReportFileName
	 */
	public java.lang.String getAwardReportFileName() {

		return awardReportFileName;
	}

	/**
	 * setAwardReportFileName() - sets award report file name
	 * 
	 * @param String
	 *            - awardReportFileName
	 */
	public void setAwardReportFileName(java.lang.String awardReportFileName) {
		this.awardReportFileName = awardReportFileName;
	}

	/**
	 * getAwardReportPathName() - get award report path name
	 * 
	 * @return String - awardReportPathName
	 */
	public java.lang.String getAwardReportPathName() {
		return awardReportPathName;
	}

	/**
	 * setAwardReportPathName() - set award report path name
	 * 
	 * @param String
	 *            - awardReportPathName
	 */
	public void setAwardReportPathName(java.lang.String awardReportPathName) {
		this.awardReportPathName = awardReportPathName;
	}

	/**
	 * getGenerateAwardReport() - get generate award report
	 * 
	 * @return Boolean - generateAwardReport
	 */
	public java.lang.Boolean getGenerateAwardReport() {
		return generateAwardReport;
	}

	/**
	 * setGenerateAwardReport() - set generate award report
	 * 
	 * @param Boolean
	 *            - generateAwardReport
	 */
	public void setGenerateAwardReport(java.lang.Boolean generateAwardReport) {
		this.generateAwardReport = generateAwardReport;
	}

	/**
	 * getIsClientSideMessageRequested() - get is client side message requested
	 * 
	 * @return Boolean - isClientSideMessageRequested
	 */
	public java.lang.Boolean getIsClientSideMessageRequested() {
		return isClientSideMessageRequested;
	}

	/**
	 * setIsClientSideMessageRequested() - set is client side message requested
	 * 
	 * @param Boolean
	 *            - isClientSideMessageRequested
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	/**
	 * getReportGenerated() - get report generated
	 * 
	 * @return Boolean - reportGenerated
	 */
	public java.lang.Boolean getReportGenerated() {
		return reportGenerated;
	}

	/**
	 * setReportGenerated() - set report generated
	 * 
	 * @param Boolean
	 *            - reportGenerated
	 */
	public void setReportGenerated(java.lang.Boolean reportGenerated) {
		this.reportGenerated = reportGenerated;
	}

	/**
	 * getClientSideError() - get client side error
	 * 
	 * @return com.webmethods.caf.instalments.ClientSideError - clientSideError
	 */
	public com.webmethods.caf.instalments.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.instalments.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	/**
	 * getAwardInstalments() - get award instalments
	 * 
	 * @return java.util.ArrayList<com.webmethods.caf.instalments.AwardInstalment> - awardInstalments
	 */
	public java.util.ArrayList<com.webmethods.caf.instalments.AwardInstalment> getAwardInstalments() {
		if (awardInstalments == null) {
			awardInstalments = new java.util.ArrayList<com.webmethods.caf.instalments.AwardInstalment>();
		}

		resolveDataBinding(AWARDINSTALMENTS_PROPERTY_BINDINGS, awardInstalments, "awardInstalments", false, false);
		return awardInstalments;
	}

	/**
	 * getCreateErrorTag() - get create error tag Web Service
	 * 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC
	 *         - createErrorTag
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	/**
	 * getGetStudCrseYearPkeys() - get student course year pkeys Web Service
	 * 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.
	 *         GetStudCrseYearPkeys_WSC - getStudCrseYearPkeys
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC getGetStudCrseYearPkeys() {
		if (getStudCrseYearPkeys == null) {
			getStudCrseYearPkeys = (com.webmethods.caf.is.wsclient.steps_ui_student.shared.wsd.getstudcrseyearpkeys_wsd.GetStudCrseYearPkeys_WSC) resolveExpression(
					"#{GetStudCrseYearPkeys}");
		}

		resolveDataBinding(GETSTUDCRSEYEARPKEYS_PROPERTY_BINDINGS, getStudCrseYearPkeys, "getStudCrseYearPkeys", false, false);
		return getStudCrseYearPkeys;
	}

	/**
	 * getGetLoanAwardDetails() - get loan award details Web Service
	 * 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getloanawarddetails_wsd.
	 *         GetLoanAwardDetails_WSC - getLoanAwardDetails
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getloanawarddetails_wsd.GetLoanAwardDetails_WSC getGetLoanAwardDetails() {
		if (getLoanAwardDetails == null) {
			getLoanAwardDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getloanawarddetails_wsd.GetLoanAwardDetails_WSC) resolveExpression(
					"#{GetLoanAwardDetails}");
		}

		resolveDataBinding(GETLOANAWARDDETAILS_PROPERTY_BINDINGS, getLoanAwardDetails, "getLoanAwardDetails", false, false);
		return getLoanAwardDetails;
	}

	/**
	 * getGetContributionDetails() - get contribution details Web Service
	 * 
	 * @return com.webmethods.caf.is.sclient.steps_ui_student.instalments.wsd.getcontributiondetails_wsd.GetContDets_WSC
	 *         - getContributionDetails
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getcontributiondetails_wsd.GetContDets_WSC getGetContributionDetails() {
		if (getContributionDetails == null) {
			getContributionDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getcontributiondetails_wsd.GetContDets_WSC) resolveExpression(
					"#{GetContributionDetails}");
		}

		resolveDataBinding(GETCONTRIBUTIONDETAILS_PROPERTY_BINDINGS, getContributionDetails, "getContributionDetails", false, false);
		return getContributionDetails;
	}

	/**
	 * getGetAwardInstalments() - get award instalments Web Service
	 * 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.
	 *         GetAwardInstalments_WSC - getAwardInstalments
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.GetAwardInstalments_WSC getGetAwardInstalments() {
		if (getAwardInstalments == null) {
			getAwardInstalments = (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.GetAwardInstalments_WSC) resolveExpression(
					"#{GetAwardInstalments}");
		}

		resolveDataBinding(GETAWARDINSTALMENTS_PROPERTY_BINDINGS, getAwardInstalments, "getAwardInstalments", false, false);
		return getAwardInstalments;
	}

	/**
	 * getGet_configData() - get configuration data Web Service
	 * 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.Get_configData_WSC -
	 *         get_configData
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.Get_configData_WSC getGet_configData() {
		if (get_configData == null) {
			get_configData = (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_configdata_wsd.Get_configData_WSC) resolveExpression("#{Get_configData}");
		}

		resolveDataBinding(GET_CONFIGDATA_PROPERTY_BINDINGS, get_configData, "get_configData", false, false);
		return get_configData;
	}

	/**
	 * getCreateAwardReport() - get create award report Web-service
	 * 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.createawardreport_wsd.
	 *         CreateAwardReport_WSC - createAwardReport
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.createawardreport_wsd.CreateAwardReport_WSC getCreateAwardReport() {
		if (createAwardReport == null) {
			createAwardReport = (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.createawardreport_wsd.CreateAwardReport_WSC) resolveExpression(
					"#{CreateAwardReport}");
		}

		resolveDataBinding(CREATEAWARDREPORT_PROPERTY_BINDINGS, createAwardReport, "createAwardReport", false, false);
		return createAwardReport;
	}

	/**
	 * getGet_awardReport() - get award report Web-service
	 * 
	 * @return com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_awardreport_wsd.Get_awardReport_WSC -
	 *         get_awardReport
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_awardreport_wsd.Get_awardReport_WSC getGet_awardReport() {
		if (get_awardReport == null) {
			get_awardReport = (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.get_awardreport_wsd.Get_awardReport_WSC) resolveExpression("#{Get_awardReport}");
		}

		resolveDataBinding(GET_AWARDREPORT_PROPERTY_BINDINGS, get_awardReport, "get_awardReport", false, false);
		return get_awardReport;
	}

	/**
	 * getIsAdhoc() - get is adhoc flag
	 * 
	 * @return Boolean - isAdhoc
	 */
	public java.lang.Boolean getIsAdhoc() {
		return isAdhoc;
	}

	/**
	 * setIsAdhoc() - set is adhoc flag
	 * 
	 * @param Boolean
	 *            - isAdhoc
	 */
	public void setIsAdhoc(java.lang.Boolean isAdhoc) {
		this.isAdhoc = isAdhoc;
	}

	/**
	 * getAwardPopulated() - get awardPopulated flag
	 * 
	 * @return Boolean - awardPopulated
	 */
	public java.lang.Boolean getAwardPopulated() {

		return awardPopulated;
	}

	/**
	 * setAwardPopulated() - set is awardPopulated flag
	 * 
	 * @param Boolean
	 *            - awardPopulated
	 */
	public void setAwardPopulated(java.lang.Boolean awardPopulated) {
		this.awardPopulated = awardPopulated;
	}

	/**
	 * getLoanAwardedProvider() - get loan award provider
	 * 
	 * @return com.webmethods.caf.faces.data.object.ListTableContentProvider - loanAwardedProvider
	 */
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getLoanAwardedProvider() {
		if (loanAwardedProvider == null) {
			loanAwardedProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{LoanAwardedProvider}");
		}

		resolveDataBinding(LOANAWARDEDPROVIDER_PROPERTY_BINDINGS, loanAwardedProvider, "loanAwardedProvider", false, false);
		return loanAwardedProvider;
	}

	/**
	 * getAwardInstalmentsProvider() - get award instalments provider
	 * 
	 * @return com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider - awardInstalmentsProvider
	 */
	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getAwardInstalmentsProvider() {
		if (awardInstalmentsProvider == null) {
			awardInstalmentsProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider) resolveExpression("#{AwardInstalmentsProvider}");
		}

		resolveDataBinding(AWARDINSTALMENTSPROVIDER_PROPERTY_BINDINGS, awardInstalmentsProvider, "awardInstalmentsProvider", false, false);
		return awardInstalmentsProvider;
	}

	/**
	 * createClientSideMessage() - creates a client side message
	 * 
	 * @return String - null
	 */
	public String createClientSideMessage() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);
		return null;
	}

	/**
	 * generateAwardReportPDF() - generates an award report PDF
	 * 
	 * @return String - null
	 */
	public String generateAwardReportPDF() {

		this.getGet_awardReport().refresh();
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat dateFormatFile = new SimpleDateFormat("dd_MM_yyyy");

		try {

			String report_file_name = "AwardReport_" + this.getStud_ref_no() + "_" + dateFormatFile.format(calendar.getTime());
			this.setAwardReportFileName(report_file_name);
			this.setAwardReportPathName(this.getGet_configData().getResult().getLocation());

			this.getCreateAwardReport().getParameters().getCreateAwardReport().setFile_name(report_file_name);
			this.getCreateAwardReport().refresh();

			if (this.getCreateAwardReport().getResult().getError_boolean().equalsIgnoreCase("true")) {
				this.setGenerateAwardReport(false);
			} else {
				this.setGenerateAwardReport(true);
			}

		} catch (Exception e) {
			this.createMessage("Instalments - Awarded Report", "Warning", "Failed to create award report");
			e.printStackTrace();
			log(e.getMessage());
		}

		return null;
	}

	/**
	 * refreshInstalments() - refresh instalments
	 * 
	 * @return String - null
	 */
	public String refreshInstalments() {
		this.processInstalmentTreeInfo();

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

		this.getGetLoanAwardDetails().refresh();
		this.getGetContributionDetails().refresh();
		this.processInstalmentTreeInfo();
		this.initialiseReportVariables();
		this.getGet_configData().refresh();

		if (this.isNotAsyncCall()) {
			this.setIsAdhoc(false);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetClientSideMessaging();
	}

	/**
	 * processInstalmentTreeInfo() - processes instalment tree info
	 */
	private void processInstalmentTreeInfo() {

		this.getAwardInstalments().clear();
		this.getGetAwardInstalments().refresh();

		Award[] awards = this.getGetAwardInstalments().getResult().getAwards();
		ArrayList<AwardInstalment> awardInstalmentList = this.getAwardInstalments();
		AwardInstalment awardInstalmentLine = new AwardInstalment();

		int rowID = 0;
		int parentRowID = 0;
		// Check there are award objects returned
		boolean awardsExist = (awards != null && awards.length > 0);
		// Check the objects are not empty placeholders
		setAwardPopulated(awards[0] != null && awards[0].getAwardId() != null && awards[0].getAwardId().length() > 0); // Defect
																														// 359

		if (awardsExist && awardPopulated) {
			for (Award award : awards) {
				awardInstalmentLine = processAwards(rowID, award);
				awardInstalmentList.add(awardInstalmentLine);
				awardInstalmentLine = null;
				parentRowID = rowID;
				rowID++;
				rowID = processInstalments(rowID, parentRowID, awardInstalmentList, award);
			}
		}
		this.getAwardInstalmentsProvider().refresh();
	}

	/**
	 * processAwards() - process awards
	 * 
	 * @param int
	 *            - rowID
	 * @param Award
	 *            - award
	 * @return AwardInstalment - awardInstalmentLine
	 */
	private AwardInstalment processAwards(int rowID, Award award) {
		AwardInstalment awardInstalmentLine = new AwardInstalment();
		awardInstalmentLine.setRowId(Integer.toString(rowID));
		awardInstalmentLine.setNodeName(award.getAwardTypeDescription());
		this.updateAwardLine(award, awardInstalmentLine);
		return awardInstalmentLine;
	}

	/**
	 * updateAwardLine() - update award line
	 * 
	 * @param Award
	 *            - award
	 * @param AwardInstalment
	 *            - awardInstalmentLine
	 */
	private void updateAwardLine(Award award, AwardInstalment awardInstalmentLine) {
		awardInstalmentLine.setAwardId(award.getAwardId());
		awardInstalmentLine.setAmount("Total £" + award.getAmount());
		awardInstalmentLine.setNetAmount("Total £" + award.getNetAmount());
		awardInstalmentLine.setContributionAmount("Total £" + award.getContributionAmount());
		awardInstalmentLine.setRecoveredAmount("Total £" + award.getRecoveredAmount());
		awardInstalmentLine.setOverpaymentAmount("£" + award.getOverpaymentAmount());
		if (award.getUnclaimedFeeLoan() != null && (!award.getUnclaimedFeeLoan().equalsIgnoreCase("") && !award.getUnclaimedFeeLoan().equalsIgnoreCase("0"))) {
			awardInstalmentLine.setUnclaimedFeeLoan("£" + award.getUnclaimedFeeLoan());
		} else {
			awardInstalmentLine.setUnclaimedFeeLoan("");
		}
	}

	/**
	 * processInstalments() - process instalments
	 * 
	 * @param int
	 *            - rowID
	 * @param int
	 *            - parentRowID
	 * @param ArrayList<AwardInstalment>
	 *            - awardInstalmentList
	 * @param Award
	 *            - award
	 * @return int - rowID
	 */
	private int processInstalments(int rowID, int parentRowID, ArrayList<AwardInstalment> awardInstalmentList, Award award) {
		AwardInstalment instalmentLine;

		com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.AwardInstalment[] instalments = award.getAwardInstalments();
		if (instalments != null && instalments.length > 0) {
			for (com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.AwardInstalment instalment : instalments) {
				instalmentLine = new com.webmethods.caf.instalments.AwardInstalment();
				this.updateInstalmentLine(rowID, parentRowID, instalmentLine, instalment);
				awardInstalmentList.add(instalmentLine);
				instalmentLine = null;
				rowID++;
			}
		}
		return rowID;
	}

	/**
	 * updateInstalmentLine() - update instalment line
	 * 
	 * @param int
	 *            - rowID
	 * @param int
	 *            - parentRowID
	 * @param AwardInstalment
	 *            - instalmentLine
	 * @param com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.AwardInstalment
	 *            - instalment
	 */
	private void updateInstalmentLine(int rowID, int parentRowID, com.webmethods.caf.instalments.AwardInstalment instalmentLine,
			com.webmethods.caf.is.wsclient.steps_ui_student.instalments.wsd.getawardinstalments_wsd.AwardInstalment instalment) {
		instalmentLine.setRowId(Integer.toString(rowID));
		instalmentLine.setParentRowId(Integer.toString(parentRowID));
		instalmentLine.setNodeName(instalment.getPaymentDueDate());
		instalmentLine.setAwardInstalmentId(instalment.getAwardInstalmentId());
		instalmentLine.setPaymentDueDate(instalment.getPaymentDueDate());
		instalmentLine.setAmount("£" + instalment.getAmount());
		instalmentLine.setNetAmount("£" + instalment.getNetAmount());
		instalmentLine.setContributionAmount("£" + instalment.getContributionAmount());
		instalmentLine.setRecoveredAmount("£" + instalment.getRecoveredAmount());
		instalmentLine.setMethod(instalment.getMethod());
		if (instalment.getAdhocType() != null && !instalment.getAdhocType().equals("")) {
			this.setIsAdhoc(true);
		}
		instalmentLine.setAdhocType(instalment.getAdhocType());
		String paymentStatusLabel = "";
		if (instalment.getPaymentStatus() != null && instalment.getPaymentStatus().equalsIgnoreCase("S")) {
			paymentStatusLabel = "Successful";
		} else if (instalment.getPaymentStatus() != null && instalment.getPaymentStatus().equalsIgnoreCase("U")) {
			paymentStatusLabel = "Unpaid";
		} else {
			paymentStatusLabel = instalment.getPaymentStatus();
		}
		instalmentLine.setPaymentStatus(paymentStatusLabel);
		instalmentLine.setReturned(instalment.getReturned());
	}

	/**
	 * Used to initialise the boolean values required to generate an award report.
	 */
	private void initialiseReportVariables() {

		if (this.getGenerateAwardReport() == null) {
			this.setGenerateAwardReport(false);
			this.setReportGenerated(false);
		} else {
			if (this.getReportGenerated() == false && this.getGenerateAwardReport() == true) {
				this.setReportGenerated(true);
			} else {
				if (this.getReportGenerated() && this.getGenerateAwardReport()) {
					this.setGenerateAwardReport(false);
					this.setReportGenerated(false);
				}
			}
		}
	}

	/**
	 * resetClientSideMessaging() - reset client side messaging
	 */
	private void resetClientSideMessaging() {
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * createMessage() - create message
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
	 * This utility method returns if the current request is an asynchronous request
	 * 
	 * @return boolean
	 */
	private boolean isNotAsyncCall() {
		return getFacesContext().getExternalContext().getRequestParameterMap().isEmpty();
	}

}