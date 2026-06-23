package com.webmethods.caf.dsa;

import java.io.Serializable;

import com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.processReceipt;
import com.webmethods.sc.directory.*;

public class DsapaymentsView extends com.webmethods.caf.faces.bean.BasePortletPageBean implements Serializable{

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.dsa.Dsa dsa = null;
	private java.lang.Boolean showAvailAllowances;
	private java.lang.Boolean showProcessedReceipts;
	private java.lang.String payment_id;
	private java.lang.String payeeLabel;
	private com.webmethods.caf.dsa.StudentPrimaryKeys studentPrimaryKeys = null;
	private com.webmethods.caf.dsa.DsaApplication dsaApplication = null;
	private com.webmethods.caf.dsa.SelectedAllowanceDetails selectedAllowanceDetails = null;
	private com.webmethods.caf.dsa.PaymentDetail selectedPaymentDetails = null;
	private com.webmethods.caf.dsa.PaymentDetail displayedPaymentDetail = null;
	private com.webmethods.caf.dsa.ClientSideError clientSideError = null;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.GetDSAPaymentsMenuInfo_WSC getDSAPaymentsMenuInfo = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.GetAllowanceDetails_WSC getAllowanceDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetDDStudNominees_WSC getDDStudNominees = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.GetNomineeName_WSC getNomineeName = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.GetPaymentDetails_WSC getPaymentDetails = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.ProcessReceipt_WSC processReceipt = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.GetPayment_WSC getPayment = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.updatepayment_wsd.UpdatePayment_WSC updatePayment = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deletepayment_wsd.DeletePayment_WSC deletePayment = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider allowanceDetailsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider dsaCatDDProvider = null;
	private com.webmethods.caf.faces.data.object.SelectableListTableContentProvider paymentDetailsProvider = null;
	private com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider studNomineesDDProvider = null;
	private static final String[][] DISPLAYEDPAYMENTDETAIL_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] SELECTEDALLOWANCEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{selectedAllowanceDetails.categoryId}", "#{allowanceDetail.categoryID}" },
			{ "#{selectedAllowanceDetails.categoryDesc}", "#{allowanceDetail.categoryDesc}" }, { "#{selectedAllowanceDetails.typeId}", "#{allowanceDetail.type}" },
			{ "#{selectedAllowanceDetails.typeDesc}", "#{allowanceDetail.typeDesc}" }, { "#{selectedAllowanceDetails.maximum}", "#{allowanceDetail.maximum}" },
			{ "#{selectedAllowanceDetails.paid}", "#{allowanceDetail.paid}" }, { "#{selectedAllowanceDetails.available}", "#{allowanceDetail.available}" },
			{ "#{selectedAllowanceDetails.allowanceId}", "#{allowanceDetail.allowanceId}" } };
	private static final String[][] SELECTEDPAYMENTDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{selectedPaymentDetails.paymentId}", "#{paymentDetail.payment_id}" },
			{ "#{selectedPaymentDetails.awardInstalmentId}", "#{paymentDetail.award_instalment_id}" },
			{ "#{selectedPaymentDetails.dsaAllowanceId}", "#{paymentDetail.dsa_allowance_id}" }, { "#{selectedPaymentDetails.payeeType}", "#{paymentDetail.payee_type}" },
			{ "#{selectedPaymentDetails.payeeId}", "#{paymentDetail.payee_id}" }, { "#{selectedPaymentDetails.amount}", "#{paymentDetail.amount}" },
			{ "#{selectedPaymentDetails.paymentMethod}", "#{paymentDetail.payment_method_id}" }, { "#{selectedPaymentDetails.batchDate}", "#{paymentDetail.batch_date}" },
			{ "#{selectedPaymentDetails.processDate}", "#{paymentDetail.process_date}" },
			{ "#{selectedPaymentDetails.dsaPaymentStatus}", "#{paymentDetail.dsa_payment_status_id}" },
			{ "#{selectedPaymentDetails.paymentType}", "#{paymentDetail.payment_type}" }, { "#{selectedPaymentDetails.batchRef}", "#{paymentDetail.batch_ref}" },
			{ "#{selectedPaymentDetails.reissueFlag}", "#{paymentDetail.re_issue_flag}" }, { "#{selectedPaymentDetails.amountRate}", "#{paymentDetail.amount_rate}" },
			{ "#{selectedPaymentDetails.reference}", "#{paymentDetail.reference}" }, { "#{selectedPaymentDetails.periodStartDate}", "#{paymentDetail.period_start_date}" },
			{ "#{selectedPaymentDetails.periodEndDate}", "#{paymentDetail.period_end_date}" }, { "#{selectedPaymentDetails.receiptRequired}", "#{paymentDetail.receipt_required}" },
			{ "#{selectedPaymentDetails.receiptReceived}", "#{paymentDetail.receipt_received}" }, { "#{selectedPaymentDetails.receiptAmount}", "#{paymentDetail.receipt_amount}" },
			{ "#{selectedPaymentDetails.invoiceRef}", "#{paymentDetail.invoice_ref}" }, { "#{selectedPaymentDetails.notes}", "#{paymentDetail.notes}" },
			{ "#{selectedPaymentDetails.lastUpdatedBy}", "#{paymentDetail.last_updated_by}" }, { "#{selectedPaymentDetails.lastUpdatedOn}", "#{paymentDetail.last_updated_on}" } };
	private static final String[][] STUDENTPRIMARYKEYS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};

	private static final String[][] DSAAPPLICATION_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDNOMINEESDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{studNomineesDDProvider.rowVariable}", "studNominee" },
			{ "#{studNomineesDDProvider.valueBinding}", "#{studNominee.nominee_id}" },
			{ "#{studNomineesDDProvider.labelBinding}", "#{studNominee.forename} #{studNominee.surname} : #{studNominee.company_name}" },
			{ "#{studNomineesDDProvider.array}", "#{DsapaymentsView.getDDStudNominees.result.studNominees}" }, };
	private static final String[][] DSACATDDPROVIDER_PROPERTY_BINDINGS = new String[][] { { "#{dsaCatDDProvider.rowVariable}", "result" },
			{ "#{dsaCatDDProvider.valueBinding}", "#{result.value}" }, { "#{dsaCatDDProvider.labelBinding}", "#{result.label}" },
			{ "#{dsaCatDDProvider.array}", "#{DsapaymentsView.getDSAPaymentsMenuInfo.result.DSACategoryDD}" }, };
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CREATECLIENTSIDEMESSAGE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] ALLOWANCEDETAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{allowanceDetailsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.allowanceDetail" },
			{ "#{allowanceDetailsProvider.rowVariable}", "allowanceDetail" }, { "#{allowanceDetailsProvider.rowIdBinding}", "#{allowanceDetail.allowanceId}" },
			{ "#{allowanceDetailsProvider.array}", "#{DsapaymentsView.getAllowanceDetails.result.allowanceDetails}" }, };
	private static final String[][] PAYMENTDETAILSPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{paymentDetailsProvider.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.paymentDetail" },
			{ "#{paymentDetailsProvider.rowVariable}", "paymentDetail" }, { "#{paymentDetailsProvider.rowIdBinding}", "#{paymentDetail.payment_id}" },
			{ "#{paymentDetailsProvider.array}", "#{DsapaymentsView.getPaymentDetails.result.paymentDetails}" }, };
	private Boolean needsRefresh;
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" },
			{ "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" }, };
	private static final String[][] GETDSAPAYMENTSMENUINFO_PROPERTY_BINDINGS = new String[][] { { "#{getDSAPaymentsMenuInfo.authCredentials.requiresAuth}", "true" },
			{ "#{getDSAPaymentsMenuInfo.autoRefresh}", "false" }, { "#{getDSAPaymentsMenuInfo.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDSAPaymentsMenuInfo.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDSAPaymentsMenuInfo.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getDSAPmtMenuInfo_WSD" }, };
	private static final String[][] GETALLOWANCEDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getAllowanceDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getAllowanceDetails.autoRefresh}", "false" },
			{ "#{getAllowanceDetails.parameters.getAllowanceDetails.stud_crse_year_id_in}", "#{DsapaymentsView.studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{getAllowanceDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getAllowanceDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getAllowanceDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getAllowanceDetails_WSD" }, };
	private static final String[][] GETDDSTUDNOMINEES_PROPERTY_BINDINGS = new String[][] { { "#{getDDStudNominees.authCredentials.requiresAuth}", "true" },
			{ "#{getDDStudNominees.autoRefresh}", "false" }, { "#{getDDStudNominees.parameters.getStudNominees.studRefNo}", "#{DsapaymentsView.studentPrimaryKeys.stud_ref_no}" },
			{ "#{getDDStudNominees.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getDDStudNominees.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getDDStudNominees.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getStudNominees_WSD" }, };
	private static final String[][] GETNOMINEENAME_PROPERTY_BINDINGS = new String[][] { { "#{getNomineeName.authCredentials.requiresAuth}", "true" },
			{ "#{getNomineeName.autoRefresh}", "false" }, { "#{getNomineeName.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getNomineeName.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getNomineeName.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getNomineeName_WSD" }, };
	private static final String[][] GETPAYMENTDETAILS_PROPERTY_BINDINGS = new String[][] { { "#{getPaymentDetails.authCredentials.requiresAuth}", "true" },
			{ "#{getPaymentDetails.autoRefresh}", "false" },
			{ "#{getPaymentDetails.parameters.getPaymentDetails.stud_crse_year_id_in}", "#{DsapaymentsView.studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{getPaymentDetails.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getPaymentDetails.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getPaymentDetails.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getPaymentDetails_WSD" }, };
	private static final String[][] PROCESSRECEIPT_PROPERTY_BINDINGS = new String[][] { { "#{processReceipt.authCredentials.requiresAuth}", "true" },
			{ "#{processReceipt.autoRefresh}", "false" },
			{ "#{processReceipt.parameters.processReceipt.stud_crse_year_id_in}", "#{DsapaymentsView.studentPrimaryKeys.stud_crse_year_id}" },
			{ "#{processReceipt.parameters.processReceipt.employee_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{processReceipt.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{processReceipt.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{processReceipt.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:processReceipt_WSD" }, };
	private static final String[][] GETPAYMENT_PROPERTY_BINDINGS = new String[][] { { "#{getPayment.authCredentials.requiresAuth}", "true" },
			{ "#{getPayment.autoRefresh}", "false" }, { "#{getPayment.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getPayment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getPayment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:getPayment_WSD" }, };
	private static final String[][] UPDATEPAYMENT_PROPERTY_BINDINGS = new String[][] { { "#{updatePayment.authCredentials.requiresAuth}", "true" },
			{ "#{updatePayment.autoRefresh}", "false" }, { "#{updatePayment.parameters.updatePayment.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{updatePayment.parameters.updatePayment.dsp_id}", "#{DsapaymentsView.getPayment.parameters.getPayment.payment_id}" },
			{ "#{updatePayment.parameters.updatePayment.amount}", "#{DsapaymentsView.getPayment.result.paymentInfo.amount_out}" },
			{ "#{updatePayment.parameters.updatePayment.reference}", "#{DsapaymentsView.getPayment.result.paymentInfo.reference_out}" },
			{ "#{updatePayment.parameters.updatePayment.travel_element}", "#{DsapaymentsView.getPayment.result.paymentInfo.travel_amount}" },
			{ "#{updatePayment.parameters.updatePayment.invoice_ref}", "#{DsapaymentsView.getPayment.result.paymentInfo.invoice_ref}" },
			{ "#{updatePayment.parameters.updatePayment.due_date}", "#{DsapaymentsView.getPayment.result.paymentInfo.due_date}" },
			{ "#{updatePayment.parameters.updatePayment.receipt_amount}", "#{DsapaymentsView.getPayment.result.paymentInfo.receipt_amount}" },
			{ "#{updatePayment.parameters.updatePayment.receipt_required}", "#{DsapaymentsView.getPayment.result.receiptRequired}" },
			{ "#{updatePayment.parameters.updatePayment.receipt_received}", "#{DsapaymentsView.getPayment.result.receiptReceived}" },
			{ "#{updatePayment.parameters.updatePayment.allowance_id}", "#{DsapaymentsView.getPayment.result.paymentInfo.allowance_id}" },
			{ "#{updatePayment.parameters.updatePayment.nominee}", "#{DsapaymentsView.getPayment.result.paymentInfo.nominee_id}" },
			{ "#{updatePayment.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{updatePayment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{updatePayment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:updatePayment_WSD" }, };
	private static final String[][] DELETEPAYMENT_PROPERTY_BINDINGS = new String[][] { { "#{deletePayment.authCredentials.requiresAuth}", "true" },
			{ "#{deletePayment.parameters.deletePayment.user_in}", "#{facesContext.externalContext.userPrincipal.name}" },
			{ "#{deletePayment.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{deletePayment.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{deletePayment.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.DSA.WSD:deletePayment_WSD" }, };
	private Boolean successMessage;
	private Boolean processingReceipt;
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

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/*
	 * ****************************************************************************** The following methods provide
	 * various getters and setters for the views beans, variables and services
	 * ******************************************************************************
	 */

	public java.lang.Boolean getShowAvailAllowances() {

		return showAvailAllowances;
	}

	public void setShowAvailAllowances(java.lang.Boolean showAvailAllowances) {
		this.showAvailAllowances = showAvailAllowances;
	}

	public java.lang.Boolean getShowProcessedReceipts() {

		return showProcessedReceipts;
	}

	public void setShowProcessedReceipts(java.lang.Boolean showProcessedReceipts) {
		this.showProcessedReceipts = showProcessedReceipts;
	}

	public java.lang.String getPayment_id() {
		return payment_id;
	}

	public void setPayment_id(java.lang.String payment_id) {
		this.payment_id = payment_id;
	}

	public java.lang.String getPayeeLabel() {

		return payeeLabel;
	}

	public void setPayeeLabel(java.lang.String payeeLabel) {
		this.payeeLabel = payeeLabel;
	}

	/**
	 * Converter Class for the control with id='htmlSelectBooleanCheckbox'
	 */
	public javax.faces.convert.Converter getHtmlSelectBooleanCheckbox_converter() {
		return new javax.faces.convert.Converter() {
			/**
			 * Convert the input Object into a string.
			 */
			public String getAsString(javax.faces.context.FacesContext context, javax.faces.component.UIComponent component, java.lang.Object value) {
				if (value.toString().equalsIgnoreCase("Y")) {
					value = "true";
				} else {
					value = "false";
				}
				return value.toString();
			}

			/**
			 * Convert the input String into an Object.
			 */
			public Object getAsObject(javax.faces.context.FacesContext context, javax.faces.component.UIComponent component, java.lang.String value) {
				return "New Object: " + value;
			}
		};
	}

	public com.webmethods.caf.dsa.SelectedAllowanceDetails getSelectedAllowanceDetails() {
		if (selectedAllowanceDetails == null) {
			selectedAllowanceDetails = (com.webmethods.caf.dsa.SelectedAllowanceDetails) resolveExpression("#{selectedAllowanceDetails}");
		}

		resolveDataBinding(SELECTEDALLOWANCEDETAILS_PROPERTY_BINDINGS, selectedAllowanceDetails, "selectedAllowanceDetails", false, false);
		return selectedAllowanceDetails;
	}

	public com.webmethods.caf.dsa.PaymentDetail getSelectedPaymentDetails() {
		if (selectedPaymentDetails == null) {
			selectedPaymentDetails = (com.webmethods.caf.dsa.PaymentDetail) resolveExpression("#{selectedPaymentDetails}");
		}

		resolveDataBinding(SELECTEDPAYMENTDETAILS_PROPERTY_BINDINGS, selectedPaymentDetails, "selectedPaymentDetails", false, false);
		return selectedPaymentDetails;
	}

	public com.webmethods.caf.dsa.StudentPrimaryKeys getStudentPrimaryKeys() {
		if (studentPrimaryKeys == null) {
			studentPrimaryKeys = (com.webmethods.caf.dsa.StudentPrimaryKeys) resolveExpression("#{studentPrimaryKeys}");
		}

		resolveDataBinding(STUDENTPRIMARYKEYS_PROPERTY_BINDINGS, studentPrimaryKeys, "studentPrimaryKeys", false, false);
		return studentPrimaryKeys;
	}

	/*
	 * ****************************************************************************** The following methods provide
	 * various getters and setters for the various actions, associated with the view
	 * ******************************************************************************
	 */

	public com.webmethods.caf.dsa.DsaApplication getDsaApplication() {
		if (dsaApplication == null) {
			dsaApplication = (com.webmethods.caf.dsa.DsaApplication) resolveExpression("#{dsaApplication}");
		}

		resolveDataBinding(DSAAPPLICATION_PROPERTY_BINDINGS, dsaApplication, "dsaApplication", false, false);
		return dsaApplication;
	}

	public com.webmethods.caf.dsa.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.dsa.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	public com.webmethods.caf.dsa.PaymentDetail getDisplayedPaymentDetail() {
		if (displayedPaymentDetail == null) {
			displayedPaymentDetail = (com.webmethods.caf.dsa.PaymentDetail) resolveExpression("#{displayedPaymentDetail}");
		}

		resolveDataBinding(DISPLAYEDPAYMENTDETAIL_PROPERTY_BINDINGS, displayedPaymentDetail, "displayedPaymentDetail", false, false);
		return displayedPaymentDetail;
	}

	public void setDisplayedPaymentDetail(com.webmethods.caf.dsa.PaymentDetail displayedPaymentDetail) {
		this.displayedPaymentDetail = displayedPaymentDetail;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.GetDSAPaymentsMenuInfo_WSC getGetDSAPaymentsMenuInfo() {
		if (getDSAPaymentsMenuInfo == null) {
			getDSAPaymentsMenuInfo = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getdsapmtmenuinfo_wsd.GetDSAPaymentsMenuInfo_WSC) resolveExpression(
					"#{GetDSAPaymentsMenuInfo}");
		}

		resolveDataBinding(GETDSAPAYMENTSMENUINFO_PROPERTY_BINDINGS, getDSAPaymentsMenuInfo, "getDSAPaymentsMenuInfo", false, false);
		return getDSAPaymentsMenuInfo;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.GetAllowanceDetails_WSC getGetAllowanceDetails() {
		if (getAllowanceDetails == null) {
			getAllowanceDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.GetAllowanceDetails_WSC) resolveExpression(
					"#{GetAllowanceDetails}");
		}

		resolveDataBinding(GETALLOWANCEDETAILS_PROPERTY_BINDINGS, getAllowanceDetails, "getAllowanceDetails", false, false);
		return getAllowanceDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetDDStudNominees_WSC getGetDDStudNominees() {
		if (getDDStudNominees == null) {
			getDDStudNominees = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getstudnominees_wsd.GetDDStudNominees_WSC) resolveExpression("#{GetDDStudNominees}");
		}

		resolveDataBinding(GETDDSTUDNOMINEES_PROPERTY_BINDINGS, getDDStudNominees, "getDDStudNominees", false, false);
		return getDDStudNominees;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.GetNomineeName_WSC getGetNomineeName() {
		if (getNomineeName == null) {
			getNomineeName = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getnomineename_wsd.GetNomineeName_WSC) resolveExpression("#{GetNomineeName}");
		}

		resolveDataBinding(GETNOMINEENAME_PROPERTY_BINDINGS, getNomineeName, "getNomineeName", false, false);
		return getNomineeName;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.GetPaymentDetails_WSC getGetPaymentDetails() {
		if (getPaymentDetails == null) {
			getPaymentDetails = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.GetPaymentDetails_WSC) resolveExpression("#{GetPaymentDetails}");
		}

		resolveDataBinding(GETPAYMENTDETAILS_PROPERTY_BINDINGS, getPaymentDetails, "getPaymentDetails", false, false);
		return getPaymentDetails;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.ProcessReceipt_WSC getProcessReceipt() {
		if (processReceipt == null) {
			processReceipt = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.processreceipt_wsd.ProcessReceipt_WSC) resolveExpression("#{ProcessReceipt}");
		}

		resolveDataBinding(PROCESSRECEIPT_PROPERTY_BINDINGS, processReceipt, "processReceipt", false, false);
		return processReceipt;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.GetPayment_WSC getGetPayment() {
		if (getPayment == null) {
			getPayment = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpayment_wsd.GetPayment_WSC) resolveExpression("#{GetPayment}");
		}

		resolveDataBinding(GETPAYMENT_PROPERTY_BINDINGS, getPayment, "getPayment", false, false);
		return getPayment;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.updatepayment_wsd.UpdatePayment_WSC getUpdatePayment() {
		if (updatePayment == null) {
			updatePayment = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.updatepayment_wsd.UpdatePayment_WSC) resolveExpression("#{UpdatePayment}");
		}

		resolveDataBinding(UPDATEPAYMENT_PROPERTY_BINDINGS, updatePayment, "updatePayment", false, false);
		return updatePayment;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deletepayment_wsd.DeletePayment_WSC getDeletePayment() {
		if (deletePayment == null) {
			deletePayment = (com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.deletepayment_wsd.DeletePayment_WSC) resolveExpression("#{DeletePayment}");
		}

		resolveDataBinding(DELETEPAYMENT_PROPERTY_BINDINGS, deletePayment, "deletePayment", false, false);
		return deletePayment;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getAllowanceDetailsProvider() {
		if (allowanceDetailsProvider == null) {
			allowanceDetailsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{AllowanceDetailsProvider}");
		}

		resolveDataBinding(ALLOWANCEDETAILSPROVIDER_PROPERTY_BINDINGS, allowanceDetailsProvider, "allowanceDetailsProvider", false, false);
		return allowanceDetailsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getStudNomineesDDProvider() {
		if (studNomineesDDProvider == null) {
			studNomineesDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{studNomineesDDProvider}");
		}

		resolveDataBinding(STUDNOMINEESDDPROVIDER_PROPERTY_BINDINGS, studNomineesDDProvider, "studNomineesDDProvider", false, false);
		return studNomineesDDProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getDsaCatDDProvider() {
		if (dsaCatDDProvider == null) {
			dsaCatDDProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider) resolveExpression("#{dsaCatDDProvider}");
		}

		resolveDataBinding(DSACATDDPROVIDER_PROPERTY_BINDINGS, dsaCatDDProvider, "dsaCatDDProvider", false, false);
		return dsaCatDDProvider;
	}

	public com.webmethods.caf.faces.data.object.SelectableListTableContentProvider getPaymentDetailsProvider() {
		if (paymentDetailsProvider == null) {
			paymentDetailsProvider = (com.webmethods.caf.faces.data.object.SelectableListTableContentProvider) resolveExpression("#{PaymentDetailsProvider}");
		}

		resolveDataBinding(PAYMENTDETAILSPROVIDER_PROPERTY_BINDINGS, paymentDetailsProvider, "paymentDetailsProvider", false, false);
		return paymentDetailsProvider;
	}

	public String createClientSideMessage() {

		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());

		resolveDataBinding(CREATECLIENTSIDEMESSAGE_PROPERTY_BINDINGS, this, "createClientSideMessage.this", true, false);
		return null;
	}

	public String clearProcessedReceiptDetails() {
		this.getDisplayedPaymentDetail().publicRelease();

		return null;
	}

	public String confirmProcessReceipt() {

		this.getProcessReceipt().getParameters().getProcessReceipt().getNewPayment().setAllowanceId(this.getSelectedAllowanceDetails().getAllowanceId());
		this.getProcessReceipt().getParameters().getProcessReceipt().getNewPayment().setCategoryId(this.getSelectedAllowanceDetails().getCategoryId());
		this.getSelectedAllowanceDetails().publicRelease();

		this.clearErrorMessagesAction();

		return null;
	}

	public String confirmProcessedReceipt() {

		// Added to ensure that the correct student or nominee details are saved in dsa_payments table.
		if (this.getProcessReceipt().getParameters().getProcessReceipt().getNewPayment().getPayeeType().equals("S")) {
			this.getProcessReceipt().getParameters().getProcessReceipt().getNewPayment().setPayeeId(this.getStudentPrimaryKeys().getStud_ref_no());
		} else {
			this.getProcessReceipt().getParameters().getProcessReceipt().getNewPayment()
					.setPayeeId(this.getProcessReceipt().getParameters().getProcessReceipt().getNewPayment().getNomineeId());
		}

		this.getProcessReceipt().refresh();
		this.getGetAllowanceDetails().refresh();
		this.getGetPaymentDetails().refresh();
		processReceipt pr = new processReceipt();
		this.getProcessReceipt().getParameters().setProcessReceipt(pr);

		return null;
	}

	public String showProcessedReceiptDetails() {
		this.setDisplayedPaymentDetail(this.getSelectedPaymentDetails());
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryUser user = (IDirectoryUser) ids.lookupPrincipalByName(this.getDisplayedPaymentDetail().getLastUpdatedBy(), IDirectoryPrincipal.TYPE_USER);
		String name = null;
		// If a user is found get appropriate details
		if (user != null) {
			String forename = user.getFirstName();
			String surname = user.getLastName();
			name = forename + " " + surname;
		}
		this.getDisplayedPaymentDetail().setLastUpdatedBy(name);
		if (this.getDisplayedPaymentDetail().getPayeeType().equalsIgnoreCase("student")) {
			this.setPayeeLabel("Student Reference Number");
		} else {
			this.setPayeeLabel("Nominee Name");
			this.getGetNomineeName().getParameters().getGetNomineeName().setNominee_id_in(this.getDisplayedPaymentDetail().getPayeeId());
			this.getGetNomineeName().refresh();
			String fullNomineeName = this.getGetNomineeName().getResult().getForename_out() + " " + this.getGetNomineeName().getResult().getSurname_out() + ", "
					+ this.getGetNomineeName().getResult().getCompany_name_out();
			this.getDisplayedPaymentDetail().setPayeeId(fullNomineeName);
		}

		this.clearErrorMessagesAction();
		return null;
	}

	public String updatePaymentAction() {

		this.getGetPayment().getParameters().getGetPayment().setPayment_id(this.getSelectedPaymentDetails().getPaymentId());
		this.getGetPayment().refresh();
		this.clearErrorMessagesAction();

		return null;
	}

	public String validateAndUpdatePayment() {

		this.getUpdatePayment().getParameters().getUpdatePayment().setDsp_id(this.getGetPayment().getParameters().getGetPayment().getPayment_id());
		this.getUpdatePayment().refresh();

		return null;
	}

	public String deletePaymentAction() {

		this.getDeletePayment().getParameters().getDeletePayment().setDsap_id(this.getPayment_id());
		this.getDeletePayment().refresh();

		return null;
	}

	public String clearErrorMessagesAction() {

		this.setPayment_id(this.getSelectedPaymentDetails().getPaymentId());

		if (!this.getDeletePayment().getResult().equals(null)) {
			this.getDeletePayment().getResult().setError_boolean("false");
			this.getDeletePayment().getResult().setERROR_TEXT(null);
		}

		if (!this.getProcessReceipt().getResult().equals(null)) {
			this.getProcessReceipt().getResult().setError_boolean("false");
			this.getProcessReceipt().getResult().setError_text(null);
		}

		if (!this.getUpdatePayment().getResult().equals(null)) {
			this.getUpdatePayment().getResult().setError_boolean("false");
			this.getUpdatePayment().getResult().setError_text(null);
		}

		this.resetServiceErrors();

		this.resetClientSideMessage();

		return null;
	}

	public String refreshServices() {
		this.getGetDSAPaymentsMenuInfo().refresh();
		this.getGetDDStudNominees().refresh();
		this.getGetAllowanceDetails().refresh();
		this.getGetPaymentDetails().refresh();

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

		this.refreshServices();
		this.checkTableVisibility();
		// Defect 12 - EJW - initiates another refresh on session change
		setNeedsRefresh(true);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {

		super.afterRenderResponse();
		this.resetServiceErrors();
		this.resetClientSideMessage();
	}

	/**
	 * 
	 */
	private void checkTableVisibility() {
		com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getallowancedetails_wsd.allowanceDetail ad[] = this.getGetAllowanceDetails().getResult().getAllowanceDetails();
		if (ad != null) {
			if (ad[0] != null && ad[0].getAllowanceId() != null) {
				if (ad[0].getAllowanceId().length() > 0) {
					this.setShowAvailAllowances(true);
				} else {
					this.setShowAvailAllowances(false);
				}
			} else {
				this.setShowAvailAllowances(false);
			}
		} else {
			this.setShowAvailAllowances(false);
		}
		com.webmethods.caf.is.wsclient.steps_ui_student.dsa.wsd.getpaymentdetails_wsd.paymentDetail pd[] = this.getGetPaymentDetails().getResult().getPaymentDetails();
		if (pd != null) {
			if (pd[0] != null && pd[0].getPayment_id() != null) {
				if (pd[0].getPayment_id().length() > 0) {
					this.setShowProcessedReceipts(true);
				} else {
					this.setShowProcessedReceipts(false);
				}
			} else {
				this.setShowProcessedReceipts(false);
			}
		} else {
			this.setShowProcessedReceipts(false);
		}
	}

	private void resetServiceErrors() {

		this.getGetAllowanceDetails().getResult().setError_boolean("false");
		this.getGetAllowanceDetails().getResult().setError_text(null);
		this.getGetNomineeName().getResult().setError_boolean("false");
		this.getGetNomineeName().getResult().setError_text(null);
		this.getGetPaymentDetails().getResult().setError_boolean("false");
		this.getGetPaymentDetails().getResult().setError_text(null);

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

	/**
	 * This method clears the fields used for creating client side messages
	 */
	private void resetClientSideMessage() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
	}

	public Boolean getNeedsRefresh() {

		return needsRefresh;
	}

	public void setNeedsRefresh(Boolean needsRefresh) {
		this.needsRefresh = needsRefresh;
	}

	public Boolean getSuccessMessage() {

		return successMessage;
	}

	public void setSuccessMessage(Boolean successMessage) {
		this.successMessage = successMessage;
	}

	public Boolean getProcessingReceipt() {

		return processingReceipt;
	}

	public void setProcessingReceipt(Boolean processingReceipt) {
		this.processingReceipt = processingReceipt;
	}

}