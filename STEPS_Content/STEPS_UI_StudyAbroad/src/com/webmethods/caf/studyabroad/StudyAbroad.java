/**
 * 
 */
package com.webmethods.caf.studyabroad;

/**
 * @author John
 *
 */

import javax.portlet.PortletPreferences;

public class StudyAbroad  extends   com.webmethods.caf.faces.bean.BaseFacesPreferencesBean {

	private com.webmethods.caf.Steps_ui_studyabroad steps_ui_studyabroad = null;
	/**
	 * List of portlet preference names
	 */
	public static final String[] PREFERENCES_NAMES = new String[] {
		"stud_crse_year_id", "editMode"
	};
	/**
	 * Create new preferences bean with list of preference names
	 */
	public StudyAbroad() {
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

	public com.webmethods.caf.Steps_ui_studyabroad getSteps_ui_studyabroad()  {
		if (steps_ui_studyabroad == null) {
		    steps_ui_studyabroad = (com.webmethods.caf.Steps_ui_studyabroad)resolveExpression("#{Steps_ui_studyabroad}");
		}
		return steps_ui_studyabroad;
	}

	/**
	 * The algorithm for this 'smart' preference getter is:
	 * 1) Check the Request Map (skip this step if it isn't a 'smart' preference)
	 * 2) Check the Member variable
	 * 3) Fall back to the PortletPreferences
	 */
	public String getStud_crse_year_id() throws Exception {
		return (String) getPreferenceValue("stud_crse_year_id", String.class);
	}

	/**
	 * Invoke {@link #storePreferences} to persist these changes
	 */
	public void setStud_crse_year_id(String stud_crse_year_id) throws Exception {
		setPreferenceValue("stud_crse_year_id", stud_crse_year_id);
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
}