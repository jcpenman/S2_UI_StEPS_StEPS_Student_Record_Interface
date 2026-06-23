/**
 * 
 */
package com.webmethods.caf.studentdetails;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class StudentDetails  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studentdetails steps_ui_studentdetails = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"studSessionId", "editMode"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudentDetails() {
		super(PREFERENCES_NAMES);
	}
	
	/**
	 * Call this method in order to persist
	 * Portlet preferences
	 */
	public void storePreferences() throws Exception {
		updatePreferences();
		PortletPreferences preferences = getPreferences();
		preferences.store();
	}

	public com.webmethods.caf.Steps_ui_studentdetails getSteps_ui_studentdetails()  {
		if (steps_ui_studentdetails == null) {
		    steps_ui_studentdetails = (com.webmethods.caf.Steps_ui_studentdetails)resolveExpression("#{Steps_ui_studentdetails}");
		}
		return steps_ui_studentdetails;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getEditMode() throws Exception {
		return (String) getPreferenceValue("editMode", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setEditMode(String editMode) throws Exception {
		setPreferenceValue("editMode", editMode);
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStudSessionId() throws Exception {
		return (String) getPreferenceValue("studSessionId", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStudSessionId(String studSessionId) throws Exception {
		setPreferenceValue("studSessionId", studSessionId);
	}
}