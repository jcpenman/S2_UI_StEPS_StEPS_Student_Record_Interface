/**
 * 
 */
package com.webmethods.caf.benefactorincome;

/**
 * @author Paddy
 *
 */

import javax.portlet.PortletPreferences;

public class BenefactorIncome  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_benefactorincome steps_ui_benefactorincome = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_session_id", "editMode"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public BenefactorIncome() {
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

	public com.webmethods.caf.Steps_ui_benefactorincome getSteps_ui_benefactorincome()  {
		if (steps_ui_benefactorincome == null) {
		    steps_ui_benefactorincome = (com.webmethods.caf.Steps_ui_benefactorincome)resolveExpression("#{Steps_ui_benefactorincome}");
		}
		return steps_ui_benefactorincome;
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
	public String getStud_session_id() throws Exception {
		return (String) getPreferenceValue("stud_session_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_session_id(String stud_session_id) throws Exception {
		setPreferenceValue("stud_session_id", stud_session_id);
	}
}