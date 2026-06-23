package com.webmethods.caf.studentquery;

public class Loan extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<com.webmethods.caf.studentquery.LoanAwarded> loanAwarded = null;
	private static final String[][] LOANAWARDED_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.LoanContact contactOne = null;
	private static final String[][] CONTACTONE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.LoanContact contactTwo = null;
	private static final String[][] CONTACTTWO_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.LoanDetails loanDetails = null;
	private static final String[][] LOANDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.FeeLoanDetails feeLoanDetails = null;
	private static final String[][] FEELOANDETAILS_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getLoanAwarded().clear();
    	this.getContactOne().release();
    	this.getContactTwo().release();
    	this.getLoanDetails().release();
    	this.getFeeLoanDetails().release();
    }

	public java.util.ArrayList<com.webmethods.caf.studentquery.LoanAwarded> getLoanAwarded()  {
		if (loanAwarded == null) {
			loanAwarded = new java.util.ArrayList<com.webmethods.caf.studentquery.LoanAwarded>();
		}
	
	    resolveDataBinding(LOANAWARDED_PROPERTY_BINDINGS, loanAwarded, "loanAwarded", false, false);
		return loanAwarded;
	}

	public com.webmethods.caf.studentquery.LoanContact getContactOne()  {
		if (contactOne == null) {
			contactOne = new com.webmethods.caf.studentquery.LoanContact();
		}
	
	    resolveDataBinding(CONTACTONE_PROPERTY_BINDINGS, contactOne, "contactOne", false, false);
		return contactOne;
	}

	public com.webmethods.caf.studentquery.LoanContact getContactTwo()  {
		if (contactTwo == null) {
			contactTwo = new com.webmethods.caf.studentquery.LoanContact();
		}
	
	    resolveDataBinding(CONTACTTWO_PROPERTY_BINDINGS, contactTwo, "contactTwo", false, false);
		return contactTwo;
	}

	public com.webmethods.caf.studentquery.LoanDetails getLoanDetails()  {
		if (loanDetails == null) {
		    loanDetails = (com.webmethods.caf.studentquery.LoanDetails)resolveExpression("#{LoanDetails}");
		}
	
	    resolveDataBinding(LOANDETAILS_PROPERTY_BINDINGS, loanDetails, "loanDetails", false, false);
		return loanDetails;
	}

	public com.webmethods.caf.studentquery.FeeLoanDetails getFeeLoanDetails()  {
		if (feeLoanDetails == null) {
		    feeLoanDetails = (com.webmethods.caf.studentquery.FeeLoanDetails)resolveExpression("#{FeeLoanDetails}");
		}
	
	    resolveDataBinding(FEELOANDETAILS_PROPERTY_BINDINGS, feeLoanDetails, "feeLoanDetails", false, false);
		return feeLoanDetails;
	};
}