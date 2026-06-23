package com.webmethods.caf.studentquery;

public class DisabledStudentsAllowance extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String disabilityType;
	private String dateApplicationReceived;
	private Boolean isPriorityApplication;
	private Boolean isReferred;
	private String dateReferralAccessCentre;
	private String referralReason;
	private String assessmentCentre;
	private Boolean isRejected;
	private String rejectionReason;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.disabilityType = "";
    	this.dateApplicationReceived = "";
    	this.isPriorityApplication = false;
    	this.isReferred = false;
    	this.dateReferralAccessCentre = "";
    	this.referralReason = "";
    	this.assessmentCentre = "";
    	this.isRejected = false;
    	this.rejectionReason = "";
    }
	public String getDisabilityType() {
		return disabilityType;
	}
	public void setDisabilityType(String disabilityType) {
		this.disabilityType = disabilityType;
	}
	public String getDateApplicationReceived() {
		return dateApplicationReceived;
	}
	public void setDateApplicationReceived(String dateApplicationReceived) {
		this.dateApplicationReceived = dateApplicationReceived;
	}
	public Boolean getIsPriorityApplication() {
		return isPriorityApplication;
	}
	public void setIsPriorityApplication(Boolean isPriorityApplication) {
		this.isPriorityApplication = isPriorityApplication;
	}
	public Boolean getIsReferred() {
		return isReferred;
	}
	public void setIsReferred(Boolean isReferred) {
		this.isReferred = isReferred;
	}
	public String getDateReferralAccessCentre() {
		return dateReferralAccessCentre;
	}
	public void setDateReferralAccessCentre(String dateReferralAccessCentre) {
		this.dateReferralAccessCentre = dateReferralAccessCentre;
	}
	public String getReferralReason() {
		return referralReason;
	}
	public void setReferralReason(String referralReason) {
		this.referralReason = referralReason;
	}
	public String getAssessmentCentre() {
		return assessmentCentre;
	}
	public void setAssessmentCentre(String assessmentCentre) {
		this.assessmentCentre = assessmentCentre;
	}
	public Boolean getIsRejected() {
		return isRejected;
	}
	public void setIsRejected(Boolean isRejected) {
		this.isRejected = isRejected;
	}
	public String getRejectionReason() {
		return rejectionReason;
	}
	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	};
}