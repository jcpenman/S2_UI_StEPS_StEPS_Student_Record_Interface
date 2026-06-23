/**
 * 
 */
package com.webmethods.caf.studentquery;

/**
 * @author Paddy
 *
 */
public class FamilyStudents extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {

	private java.util.ArrayList<com.webmethods.caf.studentquery.FamilyStudentDetails> familyStudents = null;
	private static final String[][] FAMILYSTUDENTS_PROPERTY_BINDINGS = new String[][] {
	};

	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getFamilyStudents().clear();
    }

	public java.util.ArrayList<com.webmethods.caf.studentquery.FamilyStudentDetails> getFamilyStudents()  {
		if (familyStudents == null) {
			familyStudents = new java.util.ArrayList<com.webmethods.caf.studentquery.FamilyStudentDetails>();
		}
	
	    resolveDataBinding(FAMILYSTUDENTS_PROPERTY_BINDINGS, familyStudents, "familyStudents", false, false);
		return familyStudents;
	};
}