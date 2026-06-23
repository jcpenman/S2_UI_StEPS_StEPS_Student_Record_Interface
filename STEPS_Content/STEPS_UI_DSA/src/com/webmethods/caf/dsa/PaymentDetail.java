package com.webmethods.caf.dsa;

public class PaymentDetail extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String paymentId;
	private String awardInstalmentId;
	private String dsaAllowanceId;
	private String payeeType;
	private String payeeId;
	private String amount;
	private String paymentMethod;
	private String batchDate;
	private String processDate;
	private String dsaPaymentStatus;
	private String paymentType;
	private String batchRef;
	private String reissueFlag;
	private String amountRate;
	private String reference;
	private String periodStartDate;
	private String periodEndDate;
	private String receiptRequired;
	private String receiptReceived;
	private String receiptAmount;
	private String invoiceRef;
	private String notes;
	private String lastUpdatedBy;
	private String lastUpdatedOn;

	/**
     * Allows View classes in different package to clear bean values 
     */
	public void publicRelease() {
		release();
	}
	
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.paymentId = null;
    	this.awardInstalmentId = null;
    	this.dsaAllowanceId = null;
    	this.payeeType = null;
    	this.payeeId = null;
    	this.amount = null;
    	this.paymentMethod = null;
    	this.batchDate = null;
    	this.processDate = null;
    	this.dsaPaymentStatus = null;
    	this.paymentType = null;
    	this.batchRef = null;
    	this.reissueFlag = null;
    	this.amountRate = null;
    	this.reference = null;
    	this.periodStartDate = null;
    	this.periodEndDate = null;
    	this.receiptRequired = null;
    	this.receiptReceived = null;
    	this.receiptAmount = null;
    	this.invoiceRef = null;
    	this.notes = null;
    	this.lastUpdatedBy = null;
    	this.lastUpdatedOn = null;
    }

    /**
	 * @return the paymentId
	 */
	public String getPaymentId() {
		return paymentId;
	}
	/**
	 * @param paymentId the paymentId to set
	 */
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	/**
	 * @return the awardInstalmentid
	 */
	public String getAwardInstalmentId() {
		return awardInstalmentId;
	}
	/**
	 * @param awardInstalmentId the awardInstalmentid to set
	 */
	public void setAwardInstalmentId(String awardInstalmentId) {
		this.awardInstalmentId = awardInstalmentId;
	}
	/**
	 * @return the dsaAllowanceId
	 */
	public String getDsaAllowanceId() {
		return dsaAllowanceId;
	}
	/**
	 * @param dsaAllowanceId the dsaAllowanceId to set
	 */
	public void setDsaAllowanceId(String dsaAllowanceId) {
		this.dsaAllowanceId = dsaAllowanceId;
	}
	/**
	 * @return the payeeType
	 */
	public String getPayeeType() {
		return payeeType;
	}
	/**
	 * @param payeeType the payeeType to set
	 */
	public void setPayeeType(String payeeType) {
		this.payeeType = payeeType;
	}
	/**
	 * @return the payeeId
	 */
	public String getPayeeId() {
		return payeeId;
	}
	/**
	 * @param payeeId the payeeId to set
	 */
	public void setPayeeId(String payeeId) {
		this.payeeId = payeeId;
	}
	/**
	 * @return the amount
	 */
	public String getAmount() {
		return amount;
	}
	/**
	 * @param amount the amount to set
	 */
	public void setAmount(String amount) {
		this.amount = amount;
	}
	/**
	 * @return the paymentMethod
	 */
	public String getPaymentMethod() {
		return paymentMethod;
	}
	/**
	 * @param paymentMethod the paymentMethod to set
	 */
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	/**
	 * @return the batchDate
	 */
	public String getBatchDate() {
		return batchDate;
	}
	/**
	 * @param batchDate the batchDate to set
	 */
	public void setBatchDate(String batchDate) {
		this.batchDate = batchDate;
	}
	/**
	 * @return the processdate
	 */
	public String getProcessDate() {
		return processDate;
	}
	/**
	 * @param processDate the processdate to set
	 */
	public void setProcessDate(String processDate) {
		this.processDate = processDate;
	}
	/**
	 * @return the dsaPaymentStatus
	 */
	public String getDsaPaymentStatus() {
		return dsaPaymentStatus;
	}
	/**
	 * @param dsaPaymentStatus the dsaPaymentStatus to set
	 */
	public void setDsaPaymentStatus(String dsaPaymentStatus) {
		this.dsaPaymentStatus = dsaPaymentStatus;
	}
	/**
	 * @return the paymentType
	 */
	public String getPaymentType() {
		return paymentType;
	}
	/**
	 * @param paymentType the paymentType to set
	 */
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	/**
	 * @return the batchRef
	 */
	public String getBatchRef() {
		return batchRef;
	}
	/**
	 * @param batchRef the batchRef to set
	 */
	public void setBatchRef(String batchRef) {
		this.batchRef = batchRef;
	}
	/**
	 * @return the reissueFlag
	 */
	public String getReissueFlag() {
		return reissueFlag;
	}
	/**
	 * @param reissueFlag the reissueFlag to set
	 */
	public void setReissueFlag(String reissueFlag) {
		this.reissueFlag = reissueFlag;
	}
	/**
	 * @return the amountRate
	 */
	public String getAmountRate() {
		return amountRate;
	}
	/**
	 * @param amountRate the amountRate to set
	 */
	public void setAmountRate(String amountRate) {
		this.amountRate = amountRate;
	}
	/**
	 * @return the reference
	 */
	public String getReference() {
		return reference;
	}
	/**
	 * @param reference the reference to set
	 */
	public void setReference(String reference) {
		this.reference = reference;
	}
	/**
	 * @return the periodStartDate
	 */
	public String getPeriodStartDate() {
		return periodStartDate;
	}
	/**
	 * @param periodStartDate the periodStartDate to set
	 */
	public void setPeriodStartDate(String periodStartDate) {
		this.periodStartDate = periodStartDate;
	}
	/**
	 * @return the periodendDate
	 */
	public String getPeriodEndDate() {
		return periodEndDate;
	}
	/**
	 * @param periodEndDate the periodendDate to set
	 */
	public void setPeriodEndDate(String periodEndDate) {
		this.periodEndDate = periodEndDate;
	}
	/**
	 * @return the receiptRequired
	 */
	public String getReceiptRequired() {
		return receiptRequired;
	}
	/**
	 * @param receiptRequired the receiptRequired to set
	 */
	public void setReceiptRequired(String receiptRequired) {
		this.receiptRequired = receiptRequired;
	}
	/**
	 * @return the receiptReceived
	 */
	public String getReceiptReceived() {
		return receiptReceived;
	}
	/**
	 * @param receiptReceived the receiptReceived to set
	 */
	public void setReceiptReceived(String receiptReceived) {
		this.receiptReceived = receiptReceived;
	}
	/**
	 * @return the receiptAmount
	 */
	public String getReceiptAmount() {
		return receiptAmount;
	}
	/**
	 * @param receiptAmount the receiptAmount to set
	 */
	public void setReceiptAmount(String receiptAmount) {
		this.receiptAmount = receiptAmount;
	}
	/**
	 * @return the invoiceRef
	 */
	public String getInvoiceRef() {
		return invoiceRef;
	}
	/**
	 * @param invoiceRef the invoiceRef to set
	 */
	public void setInvoiceRef(String invoiceRef) {
		this.invoiceRef = invoiceRef;
	}
	/**
	 * @return the notes
	 */
	public String getNotes() {
		return notes;
	}
	/**
	 * @param notes the notes to set
	 */
	public void setNotes(String notes) {
		this.notes = notes;
	}
	/**
	 * @return the lastUpdatedBy
	 */
	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}
	/**
	 * @param lastUpdatedBy the lastUpdatedBy to set
	 */
	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}
	/**
	 * @return the lastUpdatedOn
	 */
	public String getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	/**
	 * @param lastUpdatedOn the lastUpdatedOn to set
	 */
	public void setLastUpdatedOn(String lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	
}
