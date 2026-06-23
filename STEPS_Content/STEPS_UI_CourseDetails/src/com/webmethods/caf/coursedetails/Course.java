/**
 * 
 */
package com.webmethods.caf.coursedetails;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is used to contain the data relating to a Students course
 * @author Paddy
 *
 */
@ManagedBean(name = "Course")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class Course extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String applicationStatus;
	private java.lang.Boolean noTrace;
	private java.lang.String institutionCode;
	private java.lang.String institutionName;
	private java.lang.String courseCode;
	private java.lang.String courseName;
	private java.lang.String courseYear;
	private java.lang.String graduationYear;
	private java.lang.String educationLevel;
	private java.lang.String subject;
	private java.lang.String studyStartDate;
	private java.lang.String courseChangeDate;
	private java.lang.Boolean isPGCE;
	private java.lang.Boolean isPartTimePG;
	private java.lang.Boolean isSandwichPaid;
	private java.lang.Boolean isSandwichUnpaid;
	private java.lang.Boolean isRepeatYear;
	private java.lang.String withdrawDate;
	private java.lang.String awardEndReason;
	private java.lang.Boolean isSelfFunding;
	private java.lang.String missingInformation;
	private java.lang.String paymentRoute;
	private java.lang.String feeOverrideAmount;
	private java.lang.Boolean isPSASNonFeeLoan;
	private java.lang.String crseId;
	private java.lang.Boolean isLatestSCY;
	private java.lang.Boolean isPGCertDIP;
	private java.lang.String schemeType;
	private java.lang.Boolean isLeaveOfAbsenceNMSB;
	private java.lang.String leaveOfAbsenceReturnDate;
	private java.lang.Boolean isCovidExtension;
	private java.lang.Boolean isDSAOnly;
	private java.lang.Boolean preStudyReviewed;
	private java.lang.Boolean preStudyIneligible;
	private java.lang.String isReviewedNull;


	/**
     * This method sets the beans fields back to default values 
     */
    protected void release() {
    	this.setApplicationStatus("");
    	this.setNoTrace(false);
    	this.setInstitutionCode("");
    	this.setInstitutionName("");
    	this.setCourseCode("");
    	this.setCourseName("");
    	this.setCourseYear("");
    	this.setGraduationYear("");
    	this.setEducationLevel("");
    	this.setSubject("");
    	this.setStudyStartDate("");
    	this.setCourseChangeDate("");
    	this.setIsPGCE(false);
    	this.setIsPartTimePG(false);
    	this.setIsSandwichPaid(false);
    	this.setIsSandwichUnpaid(false);
    	this.setIsRepeatYear(false);
    	this.setWithdrawDate("");
    	this.setAwardEndReason("");
    	this.setIsSelfFunding(false);
    	this.setMissingInformation("");
    	this.setPaymentRoute("");
    	this.setFeeOverrideAmount("");
    	this.setIsPSASNonFeeLoan(false);
    	this.setCrseId("");
    	this.setIsLatestSCY(false);
    	this.setIsPGCertDIP(false);
    	this.setSchemeType("");
    	
    }

	public java.lang.String getApplicationStatus()  {
		
		return applicationStatus;
	}

	public void setApplicationStatus(java.lang.String applicationStatus)  {
		this.applicationStatus = applicationStatus;
	}

	public java.lang.Boolean getNoTrace()  {
		
		return noTrace;
	}

	public void setNoTrace(java.lang.Boolean noTrace)  {
		this.noTrace = noTrace;
	}

	public java.lang.String getInstitutionCode()  {
		
		return institutionCode;
	}

	public void setInstitutionCode(java.lang.String institutionCode)  {
		this.institutionCode = institutionCode;
	}

	public java.lang.String getInstitutionName()  {
		
		return institutionName;
	}

	public void setInstitutionName(java.lang.String institutionName)  {
		this.institutionName = institutionName;
	}

	public java.lang.String getCourseCode()  {
		
		return courseCode;
	}

	public void setCourseCode(java.lang.String courseCode)  {
		this.courseCode = courseCode;
	}

	public java.lang.String getCourseName()  {
		
		return courseName;
	}

	public void setCourseName(java.lang.String courseName)  {
		this.courseName = courseName;
	}

	public java.lang.String getCourseYear()  {
		
		return courseYear;
	}

	public void setCourseYear(java.lang.String courseYear)  {
		this.courseYear = courseYear;
	}

	public java.lang.String getGraduationYear()  {
		
		return graduationYear;
	}

	public void setGraduationYear(java.lang.String graduationYear)  {
		this.graduationYear = graduationYear;
	}

	public java.lang.String getEducationLevel()  {
		
		return educationLevel;
	}

	public void setEducationLevel(java.lang.String educationLevel)  {
		this.educationLevel = educationLevel;
	}

	public java.lang.String getSubject()  {
		
		return subject;
	}

	public void setSubject(java.lang.String subject)  {
		this.subject = subject;
	}

	public java.lang.String getStudyStartDate()  {
		
		return studyStartDate;
	}

	public void setStudyStartDate(java.lang.String studyStartDate)  {
		this.studyStartDate = studyStartDate;
	}

	public java.lang.String getCourseChangeDate()  {
		
		return courseChangeDate;
	}

	public void setCourseChangeDate(java.lang.String courseChangeDate)  {
		this.courseChangeDate = courseChangeDate;
	}

	public java.lang.Boolean getIsPGCE()  {
		
		return isPGCE;
	}

	public void setIsPGCE(java.lang.Boolean isPGCE)  {
		this.isPGCE = isPGCE;
	}

	public java.lang.Boolean getIsPartTimePG()  {
		
		return isPartTimePG;
	}

	public void setIsPartTimePG(java.lang.Boolean isPartTimePG)  {
		this.isPartTimePG = isPartTimePG;
	}

	public java.lang.Boolean getIsSandwichPaid()  {
		
		return isSandwichPaid;
	}

	public void setIsSandwichPaid(java.lang.Boolean isSandwichPaid)  {
		this.isSandwichPaid = isSandwichPaid;
	}

	public java.lang.Boolean getIsSandwichUnpaid()  {
		
		return isSandwichUnpaid;
	}

	public void setIsSandwichUnpaid(java.lang.Boolean isSandwichUnpaid)  {
		this.isSandwichUnpaid = isSandwichUnpaid;
	}

	public java.lang.Boolean getIsRepeatYear()  {
		
		return isRepeatYear;
	}

	public void setIsRepeatYear(java.lang.Boolean isRepeatYear)  {
		this.isRepeatYear = isRepeatYear;
	}

	public java.lang.String getWithdrawDate()  {
		
		return withdrawDate;
	}

	public void setWithdrawDate(java.lang.String withdrawDate)  {
		this.withdrawDate = withdrawDate;
	}
	
	public java.lang.String getAwardEndReason()  {
		
		return awardEndReason;
	}

	public void setAwardEndReason(java.lang.String awardEndReason) {
		this.awardEndReason = awardEndReason;
	}

	public java.lang.Boolean getIsSelfFunding()  {
		
		return isSelfFunding;
	}

	public void setIsSelfFunding(java.lang.Boolean isSelfFunding)  {
		this.isSelfFunding = isSelfFunding;
	}

	public java.lang.String getMissingInformation()  {
		
		return missingInformation;
	}

	public void setMissingInformation(java.lang.String missingInformation)  {
		this.missingInformation = missingInformation;
	}

	public java.lang.String getPaymentRoute()  {
		
		return paymentRoute;
	}

	public void setPaymentRoute(java.lang.String paymentRoute)  {
		this.paymentRoute = paymentRoute;
	}

	public java.lang.String getFeeOverrideAmount()  {
		
		return feeOverrideAmount;
	}

	public void setFeeOverrideAmount(java.lang.String feeOverrideAmount)  {
		this.feeOverrideAmount = feeOverrideAmount;
	}

	public java.lang.Boolean getIsPSASNonFeeLoan()  {
		
		return isPSASNonFeeLoan;
	}

	public void setIsPSASNonFeeLoan(java.lang.Boolean isPSASNonFeeLoan)  {
		this.isPSASNonFeeLoan = isPSASNonFeeLoan;
	};
	/**
	 * @return the crseId
	 */
	public java.lang.String getCrseId() {
		return crseId;
	}

	/**
	 * @param crseId the crseId to set
	 */
	public void setCrseId(java.lang.String crseId) {
		this.crseId = crseId;
	}


	public java.lang.Boolean getIsLatestSCY() {
		return isLatestSCY;
	}

	public void setIsLatestSCY(java.lang.Boolean isLatestSCY) {
		this.isLatestSCY = isLatestSCY;
	}

	public java.lang.Boolean getIsPGCertDIP() {
		return isPGCertDIP;
	}

	public void setIsPGCertDIP(java.lang.Boolean isPGCertDIP) {
		this.isPGCertDIP = isPGCertDIP;
	}

	public java.lang.String getSchemeType()  {
		
		return schemeType;
	}

	public void setSchemeType(java.lang.String schemeType) {
		this.schemeType = schemeType;
	}

	public java.lang.Boolean getIsLeaveOfAbsenceNMSB()  {
		
		return isLeaveOfAbsenceNMSB;
	}

	public void setIsLeaveOfAbsenceNMSB(java.lang.Boolean isLeaveOfAbsenceNMSB)  {
		this.isLeaveOfAbsenceNMSB = isLeaveOfAbsenceNMSB;
	}

	public java.lang.String getLeaveOfAbsenceReturnDate()  {
		
		return leaveOfAbsenceReturnDate;
	}

	public void setLeaveOfAbsenceReturnDate(java.lang.String leaveOfAbsenceReturnDate)  {
		this.leaveOfAbsenceReturnDate = leaveOfAbsenceReturnDate;
	}
	
	public java.lang.Boolean getIsCovidExtension() {
		return isCovidExtension;
	}

	public void setIsCovidExtension(java.lang.Boolean isCovidExtension) {
		this.isCovidExtension = isCovidExtension;
	}

	public java.lang.Boolean getIsDSAOnly() {
		return isDSAOnly;
	}

	public void setIsDSAOnly(java.lang.Boolean isDSAOnly) {
		this.isDSAOnly = isDSAOnly;
	}

	public java.lang.Boolean getPreStudyReviewed() {
		return preStudyReviewed;
	}

	public void setPreStudyReviewed(java.lang.Boolean preStudyReviewed) {
		this.preStudyReviewed = preStudyReviewed;
	}

	public java.lang.Boolean getPreStudyIneligible() {
		return preStudyIneligible;
	}

	public void setPreStudyIneligible(java.lang.Boolean preStudyIneligible) {
		this.preStudyIneligible = preStudyIneligible;
	}

	public java.lang.String getIsReviewedNull() {
		return isReviewedNull;
	}

	public void setIsReviewedNull(java.lang.String isReviewedNull) {
		this.isReviewedNull = isReviewedNull;
	}
	
	

}