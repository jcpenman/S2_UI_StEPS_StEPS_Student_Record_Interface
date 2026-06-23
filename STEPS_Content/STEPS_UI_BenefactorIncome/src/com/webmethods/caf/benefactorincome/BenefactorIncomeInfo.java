/**
 * 
 */
package com.webmethods.caf.benefactorincome;

/**
 * @author Paddy
 *
 */
public class BenefactorIncomeInfo extends com.webmethods.caf.faces.bean.BaseFacesSessionBean implements Cloneable {

	private String benefactorName;
	private String payeIncome;
	private String selfEmployment;
	private String pension;
	private String benefit;
	private String nationalSavingsIncome;
	private String bankInterest;
	private String dividend;
	private String property;
	private String workingTaxCredit;
	private String otherIncome;
	private String otherDeductions;
	private String requestSentDate;
	private boolean p60Req;
	private boolean schedDReq;
	private boolean pensionReq;
	private boolean benefitReq;
	private boolean workingTaxCreditReq;
	private boolean schedAReq;
	private boolean otherDeductionsReq;
	private boolean benefactorHEIConsent;
	private boolean employmentSupportAllowance;
	private boolean incapacityBenefit;
	private boolean incomeSupport;
	private boolean invalidityBenefit;
	private boolean jobseekersAllowance;
	private boolean maintenancePayment;
	private boolean unemployed;
	private boolean retired;
	private boolean qaReceived;
	private boolean suppressReminder;
	private String incomeStatus;
	private String incomeType;
	private String reasonNoIncome;
	private String reasonNoBenIncomeId;
	private String otherIncomeDetails;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.setBenefactorName("");
    	this.setPayeIncome("0.00");
    	this.setSelfEmployment("0.00");
    	this.setBenefit("0.00");
    	this.setNationalSavingsIncome("0.00");
    	this.setBankInterest("0.00");
    	this.setDividend("0.00");
    	this.setProperty("0.00");
		//----------------------------------------------------------------------
		//StEPSDefect476
		//----------------------------------------------------------------------		
    	this.setPension("0.00");
		//----------------------------------------------------------------------		    	
    	this.setWorkingTaxCredit("0.00");
    	this.setOtherIncome("0.00");
    	this.setOtherDeductions("0.00");
    	this.setRequestSentDate("");
    	this.setP60Req(false);
    	this.setSchedDReq(false);
    	this.setPensionReq(false);
    	this.setBenefitReq(false);
    	this.setWorkingTaxCreditReq(false);
    	this.setSchedAReq(false);
    	this.setOtherDeductionsReq(false);
    	this.setBenefactorHEIConsent(false);
    	this.setEmploymentSupportAllowance(false);
    	this.setIncapacityBenefit(false);
    	this.setIncomeSupport(false);
    	this.setInvalidityBenefit(false);
    	this.setJobseekersAllowance(false);
    	this.setUnemployed(false);
    	this.setRetired(false);
    	this.setQaReceived(false);
    	this.setSuppressReminder(false);
    	this.setIncomeStatus("P");
    	this.setIncomeType("P");
    }
	public BenefactorIncomeInfo copy() {
		BenefactorIncomeInfo bii = null;
		try {
			bii = (BenefactorIncomeInfo) this.clone();
		} catch (CloneNotSupportedException e) {
			log(e);
		}
		return bii;
	}
	/**
	 * @return the benefactorName
	 */
	public String getBenefactorName() {
		return benefactorName;
	}
	/**
	 * @param benefactorName the benefactorName to set
	 */
	public void setBenefactorName(String benefactorName) {
		this.benefactorName = benefactorName;
	}
	/**
	 * @return the payeIncome
	 */
	public String getPayeIncome() {
		return payeIncome;
	}
	/**
	 * @param payeIncome the payeIncome to set
	 */
	public void setPayeIncome(String payeIncome) {
		this.payeIncome = payeIncome;
	}
	/**
	 * @return the selfEmployment
	 */
	public String getSelfEmployment() {
		return selfEmployment;
	}
	/**
	 * @param selfEmployment the selfEmployment to set
	 */
	public void setSelfEmployment(String selfEmployment) {
		this.selfEmployment = selfEmployment;
	}
	/**
	 * @return the pension
	 */
	public String getPension() {
		return pension;
	}
	/**
	 * @param pension the pension to set
	 */
	public void setPension(String pension) {
		this.pension = pension;
	}
	/**
	 * @return the benefit
	 */
	public String getBenefit() {
		return benefit;
	}
	/**
	 * @param benefit the benefit to set
	 */
	public void setBenefit(String benefit) {
		this.benefit = benefit;
	}
	/**
	 * @return the nationalSavingsIncome
	 */
	public String getNationalSavingsIncome() {
		return nationalSavingsIncome;
	}
	/**
	 * @param nationalSavingsIncome the nationalSavingsIncome to set
	 */
	public void setNationalSavingsIncome(String nationalSavingsIncome) {
		this.nationalSavingsIncome = nationalSavingsIncome;
	}
	/**
	 * @return the bankInterest
	 */
	public String getBankInterest() {
		return bankInterest;
	}
	/**
	 * @param bankInterest the bankInterest to set
	 */
	public void setBankInterest(String bankInterest) {
		this.bankInterest = bankInterest;
	}
	/**
	 * @return the dividend
	 */
	public String getDividend() {
		return dividend;
	}
	/**
	 * @param dividend the dividend to set
	 */
	public void setDividend(String dividend) {
		this.dividend = dividend;
	}
	/**
	 * @return the property
	 */
	public String getProperty() {
		return property;
	}
	/**
	 * @param property the property to set
	 */
	public void setProperty(String property) {
		this.property = property;
	}
	/**
	 * @return the workingTaxCredit
	 */
	public String getWorkingTaxCredit() {
		return workingTaxCredit;
	}
	/**
	 * @param workingTaxCredit the workingTaxCredit to set
	 */
	public void setWorkingTaxCredit(String workingTaxCredit) {
		this.workingTaxCredit = workingTaxCredit;
	}
	/**
	 * @return the otherIncome
	 */
	public String getOtherIncome() {
		return otherIncome;
	}
	/**
	 * @param otherIncome the otherIncome to set
	 */
	public void setOtherIncome(String otherIncome) {
		this.otherIncome = otherIncome;
	}
	/**
	 * @return the otherDeductions
	 */
	public String getOtherDeductions() {
		return otherDeductions;
	}
	/**
	 * @param otherDeductions the otherDeductions to set
	 */
	public void setOtherDeductions(String otherDeductions) {
		this.otherDeductions = otherDeductions;
	}
	/**
	 * @return the reqestSentDate
	 */
	public String getRequestSentDate() {
		return requestSentDate;
	}
	/**
	 * @param reqestSentDate the reqestSentDate to set
	 */
	public void setRequestSentDate(String reqestSentDate) {
		this.requestSentDate = reqestSentDate;
	}
	/**
	 * @return the p60Req
	 */
	public boolean isP60Req() {
		return p60Req;
	}
	/**
	 * @param req the p60Req to set
	 */
	public void setP60Req(boolean req) {
		p60Req = req;
	}
	/**
	 * @return the schedDReq
	 */
	public boolean isSchedDReq() {
		return schedDReq;
	}
	/**
	 * @param schedDReq the schedDReq to set
	 */
	public void setSchedDReq(boolean schedDReq) {
		this.schedDReq = schedDReq;
	}
	/**
	 * @return the pensionReq
	 */
	public boolean isPensionReq() {
		return pensionReq;
	}
	/**
	 * @param pensionReq the pensionReq to set
	 */
	public void setPensionReq(boolean pensionReq) {
		this.pensionReq = pensionReq;
	}
	/**
	 * @return the benefitReq
	 */
	public boolean isBenefitReq() {
		return benefitReq;
	}
	/**
	 * @param benefitReq the benefitReq to set
	 */
	public void setBenefitReq(boolean benefitReq) {
		this.benefitReq = benefitReq;
	}
	/**
	 * @return the workingTaxCreditReq
	 */
	public boolean isWorkingTaxCreditReq() {
		return workingTaxCreditReq;
	}
	/**
	 * @param workingTaxCreditReq the workingTaxCreditReq to set
	 */
	public void setWorkingTaxCreditReq(boolean workingTaxCreditReq) {
		this.workingTaxCreditReq = workingTaxCreditReq;
	}
	/**
	 * @return the schedAReq
	 */
	public boolean isSchedAReq() {
		return schedAReq;
	}
	/**
	 * @param schedAReq the schedAReq to set
	 */
	public void setSchedAReq(boolean schedAReq) {
		this.schedAReq = schedAReq;
	}
	/**
	 * @return the otherDeductionsReq
	 */
	public boolean isOtherDeductionsReq() {
		return otherDeductionsReq;
	}
	/**
	 * @param otherDeductionsReq the otherDeductionsReq to set
	 */
	public void setOtherDeductionsReq(boolean otherDeductionsReq) {
		this.otherDeductionsReq = otherDeductionsReq;
	}
	/**
	 * @return the benefactorHEIConsent
	 */
	public boolean isBenefactorHEIConsent() {
		return benefactorHEIConsent;
	}
	/**
	 * @param benefactorHEIConsent the benefactorHEIConsent to set
	 */
	public void setBenefactorHEIConsent(boolean benefactorHEIConsent) {
		this.benefactorHEIConsent = benefactorHEIConsent;
	}
	/**
	 * @return the employmentSupportAllowance
	 */
	public boolean isEmploymentSupportAllowance() {
		return employmentSupportAllowance;
	}
	/**
	 * @param employmentSupportAllowance the employmentSupportAllowance to set
	 */
	public void setEmploymentSupportAllowance(boolean employmentSupportAllowance) {
		this.employmentSupportAllowance = employmentSupportAllowance;
	}
	/**
	 * @return the incapacityBenefit
	 */
	public boolean isIncapacityBenefit() {
		return incapacityBenefit;
	}
	/**
	 * @param incapacityBenefit the incapacityBenefit to set
	 */
	public void setIncapacityBenefit(boolean incapacityBenefit) {
		this.incapacityBenefit = incapacityBenefit;
	}
	/**
	 * @return the incomeSupport
	 */
	public boolean isIncomeSupport() {
		return incomeSupport;
	}
	/**
	 * @param incomeSupport the incomeSupport to set
	 */
	public void setIncomeSupport(boolean incomeSupport) {
		this.incomeSupport = incomeSupport;
	}
	/**
	 * @return the invalidityBenefit
	 */
	public boolean isInvalidityBenefit() {
		return invalidityBenefit;
	}
	/**
	 * @param invalidityBenefit the invalidityBenefit to set
	 */
	public void setInvalidityBenefit(boolean invalidityBenefit) {
		this.invalidityBenefit = invalidityBenefit;
	}
	/**
	 * @return the jobseekersAllowance
	 */
	public boolean isJobseekersAllowance() {
		return jobseekersAllowance;
	}
	/**
	 * @param jobseekersAllowance the jobseekersAllowance to set
	 */
	public void setJobseekersAllowance(boolean jobseekersAllowance) {
		this.jobseekersAllowance = jobseekersAllowance;
	}
	/**
	 * @return the maintenancePayment
	 */
	public boolean isMaintenancePayment() {
		return maintenancePayment;
	}
	/**
	 * @param maintenancePayment the maintenancePayment to set
	 */
	public void setMaintenancePayment(boolean maintenancePayment) {
		this.maintenancePayment = maintenancePayment;
	}
	/**
	 * @return the unemployed
	 */
	public boolean isUnemployed() {
		return unemployed;
	}
	/**
	 * @param unemployed the unemployed to set
	 */
	public void setUnemployed(boolean unemployed) {
		this.unemployed = unemployed;
	}
	/**
	 * @return the retired
	 */
	public boolean isRetired() {
		return retired;
	}
	/**
	 * @param retired the retired to set
	 */
	public void setRetired(boolean retired) {
		this.retired = retired;
	}
	/**
	 * @return the qaReceived
	 */
	public boolean isQaReceived() {
		return qaReceived;
	}
	/**
	 * @param qaReceived the qaReceived to set
	 */
	public void setQaReceived(boolean qaReceived) {
		this.qaReceived = qaReceived;
	}
	/**
	 * @return the suppressReminder
	 */
	public boolean isSuppressReminder() {
		return suppressReminder;
	}
	/**
	 * @param suppressReminder the suppressReminder to set
	 */
	public void setSuppressReminder(boolean suppressReminder) {
		this.suppressReminder = suppressReminder;
	}
	/**
	 * @return the incomeStatus
	 */
	public String getIncomeStatus() {
		return incomeStatus;
	}
	/**
	 * @param incomeStatus the incomeStatus to set
	 */
	public void setIncomeStatus(String incomeStatus) {
		this.incomeStatus = incomeStatus;
	}
	/**
	 * @return the incomeType
	 */
	public String getIncomeType() {
		return incomeType;
	}
	/**
	 * @param incomeType the incomeType to set
	 */
	public void setIncomeType(String incomeType) {
		this.incomeType = incomeType;
	}
	/**
	 * @return the reasonNoIncome
	 */
	public String getReasonNoIncome() {
		return reasonNoIncome;
	}
	/**
	 * @param reasonNoIncome the reasonNoIncome to set
	 */
	public void setReasonNoIncome(String reasonNoIncome) {
		this.reasonNoIncome = reasonNoIncome;
	}
	/**
	 * @return the reasonNoBenIncomeId
	 */
	public String getReasonNoBenIncomeId() {
		return reasonNoBenIncomeId;
	}
	/**
	 * @param reasonNoBenIncomeId the reasonNoBenIncomeId to set
	 */
	public void setReasonNoBenIncomeId(String reasonNoBenIncomeId) {
		this.reasonNoBenIncomeId = reasonNoBenIncomeId;
	}
	/**
	 * @return the otherIncomeDetails
	 */
	public String getOtherIncomeDetails() {
		return otherIncomeDetails;
	}
	/**
	 * @param otherIncomeDetails the otherIncomeDetails to set
	 */
	public void setOtherIncomeDetails(String otherIncomeDetails) {
		this.otherIncomeDetails = otherIncomeDetails;
	}
}