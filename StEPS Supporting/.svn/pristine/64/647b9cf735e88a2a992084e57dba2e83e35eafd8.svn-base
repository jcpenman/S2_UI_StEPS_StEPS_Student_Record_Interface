/**
 * 
 */
package com.webmethods.caf.studentreferencepicker;

/**
 * @author Paddy
 *
 */

public class StudentReferencePickerDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private com.webmethods.caf.studentreferencepicker.StudentReferencePicker studentReferencePicker = null;
/*	private static final String[][] SELECT_PROPERTY_BINDINGS = new String[][] {
	};
	private static final String[][] CLEAR_PROPERTY_BINDINGS = new String[][] {
	};
*/
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);

		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	public com.webmethods.caf.studentreferencepicker.StudentReferencePicker getStudentReferencePicker()  {
		if (studentReferencePicker == null) {
		    studentReferencePicker = (com.webmethods.caf.studentreferencepicker.StudentReferencePicker)resolveExpression("#{StudentReferencePicker}");
		}
		return studentReferencePicker;
	}

	public String select() {
	    try {
			log("Selecting " + this.getStudentReferencePicker().getStudRefNo());
		} catch (Exception e) {
			log(e);
		}
	    
		return null;
	}

	public String clear() {
	    try {
			this.getStudentReferencePicker().setStudRefNo("");
		} catch (Exception e) {
			log(e);
		}
	    
		return null;
	}

}