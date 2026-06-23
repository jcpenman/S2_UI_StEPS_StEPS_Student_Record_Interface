package com.webmethods.caf.studentquery;

public class BenefactorIncome extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.lang.String householdIncome;
	private java.lang.String benefactorDependantCount;
	private java.util.ArrayList<com.webmethods.caf.studentquery.Benefactor> benefactors = null;
	private static final String[][] BENEFACTORS_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.householdIncome = "";
    	this.benefactorDependantCount = "";
    	this.getBenefactors().clear();
    }

	public java.lang.String getHouseholdIncome() {
		return householdIncome;
	}

	public void setHouseholdIncome(java.lang.String householdIncome) {
		this.householdIncome = householdIncome;
	}

	public java.lang.String getBenefactorDependantCount() {
		return benefactorDependantCount;
	}

	public void setBenefactorDependantCount(
			java.lang.String benefactorDependantCount) {
		this.benefactorDependantCount = benefactorDependantCount;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.Benefactor> getBenefactors() {
		if (benefactors == null) {
			benefactors = new java.util.ArrayList<com.webmethods.caf.studentquery.Benefactor>();
		}
	
	    resolveDataBinding(BENEFACTORS_PROPERTY_BINDINGS, benefactors, "benefactors", false, false);
		return benefactors;
	}

}