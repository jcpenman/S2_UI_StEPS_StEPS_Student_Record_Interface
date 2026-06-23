package com.webmethods.caf.studentquery;

public class StudentPayments extends
		com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String PaymentRef;
	private java.lang.String BatchRef;
	private java.lang.String PayeeRef;
	private java.lang.String PayeeName;
	private java.lang.String AccountNumber;
	private java.lang.String SortCode;
	private java.lang.String PaymentMethod;
	private java.lang.String PaymentRunDate;
	private java.lang.String PaymentAmount;
	private java.lang.String PaymentDate;
	private java.lang.String ReturnedDate;
	private java.lang.String PaymentStatus;

	/**
	 * Override this method to release any resources associated with this
	 * session. Please note, the FacesContext is not valid for this function
	 */
	protected void release() {
		this.PaymentRef = null;
		this.BatchRef = null;
		this.PayeeRef = null;
		this.PayeeName = null;
		this.AccountNumber = null;
		this.SortCode = null;
		this.PaymentMethod = null;
		this.PaymentRunDate = null;
		this.PaymentAmount = null;
		this.PaymentDate = null;
		this.ReturnedDate = null;
		this.PaymentStatus = null;
	}

	public java.lang.String getPaymentRef() {
		return PaymentRef;
	}

	public void setPaymentRef(java.lang.String value) {
		this.PaymentRef = value;
	}

	public java.lang.String getBatchRef() {
		return BatchRef;
	}

	public void setBatchRef(java.lang.String value) {
		this.BatchRef = value;
	}

	public java.lang.String getPayeeRef() {
		return PayeeRef;
	}

	public void setPayeeRef(java.lang.String value) {
		this.PayeeRef = value;
	}

	public java.lang.String getPayeeName() {
		return PayeeName;
	}

	public void setPayeeName(java.lang.String value) {
		this.PayeeName = value;
	}

	public java.lang.String getAccountNumber() {
		return AccountNumber;
	}

	public void setAccountNumber(java.lang.String value) {
		this.AccountNumber = value;
	}

	public java.lang.String getSortCode() {
		return SortCode;
	}

	public void setSortCode(java.lang.String value) {
		this.SortCode = value;
	}

	public java.lang.String getPaymentMethod() {
		return PaymentMethod;
	}

	public void setPaymentMethod(java.lang.String value) {
		this.PaymentMethod = value;
	}

	public java.lang.String getPaymentRunDate() {
		return PaymentRunDate;
	}

	public void setPaymentRunDate(java.lang.String value) {
		this.PaymentRunDate = value;
	}

	public java.lang.String getPaymentAmount() {
		return PaymentAmount;
	}

	public void setPaymentAmount(java.lang.String value) {
		this.PaymentAmount = value;
	}

	public java.lang.String getPaymentDate() {
		return PaymentDate;
	}

	public void setPaymentDate(java.lang.String value) {
		this.PaymentDate = value;
	}

	public java.lang.String getReturnedDate() {
		return ReturnedDate;
	}

	public void setReturnedDate(java.lang.String value) {
		this.ReturnedDate = value;
	}

	public java.lang.String getPaymentStatus() {
		return PaymentStatus;
	}

	public void setPaymentStatus(java.lang.String value) {
		this.PaymentStatus = value;
	}
}