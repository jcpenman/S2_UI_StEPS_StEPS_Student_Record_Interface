/**
 * 
 */
package com.webmethods.caf.studentquery;

/**
 * @author Paddy
 *
 */
public class BenefactorIncomes extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<com.webmethods.caf.studentquery.Post2012BenefactorIncome> incomes = null;
	private static final String[][] INCOMES_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getIncomes().clear();
    }

	public java.util.ArrayList<com.webmethods.caf.studentquery.Post2012BenefactorIncome> getIncomes()  {
		if (incomes == null) {
			incomes = new java.util.ArrayList<com.webmethods.caf.studentquery.Post2012BenefactorIncome>();
		}
	
	    resolveDataBinding(INCOMES_PROPERTY_BINDINGS, incomes, "incomes", false, false);
		return incomes;
	};
}