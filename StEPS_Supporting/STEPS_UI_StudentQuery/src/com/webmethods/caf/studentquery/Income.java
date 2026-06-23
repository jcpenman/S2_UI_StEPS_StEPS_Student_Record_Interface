package com.webmethods.caf.studentquery;

public class Income extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studentquery.StudentIncome studentIncome = null;
	private static final String[][] STUDENTINCOME_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentquery.BenefactorIncome benefactorIncome = null;
	private static final String[][] BENEFACTORINCOME_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getStudentIncome().release();
    	this.getBenefactorIncome().release();
    }

	public com.webmethods.caf.studentquery.StudentIncome getStudentIncome()  {
		if (studentIncome == null) {
		    studentIncome = (com.webmethods.caf.studentquery.StudentIncome)resolveExpression("#{StudentIncome}");
		}
	
	    resolveDataBinding(STUDENTINCOME_PROPERTY_BINDINGS, studentIncome, "studentIncome", false, false);
		return studentIncome;
	}

	public com.webmethods.caf.studentquery.BenefactorIncome getBenefactorIncome()  {
		if (benefactorIncome == null) {
		    benefactorIncome = (com.webmethods.caf.studentquery.BenefactorIncome)resolveExpression("#{BenefactorIncome}");
		}
	
	    resolveDataBinding(BENEFACTORINCOME_PROPERTY_BINDINGS, benefactorIncome, "benefactorIncome", false, false);
		return benefactorIncome;
	};
}