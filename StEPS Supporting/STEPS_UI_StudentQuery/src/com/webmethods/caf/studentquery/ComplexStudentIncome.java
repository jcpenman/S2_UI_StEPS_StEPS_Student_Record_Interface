/**
 * 
 */
package com.webmethods.caf.studentquery;

/**
 * @author Paddy
 *
 */
public class ComplexStudentIncome extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private com.webmethods.caf.studentquery.StudentIncomeFlags studentIncomeFlags = null;
	private static final String[][] STUDENTINCOMEFLAGS_PROPERTY_BINDINGS = new String[][] {
	};
	private java.util.ArrayList<com.webmethods.caf.studentquery.IncomeTypes> incomeTypes = null;
	private static final String[][] INCOMETYPES_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getStudentIncomeFlags().release();
    	this.getIncomeTypes().clear();
    }

	public com.webmethods.caf.studentquery.StudentIncomeFlags getStudentIncomeFlags()  {
		if (studentIncomeFlags == null) {
			studentIncomeFlags = new com.webmethods.caf.studentquery.StudentIncomeFlags();
		}
	
	    resolveDataBinding(STUDENTINCOMEFLAGS_PROPERTY_BINDINGS, studentIncomeFlags, "studentIncomeFlags", false, false);
		return studentIncomeFlags;
	}

	public java.util.ArrayList<com.webmethods.caf.studentquery.IncomeTypes> getIncomeTypes()  {
		if (incomeTypes == null) {
			incomeTypes = new java.util.ArrayList<com.webmethods.caf.studentquery.IncomeTypes>();
		}
	
	    resolveDataBinding(INCOMETYPES_PROPERTY_BINDINGS, incomeTypes, "incomeTypes", false, false);
		return incomeTypes;
	};
}