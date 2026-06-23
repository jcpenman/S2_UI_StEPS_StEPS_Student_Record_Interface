/**
 * 
 */
package com.webmethods.caf.studentpayment;

/**
 * @author James Baird
 *
 */



public class StudentPaymentT implements java.io.Serializable {

	private java.lang.String parentRowId;
	private java.lang.String rowId;
	private java.lang.String nodeName;
	  private java.lang.String PaymentDate;
	  private java.lang.String ParentPaymentId;
	  private java.lang.String PaymentRef;
	  private java.lang.String ReceiptRef;
	  private java.lang.String BatchRef;
	  private java.lang.String PayeeRef;
	  private java.lang.String PayeeName;
	  private java.lang.String AccountNumber;
	  private java.lang.String SortCode;
	  private java.lang.String PaymentReceiptMethod;
	  private java.lang.String PaymentAmount;
	  private java.lang.Integer PayAmountSort;
	  private java.lang.String ReceiptAmount;
	  private java.lang.Integer RecAmountSort;
	  private java.lang.String Session;
	  private java.util.Date dateSort;

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setNodeName("");
    	//add the other attributes here
    }

	public java.lang.String getRowId() {
		return rowId;
	}

	public void setRowId(java.lang.String rowId) {
		this.rowId = rowId;
	}

	public java.lang.String getParentRowId() {
		return parentRowId;
	}

	public void setParentRowId(java.lang.String parentRowId) {
		this.parentRowId = parentRowId;
	}

	public java.lang.String getNodeName() {
		return nodeName;
	}

	public void setNodeName(java.lang.String nodeName) {
		this.nodeName = nodeName;
	}

	public java.lang.String getPaymentDate() {
		return PaymentDate;
	}

	public void setPaymentDate(java.lang.String paymentDate) {
		PaymentDate = paymentDate;
	}

	public java.lang.String getParentPaymentId() {
		return ParentPaymentId;
	}

	public void setParentPaymentId(java.lang.String parentPaymentId) {
		ParentPaymentId = parentPaymentId;
	}

	public java.lang.String getPaymentRef() {
		return PaymentRef;
	}

	public void setPaymentRef(java.lang.String paymentRef) {
		PaymentRef = paymentRef;
	}

	public java.lang.String getReceiptRef() {
		return ReceiptRef;
	}

	public void setReceiptRef(java.lang.String receiptRef) {
		ReceiptRef = receiptRef;
	}

	public java.lang.String getBatchRef() {
		return BatchRef;
	}

	public void setBatchRef(java.lang.String batchRef) {
		BatchRef = batchRef;
	}

	public java.lang.String getPayeeRef() {
		return PayeeRef;
	}

	public void setPayeeRef(java.lang.String payeeRef) {
		PayeeRef = payeeRef;
	}

	public java.lang.String getPayeeName() {
		return PayeeName;
	}

	public void setPayeeName(java.lang.String payeeName) {
		PayeeName = payeeName;
	}

	public java.lang.String getAccountNumber() {
		return AccountNumber;
	}

	public void setAccountNumber(java.lang.String accountNumber) {
		AccountNumber = accountNumber;
	}

	public java.lang.String getSortCode() {
		return SortCode;
	}

	public void setSortCode(java.lang.String sortCode) {
		SortCode = sortCode;
	}

	public java.lang.String getPaymentReceiptMethod() {
		return PaymentReceiptMethod;
	}

	public void setPaymentReceiptMethod(java.lang.String paymentReceiptMethod) {
		PaymentReceiptMethod = paymentReceiptMethod;
	}

	public java.lang.String getPaymentAmount() {
		return PaymentAmount;
	}

	public void setPaymentAmount(java.lang.String paymentAmount) {
		PaymentAmount = paymentAmount;
	}

	public java.lang.Integer getPayAmountSort() {
		return PayAmountSort;
	}

	public void setPayAmountSort(java.lang.Integer payAmountSort) {
		PayAmountSort = payAmountSort;
	}

	public java.lang.String getReceiptAmount() {
		return ReceiptAmount;
	}

	public void setReceiptAmount(java.lang.String receiptAmount) {
		ReceiptAmount = receiptAmount;
	}

	public java.lang.Integer getRecAmountSort() {
		return RecAmountSort;
	}

	public void setRecAmountSort(java.lang.Integer recAmountSort) {
		RecAmountSort = recAmountSort;
	}

	public java.lang.String getSession() {
		return Session;
	}

	public void setSession(java.lang.String session) {
		Session = session;
	}

	public java.util.Date getDateSort() {
		return dateSort;
	}

	public void setDateSort(java.util.Date dateSort) {
		this.dateSort = dateSort;
	}

}