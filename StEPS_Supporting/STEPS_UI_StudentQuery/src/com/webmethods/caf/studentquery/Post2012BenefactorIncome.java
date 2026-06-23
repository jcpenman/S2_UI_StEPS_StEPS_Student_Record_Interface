/**
 * 
 */
package com.webmethods.caf.studentquery;

/**
 * @author Paddy
 *
 */
public class Post2012BenefactorIncome extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	private java.lang.String name;
	private java.lang.String relationship;
	private java.lang.String incomeStatus;
	private java.lang.String incomeType;
	private com.webmethods.caf.studentquery.DocumentedIncome paye = null;
	private static final String[][] PAYE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.DocumentedIncome selfEmployment = null;
	private static final String[][] SELFEMPLOYMENT_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.DocumentedIncome property = null;
	private static final String[][] PROPERTY_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.DocumentedIncome pension = null;
	private static final String[][] PENSION_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.DocumentedIncome benefit = null;
	private static final String[][] BENEFIT_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.DocumentedIncome workingTaxCredits = null;
	private static final String[][] WORKINGTAXCREDITS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.lang.String savings;
	private java.lang.String bankInterest;
	private java.lang.String dividends;
	private java.lang.String otherIncome;
	private java.lang.String otherDeductions;
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.name = "";
    	this.relationship = "";
    	this.incomeStatus = "";
    	this.incomeType = "";
    	this.getPaye().release();
    	this.getSelfEmployment().release();
    	this.getProperty().release();
    	this.getPension().release();
    	this.getBenefit().release();
    	this.getWorkingTaxCredits().release();
    	this.savings = "";
    	this.bankInterest = "";
    	this.dividends = "";
    	this.otherIncome = "";
    }
	public java.lang.String getName() {
		return name;
	}
	public void setName(java.lang.String name) {
		this.name = name;
	}
	public java.lang.String getRelationship() {
		return relationship;
	}

	public void setRelationship(java.lang.String relationship) {
		this.relationship = relationship;
	}
	public java.lang.String getIncomeStatus() {
		return incomeStatus;
	}
	public void setIncomeStatus(java.lang.String incomeStatus) {
		this.incomeStatus = incomeStatus;
	}
	public java.lang.String getIncomeType() {
		return incomeType;
	}
	public void setIncomeType(java.lang.String incomeType) {
		this.incomeType = incomeType;
	}
	public com.webmethods.caf.studentquery.DocumentedIncome getPaye()  {
		if (paye == null) {
			paye = new com.webmethods.caf.studentquery.DocumentedIncome();
		}
	
	    resolveDataBinding(PAYE_PROPERTY_BINDINGS, paye, "paye", false, false);
		return paye;
	}

	public com.webmethods.caf.studentquery.DocumentedIncome getSelfEmployment()  {
		if (selfEmployment == null) {
			selfEmployment = new com.webmethods.caf.studentquery.DocumentedIncome();
		}
	
	    resolveDataBinding(SELFEMPLOYMENT_PROPERTY_BINDINGS, selfEmployment, "selfEmployment", false, false);
		return selfEmployment;
	}

	public com.webmethods.caf.studentquery.DocumentedIncome getProperty()  {
		if (property == null) {
			property = new com.webmethods.caf.studentquery.DocumentedIncome();
		}
	
	    resolveDataBinding(PROPERTY_PROPERTY_BINDINGS, property, "property", false, false);
		return property;
	}

	public com.webmethods.caf.studentquery.DocumentedIncome getPension()  {
		if (pension == null) {
			pension = new com.webmethods.caf.studentquery.DocumentedIncome();
		}
	
	    resolveDataBinding(PENSION_PROPERTY_BINDINGS, pension, "pension", false, false);
		return pension;
	}

	public com.webmethods.caf.studentquery.DocumentedIncome getBenefit()  {
		if (benefit == null) {
			benefit = new com.webmethods.caf.studentquery.DocumentedIncome();
		}
	
	    resolveDataBinding(BENEFIT_PROPERTY_BINDINGS, benefit, "benefit", false, false);
		return benefit;
	}
	public com.webmethods.caf.studentquery.DocumentedIncome getWorkingTaxCredits()  {
		if (workingTaxCredits == null) {
			workingTaxCredits = new com.webmethods.caf.studentquery.DocumentedIncome();
		}
	
	    resolveDataBinding(WORKINGTAXCREDITS_PROPERTY_BINDINGS, workingTaxCredits, "workingTaxCredits", false, false);
		return workingTaxCredits;
	}
	public java.lang.String getSavings() {
		return savings;
	}
	public void setSavings(java.lang.String savings) {
		this.savings = savings;
	}
	public java.lang.String getBankInterest() {
		return bankInterest;
	}
	public void setBankInterest(java.lang.String bankInterest) {
		this.bankInterest = bankInterest;
	}
	public java.lang.String getDividends() {
		return dividends;
	}
	public void setDividends(java.lang.String dividends) {
		this.dividends = dividends;
	}
	public java.lang.String getOtherIncome() {
		return otherIncome;
	}
	public void setOtherIncome(java.lang.String otherIncome) {
		this.otherIncome = otherIncome;
	}
	public java.lang.String getOtherDeductions() {
		return otherDeductions;
	}
	public void setOtherDeductions(java.lang.String otherDeductions) {
		this.otherDeductions = otherDeductions;
	}
}