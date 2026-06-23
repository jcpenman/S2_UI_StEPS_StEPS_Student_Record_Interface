package com.webmethods.caf.studentpayment;

import java.util.Arrays;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentsreturns_wsd.StudentPaymentReturns;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author Paddy
 *
 */

@ManagedBean(name = "StudentPaymentDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentPayment/default", beanType = BeanType.PAGE)
public class StudentPaymentDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version of this class is not compatible with old
	 * versions. See Sun docs for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html>
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.studentpayment.StudentPayment studentPayment = null;
	private java.lang.String stud_ref_no;
	private com.webmethods.caf.studentpayment.ClientSideError clientSideError = null;
	private java.lang.Boolean isClientSideMessageRequested;
	private java.lang.Boolean isStudentPaid;
	private com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.GetStudentPmts_WSC getStudentPayments = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.Sp getStudentPaymentsReturns = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider studentPaymentReturnsProvider2 = null;
	private com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.studentPayRec getStudentPaymentsReturns5 = null;
	private com.webmethods.caf.faces.data.object.ListTableContentProvider studentPaymentReturnsProvider3 = null;

	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] CLIENTSIDEERROR_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTPAYMENTRETURNSPROVIDER2_PROPERTY_BINDINGS = new String[][] {
			{ "#{StudentPaymentReturnsProvider2.rowType}",
					"com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.StudentPaymentsReturns" },
			{ "#{StudentPaymentReturnsProvider2.rowVariable}", "studentPaymentReturn" },
			{ "#{StudentPaymentReturnsProvider2.array}", "#{StudentPaymentDefaultviewView.getStudentPaymentsReturns.result.studentPaymentReturns}" }, };

	private static final String[][] STUDENTPAYMENTRETURNSPROVIDER3_PROPERTY_BINDINGS = new String[][] {
			{ "#{StudentPaymentReturnsProvider3.rowType}", "com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.StudentPaymentReturns" },
			{ "#{StudentPaymentReturnsProvider3.rowVariable}", "studentPaymentReturn" },
			{ "#{StudentPaymentReturnsProvider3.array}", "#{StudentPaymentDefaultviewView.getStudentPaymentsReturns5.result.studentPaymentReturns}" }, };
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] { { "#{createErrorTag.authCredentials.requiresAuth}", "true" },
			{ "#{createErrorTag.autoRefresh}", "false" }, { "#{createErrorTag.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{createErrorTag.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{createErrorTag.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Common.WSD.SharedMessaging:createErrorTag_WSD" }, };
	private static final String[][] GETSTUDENTPAYMENTS_PROPERTY_BINDINGS = new String[][] { { "#{getStudentPayments.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentPayments.autoRefresh}", "false" }, { "#{getStudentPayments.parameters.getStudentPayments.stud_ref_no}", "#{StudentPaymentDefaultviewView.stud_ref_no}" },
			{ "#{getStudentPayments.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentPayments.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentPayments.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentPayment.WSD:getStudentPayments_WSD" }, };
	private static final String[][] GETSTUDENTPAYMENTSRETURNS_PROPERTY_BINDINGS = new String[][] { { "#{getStudentPaymentsReturns.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentPaymentsReturns.parameters.getStudentPayments.stud_ref_no}", "#{StudentPaymentDefaultviewView.stud_ref_no}" },
			{ "#{getStudentPaymentsReturns.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentPaymentsReturns.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" }, { "#{getStudentPaymentsReturns.endpointAddress}",
					"#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentPaymentReturns.WSD:getStudentPaymentReturn_wsd" }, };
	private static final String[][] GETSTUDENTPAYMENTSRETURNS5_PROPERTY_BINDINGS = new String[][] { { "#{getStudentPaymentsReturns5.authCredentials.requiresAuth}", "true" },
			{ "#{getStudentPaymentsReturns5.parameters.getStudentPayments.stud_ref_no}", "#{StudentPaymentDefaultviewView.stud_ref_no}" },
			{ "#{getStudentPaymentsReturns5.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getStudentPaymentsReturns5.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getStudentPaymentsReturns5.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentPaymentReturns.WSD:getStudentPayRec" }, };
	private transient com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.GetCASSUpdatesBySRN_WSC getCASSUpdatesBySRN = null;
	private static final String[][] GETCASSUPDATESBYSRN_PROPERTY_BINDINGS = new String[][] { { "#{getCASSUpdatesBySRN.authCredentials.authenticationMethod}", "1" },
			{ "#{getCASSUpdatesBySRN.authCredentials.requiresAuth}", "true" }, { "#{getCASSUpdatesBySRN.authCredentials.userName}", "#{environment[\"wsclient-username\"]}" },
			{ "#{getCASSUpdatesBySRN.authCredentials.password}", "#{environment[\"wsclient-password\"]}" },
			{ "#{getCASSUpdatesBySRN.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_CASS_Updater.wsd:getCASSUpdatesBySRN_WSD" },
			{ "#{getCASSUpdatesBySRN.parameters.getCASSUpdatesBySRN.stud_ref_no}", "#{StudentPaymentDefaultviewView.stud_ref_no}" },
			{ "#{getCASSUpdatesBySRN.autoRefresh}", "true" }, };
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider cassUpdatesResultProvider = null;
	private static final String[][] CASSUPDATESRESULTPROVIDER_PROPERTY_BINDINGS = new String[][] {
			{ "#{CassUpdatesResultProvider.rowType}", "com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.CASSRecord" },
			{ "#{CassUpdatesResultProvider.rowVariable}", "result" }, { "#{CassUpdatesResultProvider.array}", "#{StudentPaymentDefaultviewView.getCASSUpdatesBySRN.result}" }, };
	private transient com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentsreturns_wsd.GetStudentPaymentsReturns_WSC getStudentPaymentsReturns_WSC = null;
	private static final String[][] GETSTUDENTPAYMENTSRETURNS_WSC_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudentPaymentsReturns_WSC.authCredentials.authenticationMethod}", "1"},
		{"#{getStudentPaymentsReturns_WSC.authCredentials.requiresAuth}", "true"},
		{"#{getStudentPaymentsReturns_WSC.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.StudentPaymentReturns.WSD:getStudentPaymentsReturns_WSD"},
		{"#{getStudentPaymentsReturns_WSC.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudentPaymentsReturns_WSC.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudentPaymentsReturns_WSC.parameters.getStudentPayments.stud_ref_no}", "#{StudentPaymentDefaultviewView.stud_ref_no}"},
	};
	private java.lang.Boolean studentPaymentsReturnsPopulated = false;

	private java.util.ArrayList<StudentPaymentT> studentPaymentList = null;
	private transient com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider studentPaymentListProvider = null;
	private static final String[][] STUDENTPAYMENTLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentPaymentListProvider.rowType}", "com.webmethods.caf.studentpayment.StudentPaymentT"},
		{"#{StudentPaymentListProvider.rowVariable}", "studentPaymentList"},
		{"#{StudentPaymentListProvider.rowIdBinding}", "#{studentPaymentList.rowId}"},
		{"#{StudentPaymentListProvider.list}", "#{StudentPaymentDefaultviewView.studentPaymentList}"},
		{"#{StudentPaymentListProvider.parentIdBinding}", "#{studentPaymentList.parentRowId}"},
	};
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
			resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
			this.setIsStudentPaid(false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	/**
	 * getStudentPayment() - Gets the student payment object
	 * 
	 * @return studentPayment - StudentPayment object
	 */
	public com.webmethods.caf.studentpayment.StudentPayment getStudentPayment() {
		if (studentPayment == null) {
			studentPayment = (com.webmethods.caf.studentpayment.StudentPayment) resolveExpression("#{StudentPayment}");
		}
		return studentPayment;
	}

	/**
	 * getClientSideError() - Gets the client side error object
	 * 
	 * @return clientSideError - ClientSideError
	 */
	public com.webmethods.caf.studentpayment.ClientSideError getClientSideError() {
		if (clientSideError == null) {
			clientSideError = (com.webmethods.caf.studentpayment.ClientSideError) resolveExpression("#{ClientSideError}");
		}

		resolveDataBinding(CLIENTSIDEERROR_PROPERTY_BINDINGS, clientSideError, "clientSideError", false, false);
		return clientSideError;
	}

	/**
	 * getStud_ref_no() - gets the student reference number
	 * 
	 * @return stud_ref_no - String
	 */
	public java.lang.String getStud_ref_no() {

		return stud_ref_no;
	}

	/**
	 * setStud_ref_no() - sets the student reference number
	 * 
	 * @param stud_ref_no - String
	 */
	public void setStud_ref_no(java.lang.String stud_ref_no) {
		this.stud_ref_no = stud_ref_no;
	}

	/**
	 * getIsClientSideMessageRequested() - gets the client side requested flag
	 * 
	 * @return isClientSideMessageRequested - Boolean
	 */
	public java.lang.Boolean getIsClientSideMessageRequested() {

		return isClientSideMessageRequested;
	}

	/**
	 * setIsClientSideMessageRequested() - sets the client side message requested flag
	 * 
	 * @param isClientSideMessageRequested
	 *            - Boolean
	 */
	public void setIsClientSideMessageRequested(java.lang.Boolean isClientSideMessageRequested) {
		this.isClientSideMessageRequested = isClientSideMessageRequested;
	}

	/**
	 * getIsStudentPaid() - gets is student paid flag
	 * 
	 * @return isStudentPaid - Boolean
	 */
	public java.lang.Boolean getIsStudentPaid() {

		return isStudentPaid;
	}

	/**
	 * setIsStudentPaid() - sets is student paid flag
	 * 
	 * @param isStudentPaid
	 *            - Boolean
	 */
	public void setIsStudentPaid(java.lang.Boolean isStudentPaid) {
		this.isStudentPaid = isStudentPaid;
	}

	/**
	 * getGetStudentPayments() - gets the student payments WS
	 * 
	 * @return getStudentPayments - GetStudentPmts_WSC object
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.GetStudentPmts_WSC getGetStudentPayments() {
		if (getStudentPayments == null) {
			getStudentPayments = (com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.GetStudentPmts_WSC) resolveExpression(
					"#{GetStudentPayments}");
		}

		resolveDataBinding(GETSTUDENTPAYMENTS_PROPERTY_BINDINGS, getStudentPayments, "getStudentPayments", false, false);
		return getStudentPayments;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.Sp getGetStudentPaymentsReturns() {
		if (getStudentPaymentsReturns == null) {
			getStudentPaymentsReturns = (com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentreturn_wsd.Sp) resolveExpression(
					"#{GetStudentPaymentsReturns}");
		}

		resolveDataBinding(GETSTUDENTPAYMENTSRETURNS_PROPERTY_BINDINGS, getStudentPaymentsReturns, "getStudentPaymentsReturns", false, false);
		return getStudentPaymentsReturns;
	}

	/**
	 * getCreateErrorTag() - gets the create error tag WS
	 * 
	 * @return createErrorTag - CreateErrorTag_WSC object
	 */
	public com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag() {
		if (createErrorTag == null) {
			createErrorTag = (com.webmethods.caf.is.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC) resolveExpression("#{CreateErrorTag}");
		}

		resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	/**
	 * createClientSideError() - creates a client side error
	 * 
	 * @return null - String
	 */
	public String createClientSideError() {
		this.createMessage(this.getClientSideError().getTitle(), this.getClientSideError().getStyle(), this.getClientSideError().getMessage());
		this.setIsClientSideMessageRequested(true);

		return null;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getStudentPaymentReturnsProvider2() {
		if (studentPaymentReturnsProvider2 == null) {
			studentPaymentReturnsProvider2 = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{StudentPaymentReturnsProvider2}");
		}

		resolveDataBinding(STUDENTPAYMENTRETURNSPROVIDER2_PROPERTY_BINDINGS, studentPaymentReturnsProvider2, "studentPaymentReturnsProvider2", false, false);
		return studentPaymentReturnsProvider2;
	}

	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.updateVariables();
		this.refreshServices();
		this.checkStudentPaid();
		this.processStudentPaymentReturnsInfo();
		
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.webmethods.caf.faces.bean.BaseViewBean#afterRenderResponse()
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.resetSharedMessaging();
	}

	/**
	 * sortByPaymentDate()
	 * 
	 * Uses Arrays function 'sort' to sort student payments by payment date. The class StudentPayment implements the
	 * Comparable interface, which compares the payment dates of all StudentPayment instances in the array and sorts the
	 * array in descending order.
	 */
	private void sortByPaymentDate() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.StudentPayment[] studPayments = this.getGetStudentPayments().getResult()
				.getStudentPayments();
		Arrays.sort(studPayments);
	}

	/**
	 * checkStudentPaid() - checks a student has been paid
	 * 
	 */
	private void checkStudentPaid() {
		com.webmethods.caf.is.wsclient.steps_ui_student.studentpayment.wsd.getstudentpayments_wsd.StudentPayment[] studPayments = this.getGetStudentPayments().getResult()
				.getStudentPayments();
		if (studPayments[0] == null || studPayments[0].getPaymentRef() == null || studPayments[0].getPaymentRef().equalsIgnoreCase("")) {
			this.setIsStudentPaid(false);
		} else {
			this.setIsStudentPaid(true);
		}
	}

	/**
	 * processStudentPaymentReturnsInfo() - processes Student Payment Returns tree info
	 */
	private void processStudentPaymentReturnsInfo() {
		
		StudentPaymentReturns[] studentPaymentsReturns = this.getGetStudentPaymentsReturns_WSC().getResult().getStudentPaymentReturns();

		int rowID = 0;

		// Check there are award objects returned
		boolean studentPaymentsReturnsExist = (studentPaymentsReturns != null && studentPaymentsReturns.length > 0);
		// Check the objects are not empty placeholders
		setStudentPaymentsReturnsPopulated( studentPaymentsReturnsExist && studentPaymentsReturns[0] != null && studentPaymentsReturns[0].getBatchRef() != null && studentPaymentsReturns[0].getBatchRef().length() > 0 );
		studentPaymentList = new java.util.ArrayList<StudentPaymentT>();
		if (studentPaymentsReturnsExist && studentPaymentsReturnsPopulated) {
			for (StudentPaymentReturns studentPaymentReturn : studentPaymentsReturns) {
				StudentPaymentT studentPaymentT = new StudentPaymentT();
				
				if (studentPaymentReturn.getParentPaymentId() != null && studentPaymentReturn.getParentPaymentId().length() > 0 ){
					studentPaymentT.setParentRowId(getParentRowId(studentPaymentReturn.getParentPaymentId()));
		//			log ("-- studentPaymentT.getParentRowId() =   " + studentPaymentT.getParentRowId());
					
					studentPaymentT.setDateSort(studentPaymentReturn.getDateSort());
					studentPaymentT.setParentPaymentId(studentPaymentReturn.getParentPaymentId());
					studentPaymentT.setPayAmountSort(studentPaymentReturn.getPayAmountSort());
					studentPaymentT.setPaymentAmount(studentPaymentReturn.getPaymentAmount());
					studentPaymentT.setPaymentDate(studentPaymentReturn.getPaymentDate());
					studentPaymentT.setRecAmountSort(studentPaymentReturn.getRecAmountSort());
					studentPaymentT.setRowId(String.valueOf(rowID));
					studentPaymentT.setSession(studentPaymentReturn.getSession());
				} else {
					studentPaymentT.setParentRowId(null);
					studentPaymentT.setAccountNumber(studentPaymentReturn.getAccountNumber());
					studentPaymentT.setBatchRef(studentPaymentReturn.getBatchRef());
					studentPaymentT.setDateSort(studentPaymentReturn.getDateSort());
					studentPaymentT.setNodeName(studentPaymentReturn.getPaymentRef());
					studentPaymentT.setParentPaymentId(studentPaymentReturn.getParentPaymentId());
					studentPaymentT.setPayAmountSort(studentPaymentReturn.getPayAmountSort());
					studentPaymentT.setPayeeName(studentPaymentReturn.getPayeeName());
					studentPaymentT.setPayeeRef(studentPaymentReturn.getPayeeRef());
					studentPaymentT.setPaymentAmount(studentPaymentReturn.getPaymentAmount());
					studentPaymentT.setPaymentDate(studentPaymentReturn.getPaymentDate());
					studentPaymentT.setPaymentReceiptMethod(studentPaymentReturn.getPaymentReceiptMethod());
					studentPaymentT.setPaymentRef(studentPaymentReturn.getPaymentRef());
					studentPaymentT.setRecAmountSort(studentPaymentReturn.getRecAmountSort());
					studentPaymentT.setReceiptAmount(studentPaymentReturn.getReceiptAmount());
					studentPaymentT.setReceiptRef(studentPaymentReturn.getReceiptRef());
					studentPaymentT.setRowId(String.valueOf(rowID));
					studentPaymentT.setSession(studentPaymentReturn.getSession());
					studentPaymentT.setSortCode(studentPaymentReturn.getSortCode());					
				}
				studentPaymentList.add(studentPaymentT);

				rowID = rowID + 1;
//				log ("-- processStudentPaymentReturnsInfo ROWID =   " + rowID);
//				log ("-- processStudentPaymentReturnsInfo PaymentRef =   " + studentPaymentReturn.getPaymentRef());
//				log ("-- processStudentPaymentReturnsInfo ParentPaymentId =   " + studentPaymentReturn.getParentPaymentId());

			}
		}

		this.getStudentPaymentListProvider().refresh();
		this.getStudentPaymentListProvider().setList(getStudentPaymentList());

	}
	
	/**
	 * getParentRowId() - get the parent row id
	 */
	private String getParentRowId(String parentPaymentId) {
		String rowId = null;
		for (StudentPaymentT studentPaymentRow : studentPaymentList){
			if (parentPaymentId.equals(studentPaymentRow.getPaymentRef())){
				rowId = studentPaymentRow.getRowId();
				break;
			}
		}
		return rowId;
	}		
	
	/**
	 * refreshServices() - refreshes all services
	 */
	private void refreshServices() {
		this.getGetStudentPayments().refresh();
		this.getGetStudentPaymentsReturns5().refresh();
		this.getGetStudentPaymentsReturns_WSC().refresh();
		this.getStudentPaymentListProvider().refresh();
		this.sortByPaymentDate();
	}

	/**
	 * resetSharedMessaging() - resets shared messaging
	 */
	private void resetSharedMessaging() {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(null);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(null);
		this.getCreateErrorTag().getResult().setSharedMessage(null);
		this.setIsClientSideMessageRequested(false);
	}

	/**
	 * createMessage() - creates a message
	 * 
	 * @param title,
	 *            style, message - all String
	 */
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}

	/**
	 * updateVariables() - updates student reference number
	 */
	private void updateVariables() {
		try {
			this.setStud_ref_no(this.getStudentPayment().getStud_ref_no());
		} catch (Exception e) {
			log(e);
		}

	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.studentPayRec getGetStudentPaymentsReturns5() {
		if (getStudentPaymentsReturns5 == null) {
			getStudentPaymentsReturns5 = (com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpayrec.studentPayRec) resolveExpression(
					"#{GetStudentPaymentsReturns5}");
		}

		resolveDataBinding(GETSTUDENTPAYMENTSRETURNS5_PROPERTY_BINDINGS, getStudentPaymentsReturns5, "getStudentPaymentsReturns5", false, false);
		return getStudentPaymentsReturns5;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getStudentPaymentReturnsProvider3() {
		if (studentPaymentReturnsProvider3 == null) {
			studentPaymentReturnsProvider3 = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{StudentPaymentReturnsProvider3}");
		}

		resolveDataBinding(STUDENTPAYMENTRETURNSPROVIDER3_PROPERTY_BINDINGS, studentPaymentReturnsProvider3, "studentPaymentReturnsProvider3", false, false);
		return studentPaymentReturnsProvider3;
	}

	public com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.GetCASSUpdatesBySRN_WSC getGetCASSUpdatesBySRN() {
		if (getCASSUpdatesBySRN == null) {
			getCASSUpdatesBySRN = (com.webmethods.caf.wsclient.steps_cass_updater.wsd.getcassupdatesbysrn_wsd.GetCASSUpdatesBySRN_WSC) resolveExpression("#{GetCASSUpdatesBySRN}");
		}

		resolveDataBinding(GETCASSUPDATESBYSRN_PROPERTY_BINDINGS, getCASSUpdatesBySRN, "getCASSUpdatesBySRN", false, false);
		return getCASSUpdatesBySRN;
	}

	public com.webmethods.caf.faces.data.object.ListTableContentProvider getCassUpdatesResultProvider() {
		if (cassUpdatesResultProvider == null) {
			cassUpdatesResultProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider) resolveExpression("#{CassUpdatesResultProvider}");
		}

		resolveDataBinding(CASSUPDATESRESULTPROVIDER_PROPERTY_BINDINGS, cassUpdatesResultProvider, "cassUpdatesResultProvider", false, false);
		return cassUpdatesResultProvider;
	}

	public com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentsreturns_wsd.GetStudentPaymentsReturns_WSC getGetStudentPaymentsReturns_WSC()  {
		if (getStudentPaymentsReturns_WSC == null) {
		    getStudentPaymentsReturns_WSC = (com.webmethods.caf.is.wsclient.steps_ui_student.studentpaymentreturns.wsd.getstudentpaymentsreturns_wsd.GetStudentPaymentsReturns_WSC)resolveExpression("#{getStudentPaymentsReturns_WSC}");
		}
	
	    resolveDataBinding(GETSTUDENTPAYMENTSRETURNS_WSC_PROPERTY_BINDINGS, getStudentPaymentsReturns_WSC, "getStudentPaymentsReturns_WSC", false, false);
		return getStudentPaymentsReturns_WSC;
	}
	public java.lang.Boolean getStudentPaymentsReturnsPopulated() {
		return studentPaymentsReturnsPopulated;
	}

	public void setStudentPaymentsReturnsPopulated(
			java.lang.Boolean studentPaymentsReturnsPopulated) {
		this.studentPaymentsReturnsPopulated = studentPaymentsReturnsPopulated;
	}

	public java.util.ArrayList<StudentPaymentT> getStudentPaymentList() {
		return studentPaymentList;
	}

	public void setStudentPaymentList(java.util.ArrayList<StudentPaymentT> studentPaymentList) {
		this.studentPaymentList = studentPaymentList;
	}

	public com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider getStudentPaymentListProvider()  {
		if (studentPaymentListProvider == null) {
		    studentPaymentListProvider = (com.webmethods.caf.faces.data.tree.object.ListTreeContentProvider)resolveExpression("#{StudentPaymentListProvider}");
		}
	
	    resolveDataBinding(STUDENTPAYMENTLISTPROVIDER_PROPERTY_BINDINGS, studentPaymentListProvider, "studentPaymentListProvider", false, false);
		return studentPaymentListProvider;
	}	
}