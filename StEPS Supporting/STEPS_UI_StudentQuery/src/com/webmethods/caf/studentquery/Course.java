package com.webmethods.caf.studentquery;

public class Course extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private String studyCommencementSession;
	private String studentType;
	private String schemeType;
	private String applicationStatus;
	private String institutionCode;
	private String courseCode;
	private String courseId;
	private String educationLevel;
	private String subject;
	private String courseYear;
	private String graduationYear;
	private String studyStartDate;
	private Boolean isPSASPT;
	private Boolean isSandwichPaid;
	private Boolean isSandwichUnpaid;
	private Boolean isRepeat;
	private String courseChangeDate;
	private String withdrawDate;
	private Boolean isSelfFunding;
	private String missingInformation;
	private String studentInAttendance;
	private String coaDate;
	private Boolean isNonAttendanceActioned;
	private String nonAttendanceDate;
	private String zRefusalStatus;
	private String zRefusalDate;
	private String zCancelledDate;
	private String bursaryDeductions;
	private Boolean isPGCE;
	private Boolean isCrseSuspended;
	private Boolean isAttendanceRequired;
	private String heiPaymentRoute;
	private Boolean isSDSDataConsent;
	private Boolean isCurrentlyCalculated;
	private Boolean isPGCertDip;
	private Boolean isErasmus;
	private Boolean isLatestSCY;
	private Boolean isPSASNonFeeLoan;
	private String feeOverrideAmount;
	private java.lang.Boolean isCompletedLearnerJourney;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.studyCommencementSession = "";
    	this.studentType = "";
    	this.schemeType = "";
    	this.applicationStatus = "";
    	this.institutionCode = "";
    	this.courseCode = "";
    	this.courseId = "";
    	this.educationLevel = "";
    	this.subject = "";
    	this.courseYear = "";
    	this.graduationYear = "";
    	this.studyStartDate = "";
    	this.isPSASPT = false;
    	this.isSandwichPaid = false;
    	this.isSandwichUnpaid = false;
    	this.isRepeat = false;
    	this.courseChangeDate = "";
    	this.withdrawDate = "";
    	this.isSelfFunding = false;
    	this.missingInformation = "";
    	this.studentInAttendance = "";
    	this.coaDate = "";
    	this.isNonAttendanceActioned = false;
    	this.nonAttendanceDate = "";
    	this.zRefusalStatus = "";
    	this.zRefusalDate = "";
    	this.zCancelledDate = "";
    	this.bursaryDeductions = "";
    	this.isPGCE = false;
    	this.isCrseSuspended = false;
    	this.isAttendanceRequired = false;
    	this.heiPaymentRoute = "";
    	this.isSDSDataConsent = false;
    	this.isCurrentlyCalculated = false;
    	this.isPGCertDip = false;
    	this.isErasmus = false;
    	this.isLatestSCY = false;
    	this.isPSASNonFeeLoan = false;
    	this.feeOverrideAmount = "";
    	this.isCompletedLearnerJourney = false;
    }
	public String getStudyCommencementSession() {
		return studyCommencementSession;
	}
	public void setStudyCommencementSession(String studyCommencementSession) {
		this.studyCommencementSession = studyCommencementSession;
	}
	public String getStudentType() {
		return studentType;
	}
	public void setStudentType(String studentType) {
		this.studentType = studentType;
	}
	public String getSchemeType() {
		return schemeType;
	}
	public void setSchemeType(String schemeType) {
		this.schemeType = schemeType;
	}
	public String getApplicationStatus() {
		return applicationStatus;
	}
	public void setApplicationStatus(String applicationStatus) {
		this.applicationStatus = applicationStatus;
	}
	public String getInstitutionCode() {
		return institutionCode;
	}
	public void setInstitutionCode(String institutionCode) {
		this.institutionCode = institutionCode;
	}
	public String getCourseCode() {
		return courseCode;
	}
	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}
	public String getCourseId() {
		return courseId;
	}
	public void setCourseId(String courseId) {
		this.courseId = courseId;
	}
	public String getEducationLevel() {
		return educationLevel;
	}
	public void setEducationLevel(String educationLevel) {
		this.educationLevel = educationLevel;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getCourseYear() {
		return courseYear;
	}
	public void setCourseYear(String courseYear) {
		this.courseYear = courseYear;
	}
	public String getGraduationYear() {
		return graduationYear;
	}
	public void setGraduationYear(String graduationYear) {
		this.graduationYear = graduationYear;
	}
	public String getStudyStartDate() {
		return studyStartDate;
	}
	public void setStudyStartDate(String studyStartDate) {
		this.studyStartDate = studyStartDate;
	}
	public Boolean getIsPSASPT() {
		return isPSASPT;
	}
	public void setIsPSASPT(Boolean isPSASPT) {
		this.isPSASPT = isPSASPT;
	}
	public Boolean getIsSandwichPaid() {
		return isSandwichPaid;
	}
	public void setIsSandwichPaid(Boolean isSandwichPaid) {
		this.isSandwichPaid = isSandwichPaid;
	}
	public Boolean getIsSandwichUnpaid() {
		return isSandwichUnpaid;
	}
	public void setIsSandwichUnpaid(Boolean isSandwichUnpaid) {
		this.isSandwichUnpaid = isSandwichUnpaid;
	}
	public Boolean getIsRepeat() {
		return isRepeat;
	}
	public void setIsRepeat(Boolean isRepeat) {
		this.isRepeat = isRepeat;
	}
	public String getCourseChangeDate() {
		return courseChangeDate;
	}
	public void setCourseChangeDate(String courseChangeDate) {
		this.courseChangeDate = courseChangeDate;
	}
	public String getWithdrawDate() {
		return withdrawDate;
	}
	public void setWithdrawDate(String withdrawDate) {
		this.withdrawDate = withdrawDate;
	}
	public Boolean getIsSelfFunding() {
		return isSelfFunding;
	}
	public void setIsSelfFunding(Boolean isSelfFunding) {
		this.isSelfFunding = isSelfFunding;
	}
	public String getMissingInformation() {
		return missingInformation;
	}
	public void setMissingInformation(String missingInformation) {
		this.missingInformation = missingInformation;
	}
	public String getStudentInAttendance() {
		return studentInAttendance;
	}
	public void setStudentInAttendance(String studentInAttendance) {
		this.studentInAttendance = studentInAttendance;
	}
	public String getCoaDate() {
		return coaDate;
	}
	public void setCoaDate(String coaDate) {
		this.coaDate = coaDate;
	}
	public Boolean getIsNonAttendanceActioned() {
		return isNonAttendanceActioned;
	}
	public void setIsNonAttendanceActioned(Boolean isNonAttendanceActioned) {
		this.isNonAttendanceActioned = isNonAttendanceActioned;
	}
	public String getNonAttendanceDate() {
		return nonAttendanceDate;
	}
	public void setNonAttendanceDate(String nonAttendanceDate) {
		this.nonAttendanceDate = nonAttendanceDate;
	}
	public String getZRefusalStatus() {
		return zRefusalStatus;
	}
	public void setZRefusalStatus(String refusalStatus) {
		zRefusalStatus = refusalStatus;
	}
	public String getZRefusalDate() {
		return zRefusalDate;
	}
	public void setZRefusalDate(String refusalDate) {
		zRefusalDate = refusalDate;
	}
	public String getZCancelledDate() {
		return zCancelledDate;
	}
	public void setZCancelledDate(String cancelledDate) {
		zCancelledDate = cancelledDate;
	}
	public String getBursaryDeductions() {
		return bursaryDeductions;
	}
	public void setBursaryDeductions(String bursaryDeductions) {
		this.bursaryDeductions = bursaryDeductions;
	}
	public Boolean getIsPGCE() {
		return isPGCE;
	}
	public void setIsPGCE(Boolean isPGCE) {
		this.isPGCE = isPGCE;
	}
	public Boolean getIsCrseSuspended() {
		return isCrseSuspended;
	}
	public void setIsCrseSuspended(Boolean isCrseSuspended) {
		this.isCrseSuspended = isCrseSuspended;
	}
	public Boolean getIsAttendanceRequired() {
		return isAttendanceRequired;
	}
	public void setIsAttendanceRequired(Boolean isAttendanceRequired) {
		this.isAttendanceRequired = isAttendanceRequired;
	}
	public String getHeiPaymentRoute() {
		return heiPaymentRoute;
	}
	public void setHeiPaymentRoute(String heiPaymentRoute) {
		this.heiPaymentRoute = heiPaymentRoute;
	}
	public Boolean getIsSDSDataConsent() {
		return isSDSDataConsent;
	}
	public void setIsSDSDataConsent(Boolean isSDSDataConsent) {
		this.isSDSDataConsent = isSDSDataConsent;
	}
	public Boolean getIsCurrentlyCalculated() {
		return isCurrentlyCalculated;
	}
	public void setIsCurrentlyCalculated(Boolean isCurrentlyCalculated) {
		this.isCurrentlyCalculated = isCurrentlyCalculated;
	}
	public Boolean getIsPGCertDip() {
		return isPGCertDip;
	}
	public void setIsPGCertDip(Boolean isPGCertDip) {
		this.isPGCertDip = isPGCertDip;
	}
	public Boolean getIsErasmus() {
		return isErasmus;
	}
	public void setIsErasmus(Boolean isErasmus) {
		this.isErasmus = isErasmus;
	}
	public Boolean getIsLatestSCY() {
		return isLatestSCY;
	}
	public void setIsLatestSCY(Boolean isLatestSCY) {
		this.isLatestSCY = isLatestSCY;
	}
	public Boolean getIsPSASNonFeeLoan() {
		return isPSASNonFeeLoan;
	}
	public void setIsPSASNonFeeLoan(Boolean isPSASNonFeeLoan) {
		this.isPSASNonFeeLoan = isPSASNonFeeLoan;
	}
	public String getFeeOverrideAmount() {
		return feeOverrideAmount;
	}
	public void setFeeOverrideAmount(String feeOverrideAmount) {
		this.feeOverrideAmount = feeOverrideAmount;
	}
	public java.lang.Boolean getIsCompletedLearnerJourney()  {
		
		return isCompletedLearnerJourney;
	}
	public void setIsCompletedLearnerJourney(java.lang.Boolean isCompletedLearnerJourney)  {
		this.isCompletedLearnerJourney = isCompletedLearnerJourney;
	};
}